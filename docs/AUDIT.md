# Auditoría de código — ARTEX Mobile 1.1.0

**Artefacto:** `/storage/emulated/0/MT2/apks/ARTEX Mobile_1.1.0.apk`
**Paquete:** `com.honer.artexmobile` · versionCode 2 · 1.1.0 · minSdk 24 · targetSdk 34
**Tamaño:** 5.776.567 B (5,5 MiB) · `classes.dex` 9,65 MB descomprimido + `classes2.dex` 583 KB + `classes3.dex` 234 KB
**Código propio:** 34 archivos, ~14.200 líneas efectivas (sin `R.java`); 2.973 clases totales (13 MB son AndroidX).
**Método:** apktool (recursos + manifest), jadx 1.5.1 (`--show-bad-code`), lectura íntegra del código propio, verificación cruzada de constantes y llamadas, y comparación con el repo base <https://github.com/BaaRai/ARTEX> (el directorio `android/` del repo es un analizador Go de APK del servidor, no la fuente de esta app: el análisis se hace sobre el bytecode).

> Nota de fiabilidad: `Engine.loop` es el único método propio con bloques que jadx no pudo reconstruir (`Code decompiled incorrectly`, Engine.java:204-225). Las afirmaciones sobre él se apoyan en los fragmentos legibles (comprobaciones de estado, `plan()`, `nextReady`, `setIntentStatus`) y en las llamadas de la UI; están marcadas como *verificado* cuando el fragmento es completo.

---

## 1. Resumen ejecutivo

| # | Hallazgo | Severidad | Evidencia |
|---|---|---|---|
| E1 | Release compilado como **debug** (`debuggable=true`, módulo `app_debug`, sin R8) | Crítica | `AndroidManifest.xml:15`, `@Metadata(... "app_debug")` en las 34 clases |
| E2 | `usesCleartextTraffic=true` global + `Net.normalize` antepone `http://` por defecto | Alta | `AndroidManifest.xml:15`, `Net.java:100-112` |
| E3 | Retest sobre tarea terminada **no se ejecuta nunca** (motor sale al ver `done`) | Alta | `FindingsScreen.java:155-170` + `Engine.java:229-250` |
| E4 | Estado del motor no persistente: muerte del proceso o cambio de tarea deja tareas/intents `running` para siempre, sin reanudación | Alta | `Engine.java:30-31`, `Db.java:387`, `EngineService.java:58` |
| E5 | `plan()==null` deja la tarea `blocked` **sin reintento**; `Llm` no reintenta 429/5xx (solo HTTP 400 por `max_tokens`) | Alta | `Engine.java:384-390`, `Llm.java:86-99` |
| E6 | Fugas de conexión: `Llm.once` y `Tools.runHttp` no hacen `disconnect()` | Media | `Llm.java:115-205`, `Tools.java:481-525` |
| E7 | `Secure.encrypt` cae a **texto plano silenciosamente**; `decrypt` devuelve `""` al fallar (clave LLM vacía sin aviso) | Media | `Secure.java:31-42`, `54-61` |
| E8 | `EngineService` con `START_STICKY` y sin re-arranque → notificación «Motor activo» huérfana tras muerte del proceso | Media | `EngineService.java:58` |
| E9 | Fallo de herramienta se guarda como `done` (no existe estado `failed`) → planner/UI confunden éxito con fallo | Media | `Engine.java:322-334` |
| E10 | Gate de aprobación solo para estado `new`; `retest` entra ya `approved`; `turbo` lo desactiva; allowlist por **regex** que aprueba en bloque | Media | `Engine.java:275`, `Engine.java:634-660`, `FindingsScreen.java:156` |
| E11 | Inyección de comandos en `runTool`: el saneado admite `&` y `#`; el scope se comprueba con regex heurística sobre el texto del comando | Media | `Tools.java:50`, `Tools.java:657-750`, `Tools.java:357-440` |
| E12 | `runHttp` sigue redirecciones sin revalidar scope (SSRF/pivote fuera de alcance) | Media | `Tools.java:489` |
| E13 | UI: `SettingsScreen.refresh()` vacío (contrato `Refreshable` roto); pantallas reconstruidas con `removeAllViews()` cada 1,2-1,8 s | Media | `SettingsScreen.java:53-55`, `MainActivity.java:36-49`, `EngineScreen.java:57-95` |
| E14 | `Repo.stats()` hace N+1 consultas en el **hilo principal** cada ciclo de refresco | Media | `Repo.java:20-120`, `Db.java:235` |
| E15 | Esquema SQLite **sin índices** y consultas sin `LIMIT` (`tasks()`, `intents()`, `findings()`) | Media | `Db.java:63-71`, `:235`, `:321`, `:488` |
| E16 | `findings` sin deduplicación: cada análisis puede insertar el mismo hallazgo otra vez | Media | `Engine.java:934-942` |
| E17 | `extractJson` del primer `{` al último `}`: falla con varios objetos; el fallo es **silencioso** | Media | `Llm.java:211+`, `Engine.java:850-855` |
| E18 | `TermuxBridge`: `startForegroundService` sobre el servicio de Termux (Termux no llama `startForeground` → riesgo de crash/ANR en Termux) | Media | `TermuxBridge.java:93-99` |
| E19 | `stop()` no interrumpe el comando en curso: se para el servicio y la notificación mientras el bash puede seguir hasta 120 s | Media | `Engine.java:181-190`, `Tools.java:612-645` |
| E20 | IP privada del autor como valor por defecto del panel (`http://192.168.1.20:8787`) | Baja | `PanelScreen.java:56`, `SettingsScreen.java:275` |
| E21 | `Net.probe` devuelve `ok=true` para cualquier código HTTP (500 → «ok») | Baja | `Net.java:126-147` |
| E22 | `Priv.hasRoot()` lee la salida antes del `waitFor(6 s)` (bloqueo sin límite real); `hasRish` hasta 12 s | Baja | `Priv.java:162-241`, `325-365` |
| E23 | SQL por concatenación en `Db.task(id)` y `Db.findings` (no explotable: `long`, pero frágil) | Baja | `Db.java:239` |
| E24 | WebView con JS habilitado y navegación libre hacia cualquier host; sin `setAllowFileAccess(false)` explícito ni allowlist de esquemas | Baja/Media | `PanelScreen.java:68-70`, `:576` |
| E25 | `localhost/127.0.0.1/::1` siempre en alcance → pivote a servicios del propio teléfono | Baja/Media | `Tools.java:290-306` |

---

## 2. Errores (bugs) con impacto

### E1 · APK distribuido como build de depuración — CRÍTICO
`AndroidManifest.xml:15` → `android:debuggable="true"`. Todas las clases llevan `@Metadata(..., k=1, mv={2,0,0}, ... "app_debug")`, es decir, el módulo Kotlin se compiló con la variante **debug**. `classes.dex` pesa 9,65 MB sin ofuscar ni reducir (nombres íntegros: `Engine`, `Tools`, `Secure`).

Consecuencias reales, no teóricas:
- `adb shell run-as com.honer.artexmobile` permite volcar `databases/artex.db` (tareas, hallazgos, evidencias HTTP y la clave del LLM cifrada con una clave del Keystore **del mismo dispositivo**, por tanto descifrable en el propio teléfono).
- Un atacante con acceso físico/ADB puede adjuntar depurador y ejecutar código en el proceso, que tiene capacidad de lanzar comandos por root/Shizuku/Termux.
- `debuggable` desactiva varias protecciones del runtime y aumenta la superficie (p. ej. `StrictMode`, verificación de clases más laxa).
- El APK no está minificado: filtran nombres de endpoints, prompts y la lógica del gate (ingeniería inversa trivial; ya la hemos hecho en minutos).

**Corrección:** compilar `release` con `isDebuggable=false`, `isMinifyEnabled=true`, `isShrinkResources=true`, `proguard-android-optimize.txt` y reglas de firma. Verificar con `aapt dump badging | grep debuggable` antes de publicar.

### E2 · Tráfico en claro por defecto
`usesCleartextTraffic="true"` (manifest) + `Net.normalize()` (`Net.java:100-112`) que **antepone** `http://` cuando el usuario escribe `mi-servidor:8787` o `api.openai.com`. Resultado: la `Authorization: Bearer <api_key>` del perfil LLM (`Llm.java:126-128`) y las evidencias HTTP viajan sin TLS con un simple descuido de escritura, y la app no avisa.

**Corrección:** `usesCleartextTraffic=false` + `networkSecurityConfig` con excepción solo para rangos privados; en `normalize`, no añadir esquema o advertir explícitamente; bloquear `http://` para perfiles LLM salvo `localhost`.

### E3 · El retest nunca se ejecuta en tareas terminadas — ejecución desconectada
`FindingsScreen.retest()` (`FindingsScreen.java:155-170`) inserta el intent con estado **`approved`**, marca el hallazgo como `retest` y llama a `Engine.start(taskId)` **sin** tocar el estado de la tarea. `Engine.loop` (`Engine.java:229-250`, fragmento verificado) sale inmediatamente cuando la tarea está `done` (o `stopped`), así que:
1. La notificación aparece y desaparece.
2. El intent queda `approved` para siempre.
3. La UI muestra «Retest encolado y motor iniciado en la tarea #N».

Comparación: `EngineScreen.startTask()` sí hace `resetRunning` + `setTaskStatus("idle")` (`EngineScreen.java:437-449`). El camino de retest se olvidó de lo mismo. **Corrección:** centralizar el arranque en un único método (`Engine.startTask(taskId)` que normalice estado) y no permitir `Engine.start` sin pasar por él.

### E4 · Estado del motor no persistente — ejecución desconectada
`Engine.runningTask` es memoria de proceso (`Engine.java:31`); no hay `WorkManager`, ni `BOOT_COMPLETED`, ni reanudación al abrir la app. Escenarios fallidos:
- El sistema mata el proceso en segundo plano (habitual en Android) → tarea `running` e intents `running` de forma permanente; `resetRunning` solo se llama desde la UI (`EngineScreen.java:441,453`), nunca al arrancar. La tarea queda «en curso» para siempre y `isRunning()` dice que no.
- Se lanza la tarea B mientras corre A: `runSeq` invalida el hilo A, que **retorna sin degradar el estado de A** (`Engine.java:560-570`); A se queda `running` con un intent a medias.
- `Engine.stop()` no se llama al cerrar la app (`MainActivity` no tiene `onStop`/`onDestroy` que detenga), y el servicio sigue con `START_STICKY`.

**Corrección:** al arrancar la app, `resetRunning` + `UPDATE tasks SET status='idle' WHERE status='running'`; persistir `runningTask` en settings; reanudar desde `Application.onCreate` o `WorkManager` con un `CoroutineWorker`; y que el `loop` haga `finally` que degrade la tarea si sale por cualquier vía.

### E5 · Un fallo transitorio del LLM bloquea la tarea de forma definitiva
`Engine.java:384-390`: si `plan()` devuelve `null` → `addActivity("llm", ...)` + `setTaskStatus("blocked")` + `break`. `plan()` devuelve `null` si no hay perfil **o** si la llamada falla (timeout, 429, 5xx, JSON raro). No hay reintento ni backoff: `Llm.chat` solo reintenta el caso concreto `HTTP 400` + `max_tokens` cambiando a `max_completion_tokens` (`Llm.java:86-99`); `Engine` añade tokens y turnos incluso cuando el plan falla... salvo que el `null` corta antes.

**Corrección:** distinguir «sin perfil» (error de configuración, sí `blocked`) de «fallo transitorio» (reintento con backoff exponencial + jitter, y estado `idle` con espera). Respetar `Retry-After` en 429. Añadir `onFailure` visible en la UI con botón «reintentar».

### E6 · Conexiones HTTP sin liberar
`Llm.once` (`Llm.java:115-205`) crea `HttpURLConnection` pero no llama a `disconnect()` ni cierra el `InputStream` en la rama de respuesta no-2xx (el `str = ""` que se ve tras el `if (stream != null)` indica que jadx reordenó; el flujo real lee o no). `Tools.runHttp` (`Tools.java:481-525`) tampoco. En un bucle de decenas de turnos con reintentos, el pool de sockets se agota y aparecen `SocketException` difíciles de leer.

**Corrección:** `try (InputStream in = ...) { ... } finally { conn.disconnect(); }`.

### E7 · El cifrado de claves falla en silencio
`Secure.encrypt` (`Secure.java:31-42`): cualquier excepción (Keystore no disponible tras restaurar backup, clave invalidada, OEM raro) devuelve **el texto plano**, que se guarda en SQLite sin marca. `decrypt` (`:54-61`) devuelve `""` → el perfil queda sin clave y el LLM responde 401 sin explicación. La app no tiene `allowBackup` (correcto), así que el caso típico es Keystore bloqueado tras cambio de PIN o downgrade.

**Corrección:** no persistir en claro nunca; devolver `Result` y mostrar «no se pudo cifrar la clave»; en `decrypt`, distinguir «vacío» de «no descifrable» y pedir la clave al usuario.

### E8 · Notificación fantasma del servicio
`onStartCommand` devuelve `START_STICKY` (`EngineService.java:58`). Si el proceso muere, Android recrea el servicio con `intent == null` → texto «Motor activo» y `startForeground`, **sin** hilo de motor (vive en `Engine`, otro proceso lógico). La notificación queda fija hasta que algo llame a `EngineService.stop`. No hay `onTaskRemoved`.

**Corrección:** `START_NOT_STICKY` + `stopSelf(startId)` cuando el motor acabe, o reconstruir el estado del motor al recrear el servicio (lo correcto si E4 se arregla con persistencia).

### E9 · «done» significa «ejecutado», no «con éxito»
`Engine.java:322-334`: tras ejecutar, hace `setIntentStatus(id, "done", outText)` **antes** de mirar `res.getOk()`. No existe estado `failed` en todo el código (`grep '"failed"'` → 0 resultados). El planner recibe `#12 [done] ... => Error: timeout` y la UI pinta el intent como completado; el operador no puede filtrar fallos. `analyzeResult` sí sabe el `ok`, pero solo lo usa para texto libre.

**Corrección:** `done`/`failed` separados (o `error`), contador de fallos por intent y política de reintento/aborto por intent.

### E10 · El gate de aprobación es permeable
- Solo se evalúa para intents en estado `new` (`Engine.java:275`), y solo para `bash`/`tool` (`:634-638`).
- `retest` se inserta ya `approved` (`FindingsScreen.java:156`) → nunca pasa por el gate.
- `turbo` o `gate=false` desactivan la comprobación entera.
- La allowlist son **regex** evaluadas con `containsMatchIn` (`Engine.java:648-652`): una línea como `.` o `.*` aprueba todos los comandos, y un usuario que escriba `nmap` está aprobando cualquier cosa que contenga «nmap» en cualquier posición.
- El comando revisado es el que propone el LLM; un `bash` con `&` encadena lo que quiera.

**Corrección:** gate por defecto también para `retest`; allowlist por **prefijo exacto** de binario + validación de argumentos; mostrar siempre el comando completo con resaltado de encadenamientos; `turbo` como decisión explícita y visible en cada ejecución, no como ajuste permanente.

### E11 · Inyección de comandos en `runTool`
`SAFE_ARG = ^[A-Za-z0-9 _.:/?=&%#@+,~\-]*$` (`Tools.java:50`) permite **`&`**, **`#`**, espacios y `=`. `runTool` concatena `cmd = "nuclei -u " + target + ... + ex` sin comillas (`:664-746`). Ejemplos válidos según esa regex:
- `target = "example.com #"` → el `#` comenta el resto del comando.
- `target = "1.2.3.4 & curl -s http://in-scope/x"` → ejecuta un segundo comando.

El filtro de scope (`:624-632`) extrae hosts del **texto** del comando con regex (`hostsIn`), así que una IP en variable, una IP decimal (`http://2130706433/`), `curl -x proxy` o `--resolve` lo sortean. El bloqueo de comandos destructivos es una lista de 3 regex (`:52`) que no cubre `rm -rf "$HOME"`, `rm -rf /sdcard/../..`, `chmod -R`, etc.

**Corrección:** pasar argumentos como `ProcessBuilder`/`exec` sin shell (o `shq()` sobre cada argumento, que ya existe en `Priv.java:309`), validar con lista blanca de caracteres sin `&`/`#`/`;`/`|`, y validar la URL resuelta (`url.getHost()` + resolución + comparación con CIDR) en lugar del texto.

### E12 · Redirecciones fuera de scope
`Tools.java:489`: `setInstanceFollowRedirects(optBoolean("follow_redirects", true))`. El scope se valida solo con `url.getHost()` **antes** (`:477-480`); un 302 a otro dominio se sigue sin comprobar. Igual en `Net.probe` (menos grave: es solo un health check).

**Corrección:** `follow_redirects=false` por defecto y seguir manualmente validando cada `Location`.

### E13 · Refresco de UI caro y contrato roto
- `SettingsScreen.refresh()` está vacío (`SettingsScreen.java:53-55`) aunque implementa `Refreshable`: el estado de privilegios y los perfiles no se refrescan nunca sin recrear la pantalla.
- `MainActivity` lanza `refresh()` cada 1,2 s / 1,8 s / 1,5 s según el momento del ciclo de vida (`:36-49`, `:211-222`), y cada pantalla compara una firma y, si cambia, `removeAllViews()` + reconstruye **todas** las vistas programáticamente (`EngineScreen.java:79-95`, `PanelScreen.java:179+`). Con 6 tareas y 40 intents eso son cientos de `TextView` nuevos por cambio, con GC y pérdida de foco.

**Corrección:** quitar el polling; usar `Flow`/`LiveData` desde una capa de datos; `RecyclerView` con `DiffUtil`; `SettingsScreen.refresh()` implementado de verdad.

### E14 · N+1 en el hilo principal
`Repo.stats()` (`Repo.java:20-120`) hace `Db.tasks()` (sin `LIMIT`, `Db.java:235`) y por cada tarea 3-4 consultas más; se invoca desde `Refreshable.refresh()` en el hilo UI (`PanelScreen.java:179`, `EngineScreen.java:71`). Con 200 tareas son >800 consultas cada 1,8 s.

**Corrección:** una sola consulta agregada (`COUNT(*)`, `GROUP BY status`), índices, y ejecución en `Dispatchers.IO` con `distinctUntilChanged`.

### E15 · Esquema sin índices
`Db.java:63-71`: no hay un solo `CREATE INDEX`. Todas las consultas filtran por `task_id` (`intents`, `assets`, `findings`, `facts`, `activity`, `evidence`) → *full table scan* a medida que crecen las evidencias (hasta 60.000 caracteres por fila). `Db.tasks()` no tiene `LIMIT`; `EngineScreen.signature()` recorre **todos** los intents de la tarea abierta cada 1,8 s para construir una cadena y compararla.

**Corrección:** `CREATE INDEX idx_x_task ON x(task_id)`, `LIMIT` en `tasks()`, y una columna `updated`/`version` por tarea para firmar el refresco en O(1).

### E16 · Hallazgos duplicados
`analyzeResult` (`Engine.java:934-942`) inserta cada `findings[]` sin comprobar si ya existe (mismo título/severidad). Un bucle de 20 turnos puede generar el mismo hallazgo 20 veces; `allFindings()` está limitado a 300 (`Db.java:492`) y expulsa los reales por duplicados.

**Corrección:** `UNIQUE(task_id, title)` + `INSERT OR IGNORE`, o dedupe por hash normalizado.

### E17 · Extracción de JSON frágil y silenciosa
`Llm.extractJson` (`Llm.java:211+`) busca el primer `{` y el último `}`: si el modelo contesta con explicación + objeto + otro objeto, o con llaves en el texto, devuelve algo inválido. `new JSONObject` falla y `analyzeResult` captura la excepción sin `addActivity` (`:955-957`), así que el turno «se pierde» sin rastro visible.

**Corrección:** pedir `response_format={"type":"json_object"}` cuando el proveedor lo soporte; parsear con `JSONTokener` desde el primer `{`, validar el esquema y registrar el error con su causa.

### E18 · El puente a Termux puede tumbar Termux
`TermuxBridge.run` (`:93-99`) intenta `startService` y, si falla (background), `startForegroundService` **del servicio de Termux**. `RunCommandService` no llama a `startForeground` en 5 s → `RemoteServiceException`/ANR en el proceso de Termux. Además `await(timeoutSec)` bloquea el hilo llamante hasta 120 s (`Priv.exec(..., 120)` en `Tools.java:623`).

**Corrección:** usar solo `startService` con la app en primer plano (o `bindService`), y ejecutar el `await` en `Dispatchers.IO` con cancelación.

### E19 · `stop()` no cancela el comando en curso
`Engine.stop()` (`:181-190`) incrementa `runSeq`, pone `runningTask=-1` y para el servicio, pero **no interrumpe** el `bash` en curso ni el `await` de Termux: el comando puede seguir hasta 120 s en segundo plano sin notificación ni forma de pararlo. El intent queda `running` hasta que el usuario pulse «Detener» (`resetRunning`).

**Corrección:** conservar el `Process`/`Future` y destruirlo en `stop()`; `Priv.Res` con handle cancelable.

### E20-E25 (menores)
- E20: `http://192.168.1.20:8787` como valor por defecto en `PanelScreen.java:56` y `SettingsScreen.java:275`; es la LAN del desarrollador y confunde al usuario.
- E21: `Net.probe` devuelve `Probe(true, code, ...)` para 500/404 (`Net.java:140-143`): el panel dice «ok» con el servidor roto.
- E22: `Priv.hasRoot` lanza `su -c id` y hace `readAll` antes del `waitFor(6 s)` (`:325-365`): en un dispositivo sin root, `readAll` puede bloquear indefinidamente (solo se protege el `waitFor`); `hasRish` espera hasta 12 s. Se llama desde hilos de fondo (correcto), pero en `refreshStatus` el coste es alto y `cachedStatus` evita el problema solo parcialmente.
- E23: `Db.task(id)` y `Db.findings(taskId)` concatenan SQL (`:239`, `:488`); no es inyectable (tipos numéricos), pero rompe el patrón parametrizado del resto.
- E24: WebView (`PanelScreen.java:68-70, 576`) con JS y navegación libre; no hay `setAllowFileAccess(false)`, ni comprobación de esquema (`intent://`, `file://`, `javascript:`), ni allowlist de hosts. El panel es contenido de red → riesgo de XSS con acceso a `window` del WebView (sin `addJavascriptInterface`, lo que limita el daño).
- E25: `inScope` acepta `localhost`, `127.0.0.1`, `::1` siempre (`Tools.java:298-306`): un objetivo puede pivotar a servicios locales del teléfono (Termux, paneles de depuración).

---

## 3. Ejecuciones desconectadas (código que no llega a ejecutarse o no cierra el ciclo)

| # | Camino | Qué se rompe |
|---|---|---|
| D1 | `FindingsScreen.retest` → `Engine.start` con tarea `done` | El motor sale en la primera comprobación: el intent queda `approved` y el hallazgo en `retest` para siempre (E3) |
| D2 | Muerte del proceso con tarea activa | Nunca se reanuda ni se degrada: `tasks.status='running'`, intents `running` (E4) |
| D3 | Inicio de la tarea B con A corriendo | A queda `running` huérfana; su intent en curso nunca pasa a `done/failed` |
| D4 | `EngineService` recreado con `START_STICKY` | Servicio+notificación sin motor (E8) |
| D5 | `SettingsScreen.refresh()` | Vacío: el contrato `Refreshable` no se cumple; la pantalla solo se actualiza al recrearse |
| D6 | `Engine.loop` con `catch (Throwable)` | Sale sin `setTaskStatus` ni `addActivity` si hay `Error` (OOM, `StackOverflow`), dejando el servicio parado y la tarea `running` |
| D7 | `analyzeResult` sin perfil LLM | Devuelve 0 tokens y **no** escribe nada en actividad: el turno no produce facts/hallazgos y el usuario no sabe por qué |
| D8 | `retest` de evidencia `dns`/`tcp` | `runRetest` solo soporta `bash` y `http`; responde «no soportado» (correcto) pero el hallazgo ya se marcó `retest` |
| D9 | `reject` de un intent | Restaura la tarea a `idle` y arranca el motor; el planner recibe el intent `rejected` y puede proponer lo mismo → `added==0` → tarea `blocked` (callejón sin salida) |
| D10 | `App.onCreate` (`App.java:16-18`) | «Migración» que **borra** `panel_url` si coincide exactamente con `http://127.0.0.1:8787` y `panel_url_fix` está vacío: efecto colateral silencioso sobre la configuración del usuario |

---

## 4. Optimizaciones

### 4.1 Empaquetado (mayor ganancia inmediata)
- **R8 + shrinkResources**: hoy 9,65 MB de `classes.dex` sin optimizar, 2.973 clases y 13 MB de fuentes AndroidX por ~14 k líneas propias. Un release minificado deja el APK en ~1,5-2 MB.
- Eliminar `appcompat` si no se usan sus widgets (la UI es 100 % programática; `AppCompatActivity` se usa solo por `Theme.Artex`); o pasar a `ComponentActivity` + tema Material3 mínimo.
- `constraintlayout` se usa **solo por constantes** (todos los layouts son `LinearLayout` a mano): quitarlo ahorra ~1 MB de dex.
- Recursos: 183 `res/color`, 168 `drawable`, 102 `layout` heredados de las librerías; con shrink bajan drásticamente.

### 4.2 Base de datos
- Índices por `task_id` (E15).
- `Repo.stats()` en una consulta agregada; hoy N+1 en el hilo UI (E14).
- Evitar cargar cuerpos de evidencia completos (hasta 60.000 caracteres × 2 campos) en listados: seleccionar solo `id, kind, ref, ts`.
- `facts` sin deduplicación y con tope 40 en el prompt: añadir `UNIQUE(task_id, hash)`.

### 4.3 Motor y LLM
- **Coste por turno**: `plan()` envía hasta 40 facts × 500 caracteres + 40 intents (args 250 + result 200) + 20 hallazgos + 40 assets ≈ 40-45 k caracteres (~11 k tokens) **en cada planificación**, más `analyzeResult` con 900 tokens de salida. Presupuesto de tokens casi siempre a 0: el sistema no descuenta nada (solo lo que reporte `usage.total_tokens`).
- `Llm`: backoff para 429/5xx, `Accept-Encoding: gzip`, streaming para respuestas largas, y `disconnect()` (E6).
- Cachear el resumen del estado (goal+scope+facts destilados) en lugar de reconstruirlo desde SQLite cada turno.
- Sustituir el truncado ciego (`args` 250, `result` 200, worker 6000, facts 500) por resúmenes incrementales: hoy el planner pierde el detalle justo de los comandos largos.

### 4.4 UI
- Quitar el polling de 1,2-1,8 s (E13) y usar `Flow` desde la BD.
- `RecyclerView` + `DiffUtil` en vez de `removeAllViews()`.
- Restaurar scroll con `smoothScrollToPosition` solo si cambió el número de filas.
- Estado de pantalla en `ViewModel`/`SavedStateHandle` (hoy `openTaskId` se pierde si la actividad se recrea).

### 4.5 Varios
- `Engine.loop` en `Dispatchers.IO` con `CoroutineScope` + `Job` cancelable en lugar de `Thread` + `runSeq` (hoy el `stop` no puede interrumpir, E19).
- `Priv.resolve()` memoizado con TTL: hoy `cachedStatus` mitiga, pero cada `exec` vuelve a resolver backend (E22).
- Evidencias: guardar `request/response` comprimidas o fuera de SQLite (ficheros), y truncar en la fuente.

---

## 5. Plan de corrección priorizado

1. **Publicar `release`** (minify, `debuggable=false`, sin cleartext) — E1, E2.  
2. **Cerrar el ciclo de estado**: arranque único de tareas, persistencia + reanudación, `finally` que degrade, retest con `setTaskStatus("idle")` — E3, E4, D1-D3.  
3. **Gate real**: aprobación para `retest`, allowlist por binario, sin `turbo` global — E10.  
4. **Endurecer `Tools`**: sin shell o con `shq()`, validar redirecciones, resolver host real — E11, E12, E25.  
5. **Robustez LLM**: reintentos/backoff, `disconnect`, JSON estricto, estados `failed` — E5, E6, E9, E17.  
6. **Rendimiento**: índices + consultas agregadas fuera del hilo UI + quitar polling — E13-E15.  
7. **Menores**: servicio `START_NOT_STICKY`, `Secure` sin fallback, `SettingsScreen.refresh`, Terminal, IP por defecto — E7, E8, E18-E24.

---

## 6. Limitaciones del análisis

- `Engine.loop` (954 líneas de `Engine`) tiene 2 bloques no reconstruidos por jadx; las conclusiones sobre él se apoyan en los fragmentos legibles y en las llamadas de UI, no en una reconstrucción línea a línea.
- No hay código fuente de la app en el repo (`android/` es el analizador Go del servidor), así que todo procede del bytecode: los nombres de variables y algunas ramas son aproximados.
- No se ha ejecutado la app (sin dispositivo en esta sesión): los hallazgos de comportamiento (p. ej. E18) son análisis estático del flujo, no reproducción en runtime.
- La auditoría es de calidad/ingeniería y de las garantías que el propio código promete (scope, gate, cifrado); no es una auditoría de seguridad formal del servidor ARTEX (Go/PostgreSQL), que no forma parte de este APK.

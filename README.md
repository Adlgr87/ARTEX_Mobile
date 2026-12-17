# ARTEX Mobile

Reconstrucción mantenible de **ARTEX Mobile 1.1.0** para Android a partir del APK distribuido. El proyecto conserva el `applicationId` original (`com.honer.artexmobile`) y reescribe los módulos críticos para corregir seguridad, estado, red y usabilidad.

> **Uso autorizado únicamente.** Esta aplicación ejecuta herramientas de pentest. Úsala solo sobre sistemas que puedas probar legalmente y dentro del scope autorizado.

## Estado actual

| Fase | Estado | Resultado |
|---|---|---|
| F0 · Baseline | Completa | Proyecto compilable, 6 pantallas, SQLite y prueba de humo |
| F1 · Release y datos | Completa | R8/shrink, release sin `debuggable`, política TLS, copia cifrada e importación |
| F2 · Motor | Pendiente | Migrar el bucle a Kotlin/coroutines y persistir el estado |
| F3 · Gate y scope | Pendiente | Aprobación estricta, argumentos sin inyección y redirecciones validadas |
| F4 · LLM y datos | Pendiente | Reintentos, JSON estricto, índices y consultas agregadas |
| F5 · UI | En progreso | Navegación compacta, acciones en estados vacíos y refresco real de Ajustes |
| F6 · Auditoría final | Pendiente | Revisión completa, pruebas de regresión y publicación |

El código actual es **Java reconstruido desde bytecode** con jadx; no es el código fuente original. Las anotaciones y comentarios del decompilador se han retirado cuando no afectaban al comportamiento, pero aún quedan rutas heredadas que se reescribirán en las fases F2-F5.

## Funciones incluidas

- Seis pantallas: Panel, Motor, Terminal, Hallazgos, Grafo y Ajustes.
- Motor autónomo con presupuestos de tokens/turnos y aprobación de intents.
- Ejecución local mediante root, Shizuku, Termux o shell local.
- Herramientas HTTP, TCP, DNS y bash con registro de evidencias.
- Perfiles LLM compatibles con OpenAI, OpenRouter, relays y Ollama.
- Claves API cifradas con Android Keystore.
- Copia de seguridad completa cifrada con contraseña (AES-256-GCM + PBKDF2).
- Release minificado y firmado, sin tráfico LLM en claro hacia hosts públicos.

## Capturas

| Panel | Motor | Hallazgos |
|---|---|---|
| ![Panel](docs/images/panel.png) | ![Motor](docs/images/motor.png) | ![Hallazgos](docs/images/hallazgos.png) |

## Requisitos

- JDK 17 o superior.
- Android SDK Platform 36 y Build Tools 36.0.0.
- Un dispositivo o emulador con Android 7.0+ (API 24).
- Gradle wrapper incluido; no necesitas instalar Gradle manualmente.

## Compilar

En un equipo normal:

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

En el chroot ARM64 de este proyecto el `aapt2` del sistema es antiguo. El helper detecta el toolchain x86_64 bajo QEMU y lo usa automáticamente:

```bash
./tools/build.sh :app:assembleDebug
./tools/build.sh :app:assembleRelease
```

Para forzar o desactivar ese comportamiento:

```bash
ARTEX_USE_QEMU_AAPT2=1 ./tools/build.sh :app:assembleDebug
ARTEX_USE_QEMU_AAPT2=0 ./gradlew :app:assembleDebug
```

APKs generados:

- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release.apk`

Si no hay clave de release configurada, el APK release queda **sin firmar**. Nunca se firma una release con la clave de debug.

## Pruebas

Pruebas JVM (red y política de hosts):

```bash
./tools/build.sh :app:testDebugUnitTest
```

Pruebas de instrumentación con emulador conectado:

```bash
./tools/build.sh :app:connectedDebugAndroidTest
```

Cubren:

- montaje de las seis pantallas sin crash;
- navegación desde el estado vacío de Hallazgos;
- refresco real de Ajustes;
- esquema SQLite;
- round-trip, contraseña errónea y manipulación de la copia cifrada.

Para regenerar capturas de las seis pantallas:

```bash
./tools/build.sh :app:connectedDebugAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=com.honer.artexmobile.UiScreenshotTest
```

Las capturas quedan en `files/screenshots/` del almacenamiento externo de la app.

## Instalar

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

El APK original estaba firmado con una clave desconocida. Para instalar esta reconstrucción sobre él hay que desinstalar la app anterior, lo que borra sus datos. Antes:

1. Abre **Ajustes → Datos y copia de seguridad → Exportar copia** en la versión que ya tenga esa función.
2. Si solo tienes el APK original 1.1.0 sin esa función, haz una copia de sus datos con herramientas de backup/root antes de desinstalar.
3. Instala el APK nuevo.
4. Importa la copia desde **Ajustes → Datos y copia de seguridad → Importar copia**.

La copia se cifra con la contraseña que elijas. Sin ella no se puede restaurar.

## Firmar un release

Copia `signing.properties.example` como `signing.properties` y configura una clave propia:

```properties
storeFile=/ruta/a/artex-release.jks
storePassword=...
keyAlias=artex
keyPassword=...
```

Verifica el APK:

```bash
./tools/verify-release.sh
```

El script comprueba manifiesto, ausencia de `debuggable`, firma y tamaño. Consulta [docs/RELEASE.md](docs/RELEASE.md).

## Estructura

```text
app/src/main/java/com/honer/artexmobile/
├── MainActivity.java          # navegación y ciclo de vida
├── App.java                   # inicialización
├── Db.java / DbExtKt.java     # persistencia SQLite
├── Engine.java                # bucle autónomo (F2: migración a Kotlin)
├── EngineService.java         # servicio en primer plano
├── Llm.java / Net.java        # cliente LLM y red
├── Tools.java                 # herramientas y scope
├── Priv.java                  # root / Shizuku / Termux / shell
├── Secure.java                # cifrado de claves con Keystore
├── Backup.java                # exportación/importación cifrada
├── *Screen.java               # pantallas programáticas
└── UiKt.java                  # componentes de interfaz

app/src/test/                  # pruebas JVM
app/src/androidTest/           # pruebas de instrumentación
docs/                         # arquitectura, seguridad, plan y release
tools/                        # build y verificación
```

## Seguridad

El release ya no es debuggable y las claves LLM no se envían por HTTP a hosts públicos. Aun así, el gate y la validación de scope actuales siguen siendo heredados y **no deben considerarse una barrera de seguridad completa** hasta terminar F3. Lee [docs/SECURITY.md](docs/SECURITY.md).

## Documentación

- [Arquitectura](docs/ARCHITECTURE.md)
- [Plan de implementación](docs/PLAN.md)
- [Modelo de seguridad](docs/SECURITY.md)
- [Publicación de releases](docs/RELEASE.md)
- [Notas de reconstrucción](docs/RECONSTRUCTION.md)
- [Auditoría original](docs/AUDIT.md)

## Licencia y créditos

- Licencia: [GNU AGPL-3.0](LICENSE).
- Reconstrucción realizada a partir de `ARTEX Mobile_1.1.0.apk`, paquete `com.honer.artexmobile`.
- Herramientas de análisis: apktool y jadx.
- Proyecto base de servidor consultado: <https://github.com/BaaRai/ARTEX> (no contiene el código fuente de esta app móvil).
- Autor original del APK: no se dispone de código fuente ni aviso de autor verificable en el artefacto; esta reconstrucción no atribuye autoría a personas no verificadas.

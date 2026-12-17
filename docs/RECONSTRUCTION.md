# Notas de reconstrucción

## Origen

- Artefacto: `ARTEX Mobile_1.1.0.apk`
- Paquete: `com.honer.artexmobile`
- versionCode: 2 · versionName: 1.1.0
- minSdk: 24 · targetSdk: 34
- Herramientas: apktool, jadx 1.5.1, inspección de bytecode y recursos.

No se encontró el código fuente móvil en el repositorio base `BaaRai/ARTEX`; su directorio `android/` contiene un analizador Go de APK, no esta aplicación.

## Método

1. Extraer manifiesto y recursos con apktool.
2. Decompilar con jadx `--show-bad-code`.
3. Leer las 33 clases propias y comparar llamadas/constantes con el bytecode.
4. Copiar las clases a un proyecto Gradle nuevo.
5. Sustituir constantes de librerías por literales verificados cuando la dependencia no era necesaria.
6. Reconstruir métodos con bloques perdidos usando los fragmentos de `JADX WARN`, llamadas desde UI y contratos de datos.
7. Compilar y corregir artefactos de Java/Kotlin decompilados.
8. Validar arranque, pantallas y SQLite en emulador.

## Métodos reescritos

- `Engine.loop`: gate, presupuesto, plan, deduplicación de intents y estado `blocked`.
- `Db.setting` y `Db.profiles`: manejo correcto de cursores y cierre.
- `GraphView.setData`: selección de ramas.
- `Tools.hostsIn`, `Tools.inScope`, `Tools.runHttp`, `Tools.runTcp`, `Tools.runRetest`.
- `Engine.pickProfile`.
- `Llm.once`: petición HTTP, parsing y cierre de conexión.
- `MainActivity`: navegación, lambdas y casts.
- `PanelScreen`, `SettingsScreen`, `TerminalScreen`, `FindingsScreen`, `EngineScreen`: artefactos de lambdas y refresco.

## Limpieza aplicada

- Eliminadas anotaciones `@Metadata` y comentarios `compiled from` / `loaded from`.
- Renombrado `ToolsKt.m177short` a `ToolsKt.shortText`.
- Normalizadas llamadas a funciones `$default` de Kotlin stdlib.
- Añadidas pruebas de navegación, red y cifrado.
- Añadidos wrapper, scripts de verificación y documentación.

## Convenciones actuales

- Paquete y nombres de clases originales conservados para facilitar comparación.
- Código Java hasta completar la migración del motor en F2.
- Los comentarios `JADX WARN` que quedan indican deuda de reconstrucción; no se eliminan si documentan una ruta todavía heredada.

## Limitaciones

- No se dispone del código fuente original ni de pruebas del autor.
- Algunas ramas pueden diferir en nombres locales o detalles de decompilación.
- La auditoría de seguridad no sustituye una revisión formal.
- Las fases F2-F6 deben reescribir, no solo maquillar, las rutas críticas heredadas.

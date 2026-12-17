# Arquitectura

## Visión general

ARTEX Mobile es una aplicación Android de una sola actividad que combina un panel local, un motor autónomo y una terminal privilegiada. La persistencia es SQLite y el estado del motor vive hoy en memoria/threads; F2 lo migrará a una capa observable y cancelable.

```text
MainActivity
├── PanelScreen ──────► Db / Stats / WebView
├── EngineScreen ─────► Db / Engine / Gate
├── TerminalScreen ───► Priv / Tools / Db
├── FindingsScreen ───► Db / Engine (retest)
├── GraphScreen ──────► Db / GraphView
└── SettingsScreen ───► Db / Secure / Backup / Priv
```

## Módulos

### Interfaz

- `MainActivity`: contenedor, navegación, permisos y ciclo de vida.
- `*Screen`: pantallas programáticas. Implementan `Refreshable`; el polling actual se sustituirá en F5.
- `UiKt`: factories de vistas, chips, tarjetas y estilos.
- `GraphView`: grafo de relaciones entre tarea, intents, activos, facts y hallazgos.

### Motor

- `Engine`: bucle de planificación, aprobación, ejecución y análisis.
- `EngineService`: notificación persistente del servicio en primer plano.
- `Tools`: ejecución HTTP/TCP/DNS/bash, detección de hosts y scope.
- `Priv`: selección y ejecución de backend privilegiado.
- `TermuxBridge` / `TermuxResultReceiver`: puente con Termux.

### Datos y modelo

- `Db`: esquema, migraciones, consultas y actualizaciones transaccionales.
- `DbExtKt`: estadísticas y actividad agregada.
- Modelos: `Task`, `Intent`, `Evidence`, `Finding`, `Asset`, `Act`, `LlmProfile`, `Stats`.
- `Secure`: cifrado simétrico con clave de Android Keystore.
- `Backup`: exportación/importación de BD y claves con cifrado por contraseña.

### Red y LLM

- `Net`: normalización de URL, clasificación de hosts privados y health check.
- `Llm`: cliente compatible con `/chat/completions`, extracción de JSON y contabilidad de tokens.

## Flujo de una tarea

1. El operador crea una tarea con objetivo, scope y presupuestos.
2. `Engine.start` inicia el servicio y un hilo.
3. El motor lee la tarea, comprueba presupuesto y construye el prompt de planificación.
4. El LLM devuelve objetivos, facts, activos, hallazgos e intents.
5. Los intents nuevos pasan por el gate cuando corresponde.
6. `Tools` ejecuta el intent y guarda una evidencia.
7. El LLM analiza la salida y añade facts/hallazgos.
8. El bucle repite hasta completar el objetivo, agotar el presupuesto o quedar bloqueado.

## Decisiones técnicas

- **Java reconstructivo**: permite arrancar rápido sin inventar comportamientos. Kotlin entrará en F2 para el motor, no como reescritura cosmética.
- **UI programática**: se conserva el enfoque del APK; no se añadieron dependencias de UI pesadas.
- **SQLite**: portable, sin servidor y adecuado para evidencias locales.
- **Keystore**: las claves LLM no se guardan en claro durante el uso normal.
- **Backup cifrado**: la copia es portable entre dispositivos/firmas porque no incluye la clave del Keystore, sino las claves API descifradas y vueltas a cifrar con la contraseña del archivo.

## Deuda técnica explícita

- Motor en `Thread` + `runSeq`, sin persistencia del estado activo.
- Gate y scope heredados con reglas aproximadas.
- Polling de UI y reconstrucción de vistas.
- Consultas N+1 en estadísticas.
- Esquema sin índices.
- Extracción de JSON del LLM frágil.
- Rutas Java decompiladas con nombres artificiales residuales.

Estas deudas están priorizadas en [PLAN.md](PLAN.md).

# Plan de implementación

El plan parte de la auditoría del APK 1.1.0 y prioriza seguridad, estado y experiencia de uso antes de publicar una release definitiva.

## F0 · Baseline compilable — COMPLETA

- [x] Reconstruir recursos, manifiesto y 33 clases Java.
- [x] Sustituir constantes de librerías por literales verificados.
- [x] Reparar métodos perdidos por jadx (`Engine.loop`, `Db.profiles`, `Llm.once`, `Tools.runHttp`, `Tools.inScope`).
- [x] Compilar debug con el toolchain aapt2 correcto.
- [x] Arrancar en emulador y crear SQLite.
- [x] Prueba de instrumentación de las seis pantallas y el esquema.

**Salida:** commit/tag `f0-baseline`, APK debug funcional.

## F1 · Release, red y datos — COMPLETA

- [x] Release con R8, `shrinkResources`, `debuggable=false`.
- [x] No firmar release con clave debug cuando no hay clave propia.
- [x] No prefijar `http://` para hosts públicos.
- [x] Bloquear API keys por HTTP hacia hosts públicos.
- [x] Clasificar IPv4/IPv6 privados y loopback.
- [x] Cerrar conexiones HTTP del cliente LLM.
- [x] Copia completa cifrada con contraseña (AES-GCM + PBKDF2).
- [x] Importación validada antes de sustituir la BD.
- [x] Recuperación de tareas/interrupciones al abrir.
- [x] Pruebas de red, cifrado y release.

**Salida:** release firmado localmente, ~713 KB, sin `debuggable`.

## F2 · Motor persistente y cancelable

- [ ] Migrar `Engine.loop` a Kotlin + coroutines.
- [ ] Unificar `startTask(taskId)` y normalizar estados antes de arrancar.
- [ ] Persistir tarea activa y reanudar al abrir la app.
- [ ] Degradar estados en `finally` ante error, parada o cambio de tarea.
- [ ] Cancelar el comando en curso al detener.
- [ ] Estados `failed` y errores visibles.
- [ ] Pruebas de interrupción, reanudación y presupuesto.

**Criterio de salida:** una tarea nunca queda `running` huérfana; detener interrumpe la ejecución; retest de tarea terminada funciona.

## F3 · Gate y scope estrictos

- [ ] Gate por defecto también para retest.
- [ ] Allowlist por binario/prefijo exacto, no regex.
- [ ] Mostrar comando completo y operadores de shell antes de aprobar.
- [ ] Pasar argumentos sin shell o con `shq()` por argumento.
- [ ] Validar host resuelto y cada redirección HTTP.
- [ ] No tratar loopback como scope autorizado salvo decisión explícita.
- [ ] Pruebas de inyección, redirección y bypass.

**Criterio de salida:** ningún comando puede ejecutar un segundo comando no aprobado ni salir del scope por redirección o representación alternativa.

## F4 · LLM y datos robustos

- [ ] Reintentos con backoff y `Retry-After`.
- [ ] Diferenciar error de configuración de fallo transitorio.
- [ ] Parseo JSON estricto con esquema y errores registrados.
- [ ] Deduplicación de facts y hallazgos.
- [ ] Índices por `task_id` y consultas con `LIMIT`.
- [ ] Estadísticas en una consulta agregada.
- [ ] Presupuesto de tokens basado en estimación, no solo en `usage`.

**Criterio de salida:** un 429/5xx no bloquea definitivamente; un JSON inválido deja actividad visible; no hay hallazgos duplicados.

## F5 · Interfaz práctica

- [x] Navegación compacta en una fila desplazable.
- [x] Acción explícita en el estado vacío de Hallazgos.
- [x] `SettingsScreen.refresh()` funcional.
- [ ] Sustituir polling por flujos observables.
- [ ] Filtros y acciones primarias por tarea/hallazgo.
- [ ] Conservar foco y scroll al refrescar.
- [ ] Accesibilidad: tamaños táctiles, contraste y textos claros.
- [ ] Pruebas de captura y navegación.

**Criterio de salida:** el operador encuentra y ejecuta las operaciones principales sin reconstrucciones molestas ni pérdida de contexto.

## F6 · Auditoría y publicación

- [ ] Revisión completa de la rama.
- [ ] Suite JVM + instrumentación + lint + release.
- [ ] Revisión manual de seguridad y permisos.
- [ ] Notas de versión y migración.
- [ ] Publicación firmada y archivado de fuente.

**Criterio de salida:** todas las verificaciones verdes, sin hallazgos críticos/importantes abiertos.

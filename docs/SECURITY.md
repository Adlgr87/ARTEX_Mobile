# Modelo de seguridad

## Superficie

ARTEX Mobile puede ejecutar comandos con root, Shizuku, Termux o shell local. También envía prompts, evidencias y claves API a un proveedor LLM. El dispositivo y el scope autorizado son la frontera de confianza.

## Controles implementados

- Release sin `debuggable`.
- R8 y reducción de recursos.
- Claves LLM cifradas con Android Keystore durante el uso normal.
- Bloqueo de HTTP hacia hosts públicos para llamadas LLM.
- Normalización que no asume HTTP para dominios públicos.
- Copia de seguridad AES-256-GCM con PBKDF2 y validación SQLite antes de sustituir datos.
- Registro de evidencias de peticiones/respuestas y comandos.
- Permisos mínimos declarados y `allowBackup=false`.

## Limitaciones actuales

Estas limitaciones son conocidas y deben cerrarse antes de considerar la app una barrera de seguridad:

1. **Gate heredado:** la allowlist se evalúa con regex y algunos retests pueden entrar aprobados.
2. **Scope heurístico:** se extraen hosts del texto del comando; variables, proxies y formas alternativas pueden sortearlo.
3. **Shell:** algunos argumentos se concatenan en comandos bash.
4. **Redirecciones:** `runHttp` puede seguir redirecciones sin revalidar el destino.
5. **Loopback:** se considera dentro del scope por defecto.
6. **Servicio:** `START_STICKY` y estado del motor en memoria pueden dejar notificaciones o tareas huérfanas.
7. **Secure:** un fallo de Keystore puede degradar el cifrado a texto plano en el flujo heredado.

La fase F3 endurece gate/scope; F2 cierra el estado del motor; F4 endurece LLM y datos.

## Buenas prácticas para el operador

- Usa un perfil LLM con HTTPS salvo que sea un servidor local de confianza.
- No compartas ni publiques evidencias que contengan secretos.
- Exporta copias con contraseñas largas y guárdalas fuera del dispositivo.
- Revisa siempre el comando completo antes de aprobarlo.
- No uses la app sobre redes o sistemas sin autorización.
- Mantén el emulador/dispositivo de pruebas aislado de datos personales.

## Reportar un problema

No abras un issue público con secretos, evidencias reales o datos de víctimas. Incluye:

- versión de la app y commit;
- dispositivo/Android;
- pasos mínimos de reproducción;
- resultado esperado y observado;
- logcat sin tokens, claves ni datos sensibles.

Contacta de forma privada con el mantenedor del repositorio para hallazgos de seguridad.

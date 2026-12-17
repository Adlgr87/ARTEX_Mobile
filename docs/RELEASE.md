# Publicación de releases

## 1. Preparar la clave

Nunca subas `signing.properties`, `*.jks` ni `*.keystore` al repositorio.

```bash
cp signing.properties.example signing.properties
# Edita signing.properties con tu clave y contraseñas.
```

La clave debe conservarse en un gestor de secretos/backup seguro. Perderla impide publicar actualizaciones para instalaciones existentes.

## 2. Compilar

```bash
./tools/build.sh clean :app:assembleRelease
```

Si no hay clave configurada, Gradle genera un APK release sin firmar. No lo distribuyas como actualización.

## 3. Verificar

```bash
./tools/verify-release.sh
```

Comprobaciones:

- `package`, versión y `targetSdkVersion`;
- ausencia de `application-debuggable`;
- firma APK válida;
- tamaño del artefacto.

También comprueba manualmente:

```bash
aapt2 dump permissions app/build/outputs/apk/release/app-release.apk
aapt2 dump badging app/build/outputs/apk/release/app-release.apk
```

## 4. Probar en dispositivo limpio

1. Desinstala la versión anterior solo después de exportar sus datos.
2. Instala el release.
3. Comprueba arranque, las seis pantallas y la creación de SQLite.
4. Comprueba que `adb shell run-as com.honer.artexmobile` falla con `package not debuggable`.
5. Prueba exportación e importación con una copia real.

## 5. Publicar

- Publica el APK firmado junto con el código fuente correspondiente.
- Genera notas de versión con mejoras, migraciones y limitaciones.
- No incluyas `signing.properties`, logs con secretos ni evidencias reales.
- Conserva el tag y el commit de la release.

## Migración desde el APK original

El APK original 1.1.0 está firmado con una clave desconocida. Android no permite actualizarlo con otra firma. La migración es:

1. Exportar copia desde una versión que ya incluya `Backup`.
2. Desinstalar el original.
3. Instalar la reconstrucción.
4. Importar la copia.

Si el dispositivo solo tiene el APK original sin exportación, es necesario respaldar sus datos con root/backup antes de desinstalar.

#!/bin/sh
# Verifica el APK release: manifiesto, firma y tamaño.
set -eu
cd "$(dirname "$0")/.."

APK="${1:-app/build/outputs/apk/release/app-release.apk}"
AAPT2="${AAPT2_BIN:-$PWD/tools/aapt2}"
APKSIGNER="${APKSIGNER_BIN:-}"

if [ ! -f "$APK" ]; then
    echo "No existe $APK. Ejecuta ./tools/build.sh :app:assembleRelease" >&2
    exit 1
fi

if [ -z "$APKSIGNER" ]; then
    SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-/opt/antigem/android-sdk}}"
    if [ -x "$SDK/build-tools/36.0.0/apksigner" ]; then
        APKSIGNER="$SDK/build-tools/36.0.0/apksigner"
    else
        APKSIGNER="$(command -v apksigner || true)"
    fi
fi

badging="$($AAPT2 dump badging "$APK")"
printf '%s\n' "$badging" | grep -E "^package:|^application-label:|^targetSdkVersion:"

if printf '%s\n' "$badging" | grep -q "application-debuggable"; then
    echo "ERROR: el APK release es debuggable" >&2
    exit 1
fi

if [ -n "$APKSIGNER" ] && [ -x "$APKSIGNER" ]; then
    "$APKSIGNER" verify --verbose "$APK"
else
    echo "AVISO: no se encontró apksigner; no se pudo verificar la firma" >&2
    exit 2
fi

bytes="$(wc -c < "$APK" | tr -d ' ')"
echo "OK: release sin debuggable, firmado, $bytes bytes"

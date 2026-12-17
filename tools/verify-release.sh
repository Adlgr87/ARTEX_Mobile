#!/bin/sh
# Verifica el APK release: manifiesto, valores esperados, firma y tamaño.
set -eu
cd "$(dirname "$0")/.."

APK="${1:-app/build/outputs/apk/release/app-release.apk}"
AAPT2="${AAPT2_BIN:-$PWD/tools/aapt2}"
APKSIGNER="${APKSIGNER_BIN:-}"
EXPECTED_CERT_SHA256="${ARTEX_RELEASE_CERT_SHA256:-}"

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

# Valores esperados (se actualizan con cada release).
check() {
    local pattern="$1" label="$2"
    if ! printf '%s\n' "$badging" | grep -qE "$pattern"; then
        echo "ERROR: $label no coincide: $pattern" >&2
        printf '%s\n' "$badging" >&2
        exit 1
    fi
}

check "^package: name='com\.honer\.artexmobile'" "applicationId"
check "^package:.*versionCode='3'" "versionCode"
check "^package:.*versionName='1\.1\.0-rebuild'" "versionName"
check "^targetSdkVersion:'34'" "targetSdkVersion"

if printf '%s\n' "$badging" | grep -q "application-debuggable"; then
    echo "ERROR: el APK release es debuggable" >&2
    exit 1
fi

if [ -n "$APKSIGNER" ] && [ -x "$APKSIGNER" ]; then
    "$APKSIGNER" verify --verbose "$APK"
    if [ -n "$EXPECTED_CERT_SHA256" ]; then
        actual="$("$APKSIGNER" print-certs "$APK" | grep -i "SHA-256:" | head -1 | awk '{print $NF}' | tr '[:upper:]' '[:lower:]')"
        if [ "$actual" != "$EXPECTED_CERT_SHA256" ]; then
            echo "ERROR: certificado release inesperado: $actual (esperado $EXPECTED_CERT_SHA256)" >&2
            exit 1
        fi
    fi
else
    echo "AVISO: no se encontró apksigner; no se pudo verificar la firma" >&2
    exit 2
fi

bytes="$(wc -c < "$APK" | tr -d ' ')"
echo "OK: release sin debuggable, firmado, $bytes bytes"

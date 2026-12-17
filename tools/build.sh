#!/bin/sh
# Build helper portable.
#
# En equipos normales deja que AGP descargue su aapt2 oficial desde Maven.
# En el chroot ARM64 de este proyecto se puede activar el aapt2 x86_64 bajo
# QEMU con ARTEX_USE_QEMU_AAPT2=1 (o automáticamente si existe el toolchain).
set -e
cd "$(dirname "$0")/.."

GRADLE="${GRADLE_BIN:-./gradlew}"

use_qemu_aapt2=0
if [ "${ARTEX_USE_QEMU_AAPT2:-0}" = "1" ]; then
    use_qemu_aapt2=1
elif command -v qemu-x86_64 >/dev/null 2>&1; then
    if [ -n "${ARTEX_AAPT2_ROOT:-}" ] || [ -d /home/ubuntu/.artex-toolchain/aapt2-x86 ]; then
        use_qemu_aapt2=1
    fi
fi

if [ "$use_qemu_aapt2" = "1" ] && [ -x ./tools/aapt2 ]; then
    set -- -Pandroid.aapt2FromMavenOverride="$PWD/tools/aapt2" "$@"
fi

exec "$GRADLE" --no-daemon "$@"

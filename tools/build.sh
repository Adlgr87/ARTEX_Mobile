#!/bin/sh
# Build helper: usa el aapt2 correcto (el del sistema es de 2016 y rompe el link).
set -e
cd "$(dirname "$0")/.."
GRADLE="${GRADLE_BIN:-/tmp/opencode/gradle/gradle-8.9/bin/gradle}"
if [ -x ./gradlew ]; then GRADLE=./gradlew; fi
exec "$GRADLE" --no-daemon \
  -Pandroid.aapt2FromMavenOverride="$PWD/tools/aapt2" \
  "$@"

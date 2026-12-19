#!/usr/bin/env sh
set -eu

cd "$(dirname "$0")"

if ! command -v gradle >/dev/null 2>&1; then
    echo "Gradle 8.9 is required. Install Gradle or run the GitHub Actions workflow." >&2
    exit 1
fi

gradle --version | grep -q 'Gradle 8\.9' || {
    echo "This project uses Gradle 8.9. Select Gradle 8.9 and retry." >&2
    exit 1
}

gradle --no-daemon assembleDebug
echo "APK: app/build/outputs/apk/debug/app-debug.apk"

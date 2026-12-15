
#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
./gradlew assembleDebug
cp app/build/outputs/apk/debug/app-debug.apk ./Sync.apk
echo "APK -> $(pwd)/Sync.apk"

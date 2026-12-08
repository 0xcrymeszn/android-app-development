#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
jar=gradle/wrapper/gradle-wrapper.jar
expected=498495120a03b9a6ab5d155f5de3c8f0d986a449153702fb80fc80e134484f17
if [ ! -f "$jar" ]; then
    curl --fail --location --retry 2 'https://raw.githubusercontent.com/gradle/gradle/v8.9.0/gradle/wrapper/gradle-wrapper.jar' -o "$jar.tmp"
    mv "$jar.tmp" "$jar"
fi
if command -v sha256sum >/dev/null 2>&1; then
    actual=$(sha256sum "$jar" | cut -d ' ' -f 1)
else
    actual=$(shasum -a 256 "$jar" | cut -d ' ' -f 1)
fi
if [ "$actual" != "$expected" ]; then
    rm -f "$jar"
    echo 'Gradle wrapper checksum does not match. Please retry.' >&2
    exit 1
fi
printf '%s\n' 'Gradle wrapper ready. Open the DailyTaskTracker folder in Android Studio.'

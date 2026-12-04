#!/bin/sh
if command -v gradle >/dev/null 2>&1; then exec gradle "$@"; fi
echo 'Gradle 8.7+ is required. This archive contains the Android Gradle project, not a compiled APK.' >&2
exit 1

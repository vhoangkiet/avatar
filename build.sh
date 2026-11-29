#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
rm -rf "$ROOT/build_classes"
mkdir -p "$ROOT/build_classes"

find "$ROOT/src" -name '*.java' > "$ROOT/.sources.txt"
javac --release 8 -encoding UTF-8 -cp "$ROOT/j2me-api.jar" -d "$ROOT/build_classes" @"$ROOT/.sources.txt"
rm -f "$ROOT/.sources.txt"

cp -r "$ROOT/res/." "$ROOT/build_classes/"
jar cfm "$ROOT/AVATAR_NST_rebuilt.jar" "$ROOT/res/META-INF/MANIFEST.MF" -C "$ROOT/build_classes" .
echo "Built $ROOT/AVATAR_NST_rebuilt.jar ($(wc -c < "$ROOT/AVATAR_NST_rebuilt.jar") bytes)"


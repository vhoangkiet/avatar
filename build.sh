#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"

if [ ! -f "$ROOT/j2me-api.jar" ]; then
  rm -rf "$ROOT/build_j2me"
  mkdir -p "$ROOT/build_j2me"
  find "$ROOT/lib_j2me" -name '*.java' > "$ROOT/.j2me_sources.txt"
  javac --release 8 -encoding UTF-8 -d "$ROOT/build_j2me" @"$ROOT/.j2me_sources.txt"
  jar cf "$ROOT/j2me-api.jar" -C "$ROOT/build_j2me" .
  rm -rf "$ROOT/build_j2me" "$ROOT/.j2me_sources.txt"
fi

rm -rf "$ROOT/build_classes"
mkdir -p "$ROOT/build_classes"

find "$ROOT/src" -name '*.java' > "$ROOT/.sources.txt"
javac --release 8 -encoding UTF-8 -cp "$ROOT/j2me-api.jar" -d "$ROOT/build_classes" @"$ROOT/.sources.txt"
rm -f "$ROOT/.sources.txt"

cp -r "$ROOT/res/." "$ROOT/build_classes/"
jar cfm "$ROOT/AVATAR_NST_rebuilt.jar" "$ROOT/res/META-INF/MANIFEST.MF" -C "$ROOT/build_classes" .
echo "Built $ROOT/AVATAR_NST_rebuilt.jar ($(wc -c < "$ROOT/AVATAR_NST_rebuilt.jar") bytes)"

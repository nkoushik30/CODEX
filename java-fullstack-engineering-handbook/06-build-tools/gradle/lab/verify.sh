#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
"${JAVA_HOME:?set JAVA_HOME}/bin/javac" --release 21 -Xlint:all -Werror -d "$build/classes" src/main/java/example/BuildGreeting.java
"${JAVA_HOME}/bin/jar" --create --file "$build/gradle-smoke.jar" --main-class example.BuildGreeting -C "$build/classes" .
actual="$("${JAVA_HOME}/bin/java" -jar "$build/gradle-smoke.jar" Codex)"
test "$actual" = 'Built for Codex'

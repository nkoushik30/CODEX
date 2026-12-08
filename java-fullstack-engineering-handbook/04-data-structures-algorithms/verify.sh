#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/javac" ]]; then
  compiler=("$JAVA_HOME/bin/javac"); runtime=("$JAVA_HOME/bin/java"); release=(--release 21)
elif command -v javac >/dev/null 2>&1; then
  compiler=(javac); runtime=(java); release=(--release 21)
else
  compiler=(java -m jdk.compiler/com.sun.tools.javac.Main); runtime=(java); release=()
fi
"${compiler[@]}" "${release[@]}" -Xlint:all -Werror -d "$build" lab/AlgorithmsLab.java lab/AlgorithmsLabChecks.java lab/AlgorithmPatterns.java lab/AlgorithmPatternsChecks.java
"${runtime[@]}" -ea -cp "$build" lab.AlgorithmsLabChecks
"${runtime[@]}" -ea -cp "$build" lab.AlgorithmPatternsChecks

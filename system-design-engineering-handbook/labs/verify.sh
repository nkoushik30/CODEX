#!/usr/bin/env bash
set -euo pipefail
root=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)
build=$(mktemp -d)
trap 'rm -rf -- "$build"' EXIT
java_tool=java
javac_tool=javac
if [[ -n ${JAVA_HOME:-} ]]; then
    java_tool="$JAVA_HOME/bin/java"
    javac_tool="$JAVA_HOME/bin/javac"
fi
"$javac_tool" --release 21 -Xlint:all -Werror -d "$build" "$root"/java/*.java "$root"/tests/*.java
"$java_tool" -cp "$build" DesignLabChecks

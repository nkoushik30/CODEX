#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
"$JAVA_HOME/bin/javac" --release 21 -Xlint:all -Werror -d "$build" lab/CollectionsLab.java lab/CollectionsLabChecks.java
"$JAVA_HOME/bin/java" -cp "$build" lab.CollectionsLabChecks

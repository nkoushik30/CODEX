#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
"${MVN:?set MVN to a Maven executable}" -B -ntp -o -Dmaven.repo.local="${MAVEN_REPO_LOCAL:-${TMPDIR:-/tmp}/codex-maven-repository}" validate
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
"${JAVA_HOME:?set JAVA_HOME}/bin/javac" --release 21 -Xlint:all -Werror -d "$build/classes" src/main/java/example/Greeting.java
"${JAVA_HOME}/bin/jar" --create --file "$build/maven-smoke.jar" --main-class example.Greeting -C "$build/classes" .
actual="$("${JAVA_HOME}/bin/java" -jar "$build/maven-smoke.jar" Codex)"
test "$actual" = 'Hello, Codex'

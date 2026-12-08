#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
javac --release 21 -Xlint:all -Werror -d "$build" lab/TransportModel.java lab/tests/TransportModelChecks.java
java -cp "$build" lab.TransportModelChecks
java -cp "$build" lab.TransportModel

#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "${BASH_SOURCE[0]}")"
build_dir="$(mktemp -d)"
trap 'rm -rf "$build_dir"' EXIT
java_bin="${JAVA_HOME:+$JAVA_HOME/bin/}"
"${java_bin}javac" --release 21 -encoding UTF-8 -Xlint:all -Werror -d "$build_dir" \
    examples/src/handbook/routing/RoutingLab.java tests/handbook/routing/RoutingLabChecks.java
"${java_bin}java" -cp "$build_dir" handbook.routing.RoutingLabChecks
actual=$("${java_bin}java" -cp "$build_dir" handbook.routing.RoutingLab)
expected=$'14\ncold-chain shipment\nstandard chilled shipment'
if [[ "$actual" != "$expected" ]]; then
    printf 'Unexpected dispatch trace:\n%s\n' "$actual" >&2
    exit 1
fi
printf '%s\n' "$actual"

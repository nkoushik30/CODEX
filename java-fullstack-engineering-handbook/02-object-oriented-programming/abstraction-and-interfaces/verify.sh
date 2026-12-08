#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "${BASH_SOURCE[0]}")"
build_dir="$(mktemp -d)"
trap 'rm -rf "$build_dir"' EXIT
java_bin="${JAVA_HOME:+$JAVA_HOME/bin/}"
"${java_bin}javac" --release 21 -encoding UTF-8 -Xlint:all -Werror -d "$build_dir" \
  examples/src/handbook/payments/SettlementLab.java tests/handbook/payments/SettlementLabChecks.java
"${java_bin}java" -cp "$build_dir" handbook.payments.SettlementLabChecks
"${java_bin}java" -cp "$build_dir" handbook.payments.SettlementLab

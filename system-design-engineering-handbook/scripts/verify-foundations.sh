#!/usr/bin/env bash
set -euo pipefail

root=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
module="$root/01-system-design-fundamentals/introduction-to-system-design"
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT

java_tool=java
javac_tool=javac
if [[ -n ${JAVA_HOME:-} ]]; then
    java_tool="$JAVA_HOME/bin/java"
    javac_tool="$JAVA_HOME/bin/javac"
fi

"$javac_tool" --release 21 -Xlint:all -Werror -d "$work/classes" \
    "$module"/implementations/java/src/handbook/design/reservation/*.java \
    "$module"/tests/java/handbook/design/reservation/*.java
"$java_tool" -cp "$work/classes" handbook.design.reservation.ReservationChecks
actual=$("$java_tool" -cp "$work/classes" handbook.design.reservation.ReservationDemo)
expected=$'first=RESERVED\nreplay=RESERVED\nchanged=KEY_CONFLICT\nother=UNAVAILABLE\nremaining=1\naverage_rps=2.78 peak_rps=27.78 retained_bytes=2592000000'
if [[ $actual != "$expected" ]]; then
    printf 'Expected:\n%s\nActual:\n%s\n' "$expected" "$actual" >&2
    exit 1
fi
printf '\nVerified demonstration output:\n%s\n' "$actual"

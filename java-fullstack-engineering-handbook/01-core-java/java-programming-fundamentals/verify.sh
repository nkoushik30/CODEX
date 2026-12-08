#!/usr/bin/env bash
set -euo pipefail
root=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT
java_tool=java
javac_tool=javac
if [[ -n ${JAVA_HOME:-} ]]; then
    java_tool="$JAVA_HOME/bin/java"
    javac_tool="$JAVA_HOME/bin/javac"
fi
"$javac_tool" --release 21 -encoding UTF-8 -Xlint:all -Werror -d "$work" \
    "$root"/examples/src/handbook/fundamentals/*.java "$root"/tests/handbook/fundamentals/*.java
"$java_tool" -cp "$work" handbook.fundamentals.QuoteChecks
"$java_tool" -cp "$work" handbook.fundamentals.TypeProbe > "$work/probe.txt"
expected=$'int sum wraps=-2147483648\nwiden before sum=2147483648\nnarrowed byte=-126\nfallback=0\nsame identity=false\nsame value=true\nshort circuit=false\nunsigned shift=3'
[[ $(<"$work/probe.txt") == "$expected" ]]
"$java_tool" -cp "$work" handbook.fundamentals.QuoteCli 1199 3 1000 825 3
printf 'Verified type probe output.\n'
"$java_tool" -cp "$work" handbook.fundamentals.ShelfChecks
"$java_tool" -cp "$work" handbook.fundamentals.ShelfCli summary
"$java_tool" -cp "$work" handbook.fundamentals.ShelfCli locate 4
"$java_tool" -cp "$work" handbook.fundamentals.ShipmentChecks
"$java_tool" -cp "$work" handbook.fundamentals.TextProbe > "$work/text.txt"
expected_text=$'utf16=3 codepoints=2\nsame=false nfc=true\nqty=17 tag=note'
[[ $(<"$work/text.txt") == "$expected_text" ]]
cat "$work/text.txt"
printf 'BK-1\tBook\t2\nBK-2\tMemo\t3\n' | "$java_tool" -cp "$work" handbook.fundamentals.ShipmentCli -

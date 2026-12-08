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
    "$root"/examples/src/handbook/objects/*.java "$root"/tests/handbook/objects/*.java
"$java_tool" -cp "$work" handbook.objects.StockLotChecks
"$java_tool" -cp "$work" handbook.objects.InitializationTrace > "$work/trace"
[[ $(<"$work/trace") == $'first construction\nbase.static.field\nbase.static.block\nchild.static.field\nchild.static.block\nbase.instance.field\nbase.instance.block\nbase.constructor\nchild.instance.field\nchild.instance.block\nchild.constructor.first\nchild.delegating.body\nsecond construction\nbase.instance.field\nbase.instance.block\nbase.constructor\nchild.instance.field\nchild.instance.block\nchild.constructor.second' ]]
printf 'Verified static, superclass, field, block and delegation order.\n'
"$java_tool" -cp "$work" handbook.objects.StockDemo

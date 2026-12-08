#!/usr/bin/env bash
set -euo pipefail

root=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
src="$root/01-core-java/java-ecosystem-and-architecture/examples/src"
work=$(mktemp -d)
trap 'rm -rf -- "$work"' EXIT

java_tool=(java)
javac_tool=(javac)
jar_tool=(jar)
javap_tool=(javap)
if [[ -n ${JAVA_HOME:-} ]]; then
    java_tool=("$JAVA_HOME/bin/java")
    javac_tool=("$JAVA_HOME/bin/javac")
    jar_tool=("$JAVA_HOME/bin/jar")
    javap_tool=("$JAVA_HOME/bin/javap")
fi

assert_output() {
    local expected=$1
    shift
    local actual
    actual=$("$@")
    if [[ $actual != "$expected" ]]; then
        printf 'Expected %s\nReceived %s\n' "$expected" "$actual" >&2
        return 1
    fi
}

assert_failure() {
    local expected_status=$1 expected_output=$2
    shift 2
    local actual_status=0 actual_output
    actual_output=$("$@" 2>&1) || actual_status=$?
    if [[ $actual_status != "$expected_status" || $actual_output != "$expected_output" ]]; then
        printf 'Expected status %s and output %s\nReceived status %s and output %s\n' \
            "$expected_status" "$expected_output" "$actual_status" "$actual_output" >&2
        return 1
    fi
}

sources=("$src"/handbook/runtime/*.java "$src"/handbook/runtime/plugins/*.java)
"${javac_tool[@]}" --release 21 -Xlint:all -Werror -d "$work/classes" "${sources[@]}"
launch=("${java_tool[@]}" -cp "$work/classes")
assert_output 'Hello, Java.' "${launch[@]}" handbook.runtime.HelloRuntime
assert_output 'Hello, Ada Lovelace.' "${launch[@]}" handbook.runtime.HelloRuntime 'Ada Lovelace'
assert_output 'Hello, Ada.' "${java_tool[@]}" "$src/handbook/runtime/HelloRuntime.java" Ada

"${jar_tool[@]}" --create --file "$work/hello.jar" --main-class handbook.runtime.HelloRuntime -C "$work/classes" .
assert_output 'Hello, Ada.' "${java_tool[@]}" -jar "$work/hello.jar" Ada
"${javap_tool[@]}" -v -c -classpath "$work/classes" handbook.runtime.HelloRuntime > "$work/bytecode.txt"
rg -q 'major version: 65' "$work/bytecode.txt"
rg -q 'arraylength' "$work/bytecode.txt"

assert_output $'same binary name: true\nsame type: false\nisolated loader owns child: true\nrequest child initialization\nmarker initialized' \
    "${launch[@]}" handbook.runtime.LoaderProbe
assert_output 'checksum=102299296' "${launch[@]}" handbook.runtime.WorkloadProbe
assert_output 'retained_blocks=64 checksum=2016' \
    "${java_tool[@]}" -Xms32m -Xmx32m -cp "$work/classes" handbook.runtime.WorkloadProbe allocate
assert_failure 2 'Usage: WorkloadProbe [allocate]' "${launch[@]}" handbook.runtime.WorkloadProbe wrong

gate=("${launch[@]}" handbook.runtime.ReleaseGate)
class_file="$work/classes/handbook/runtime/HelloRuntime.class"
assert_output 'Accepted header: class version 65.0 for Java 21' "${gate[@]}" 21 "$class_file"
assert_failure 1 'Rejected: class version 65.0 for Java 17' "${gate[@]}" 17 "$class_file"
"${javac_tool[@]}" --release 17 -d "$work/older" "$src/handbook/runtime/HelloRuntime.java"
assert_output 'Accepted header: class version 61.0 for Java 17' \
    "${gate[@]}" 17 "$work/older/handbook/runtime/HelloRuntime.class"
printf '\312\376\272\276\377\377\000\101' > "$work/preview.header"
assert_failure 1 'Rejected: class version 65.65535 for Java 21' "${gate[@]}" 21 "$work/preview.header"
printf '\312\376\272\276' > "$work/truncated.header"
assert_failure 1 'Rejected: truncated class header' "${gate[@]}" 21 "$work/truncated.header"
printf '\312\376\272\276\000\001\000\101' > "$work/bad-minor.header"
assert_failure 1 'Rejected: invalid minor version 1 for class major 65' "${gate[@]}" 21 "$work/bad-minor.header"
printf 'invalid class' > "$work/invalid.header"
assert_failure 1 'Rejected: invalid class magic' "${gate[@]}" 21 "$work/invalid.header"
assert_failure 1 'Rejected: unable to read class file' "${gate[@]}" 21 "$work/missing.class"
assert_failure 2 'Usage: ReleaseGate <17|21> <class-file>' "${gate[@]}" 25 "$class_file"

printf 'Java runtime examples passed (19 checks).\n'

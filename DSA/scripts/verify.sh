#!/usr/bin/env bash
set -euo pipefail
handbook_dir=$(cd "$(dirname "$0")/.." && pwd)
build_dir=$(mktemp -d)
trap 'rm -rf "$build_dir"' EXIT
# Prefer genuine Java 17 API checks. Some managed images omit ct.sym.
java_command=(java)
if [[ -n "${DSA_JAVA_HOME:-}" ]]; then
    compiler=("$DSA_JAVA_HOME/bin/javac")
    java_command=("$DSA_JAVA_HOME/bin/java")
elif command -v javac >/dev/null 2>&1; then
    compiler=(javac)
else
    compiler=(java -m jdk.compiler/com.sun.tools.javac.Main)
fi
"${java_command[@]}" -version
printf 'class CompilerProbe {}\n' > "$build_dir/CompilerProbe.java"
if "${compiler[@]}" --release 17 -d "$build_dir" "$build_dir/CompilerProbe.java" 2>"$build_dir/probe.log"; then
    flags=(--release 17 -Xlint:all -Werror)
    printf '%s\n' 'Compiler mode: --release 17 (language and platform API checked)'
else
    cat "$build_dir/probe.log"
    flags=(-source 17 -target 17 -Xlint:all,-options -Werror)
    printf '%s\n' 'Compiler mode: Java 17 source/bytecode, JDK 21 APIs; API compatibility NOT verified'
fi
# All example/check class names are unique; one compiler invocation avoids repeated JVM startup.
# Judge classes still compile in independent directories below.
mapfile -d '' curriculum_sources < <(find "$handbook_dir" -name '*.java' \( -path '*/examples/*' -o -path '*/tests/*' \) -print0 | sort -z)
mkdir "$build_dir/curriculum"
"${compiler[@]}" "${flags[@]}" -d "$build_dir/curriculum" "${curriculum_sources[@]}"
sources=0
while IFS= read -r -d '' file; do
    "${java_command[@]}" -cp "$build_dir/curriculum" "$(basename "$file" .java)"
    sources=$((sources+1))
done < <(find "$handbook_dir" -path '*/examples/*.java' -print0 | sort -z)
while IFS= read -r -d '' file; do
    "${java_command[@]}" -cp "$build_dir/curriculum" "$(basename "$file" .java)"
done < <(find "$handbook_dir" -path '*/tests/*Checks.java' -print0 | sort -z)
# Isolate duplicate Solution classes and the judge fixture per problem.
wrappers=0
while IFS= read -r -d '' solution; do
    problem=$(basename "$(dirname "$solution")")
    isolated=$(mktemp -d "$build_dir/judge-$problem.XXXXXX")
    cat > "$isolated/TreeNode.java" <<'JAVA'
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) { this.val = val; }
}
JAVA
    cat > "$isolated/ListNode.java" <<'JAVA'
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}
JAVA
    case "$problem" in
    138)
        cat > "$isolated/Node.java" <<'JAVA'
class Node { int val; Node next, random; Node(int val) { this.val = val; } }
JAVA
        ;;
    430)
        cat > "$isolated/Node.java" <<'JAVA'
class Node { int val; Node prev, next, child; Node(int val) { this.val = val; } }
JAVA
        ;;
    esac
    judge_sources=("$isolated/TreeNode.java" "$isolated/ListNode.java" "$solution")
    if [[ -f "$isolated/Node.java" ]]; then judge_sources+=("$isolated/Node.java"); fi
    if [[ -f "$(dirname "$solution")/JudgeChecks.java" ]]; then
        judge_sources+=("$(dirname "$solution")/JudgeChecks.java")
    fi
    "${compiler[@]}" "${flags[@]}" -d "$isolated" "${judge_sources[@]}"
    if [[ -f "$(dirname "$solution")/JudgeChecks.java" ]]; then
        "${java_command[@]}" -cp "$isolated" JudgeChecks
    fi
    wrappers=$((wrappers+1))
done < <(find "$handbook_dir" -path '*/leetcode-solutions/*' \( -name Solution.java -o -name NumMatrix.java -o -name NumArray.java -o -name LRUCache.java -o -name LFUCache.java -o -name MyLinkedList.java -o -name MinStack.java -o -name MyQueue.java -o -name MyStack.java -o -name MyCircularQueue.java -o -name MyCircularDeque.java -o -name Codec.java -o -name BSTIterator.java -o -name MedianFinder.java -o -name KthLargest.java -o -name RandomizedSet.java \) -print0 | sort -z)
printf 'Standalone examples compiled and executed: %s; isolated judge wrappers compiled: %s\n' "$sources" "$wrappers"
python3 "$handbook_dir/scripts/audit.py"

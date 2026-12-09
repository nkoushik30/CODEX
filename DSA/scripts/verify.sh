#!/usr/bin/env bash
set -euo pipefail
handbook_dir=$(cd "$(dirname "$0")/.." && pwd)
build_dir=$(mktemp -d)
trap 'rm -rf "$build_dir"' EXIT
# Prefer genuine Java 17 API checks. Some managed images omit ct.sym.
if command -v javac >/dev/null 2>&1; then
    compiler=(javac)
else
    compiler=(java -m jdk.compiler/com.sun.tools.javac.Main)
fi
printf 'class CompilerProbe {}\n' > "$build_dir/CompilerProbe.java"
if "${compiler[@]}" --release 17 -d "$build_dir" "$build_dir/CompilerProbe.java" 2>"$build_dir/probe.log"; then
    flags=(--release 17 -Xlint:all -Werror)
    printf '%s\n' 'Compiler mode: --release 17 (language and platform API checked)'
else
    cat "$build_dir/probe.log"
    flags=(-source 17 -target 17 -Xlint:all,-options -Werror)
    printf '%s\n' 'Compiler mode: Java 17 source/bytecode, JDK 21 APIs; API compatibility NOT verified'
fi
sources=0
while IFS= read -r -d '' file; do
    case "$file" in */examples/*.java)
        name=$(basename "$file" .java)
        destination="$build_dir/$name"
        mkdir -p "$destination"
        "${compiler[@]}" "${flags[@]}" -sourcepath "$(dirname "$file")" -d "$destination" "$file"
        java -cp "$destination" "$name"
        sources=$((sources+1))
        ;;
    esac
done < <(find "$handbook_dir" -name '*.java' -print0 | sort -z)
mkdir "$build_dir/trees"
"${compiler[@]}" "${flags[@]}" -d "$build_dir/trees" \
 "$handbook_dir/13-trees/examples/TreeTraversals.java" \
 "$handbook_dir/13-trees/tests/TreeTraversalsChecks.java" \
 "$handbook_dir/13-trees/examples/TraversalExercises.java" \
 "$handbook_dir/13-trees/tests/TraversalExercisesChecks.java"
java -cp "$build_dir/trees" TreeTraversalsChecks
java -cp "$build_dir/trees" TraversalExercisesChecks
mkdir "$build_dir/graph-paths"
"${compiler[@]}" "${flags[@]}" -d "$build_dir/graph-paths" \
 "$handbook_dir/18-graphs/examples/GraphPaths.java" \
 "$handbook_dir/18-graphs/tests/GraphPathsChecks.java"
java -cp "$build_dir/graph-paths" GraphPathsChecks
mkdir "$build_dir/mst"
"${compiler[@]}" "${flags[@]}" -d "$build_dir/mst" \
 "$handbook_dir/18-graphs/examples/MinimumSpanningForest.java" \
 "$handbook_dir/18-graphs/tests/MinimumSpanningForestChecks.java"
java -cp "$build_dir/mst" MinimumSpanningForestChecks
mkdir "$build_dir/dp"
"${compiler[@]}" "${flags[@]}" -d "$build_dir/dp" \
 "$handbook_dir/19-dynamic-programming/examples/DpPatterns.java" \
 "$handbook_dir/19-dynamic-programming/tests/DpPatternsChecks.java" \
 "$handbook_dir/19-dynamic-programming/examples/DpExercises.java" \
 "$handbook_dir/19-dynamic-programming/tests/DpExercisesChecks.java"
java -cp "$build_dir/dp" DpPatternsChecks
java -cp "$build_dir/dp" DpExercisesChecks
mkdir "$build_dir/core"
core_sources=(
 "$handbook_dir/01-arrays/examples/ArrayAlgorithms.java"
 "$handbook_dir/02-strings/examples/StringAlgorithms.java"
 "$handbook_dir/03-hashing/examples/HashPatterns.java"
 "$handbook_dir/04-two-pointers/examples/TwoPointerPatterns.java"
 "$handbook_dir/05-sliding-window/examples/WindowPatterns.java"
 "$handbook_dir/06-prefix-range/examples/PrefixPatterns.java"
 "$handbook_dir/07-searching/examples/SearchAlgorithms.java"
 "$handbook_dir/tests/CorePatternsChecks.java"
)
"${compiler[@]}" "${flags[@]}" -d "$build_dir/core" "${core_sources[@]}"
java -cp "$build_dir/core" CorePatternsChecks
mkdir "$build_dir/trie"
"${compiler[@]}" "${flags[@]}" -d "$build_dir/trie" \
 "$handbook_dir/20-tries/examples/CountingTrie.java" \
 "$handbook_dir/20-tries/tests/CountingTrieChecks.java" \
 "$handbook_dir/20-tries/tests/TrieExtensionsChecks.java"
java -cp "$build_dir/trie" CountingTrieChecks
java -cp "$build_dir/trie" TrieExtensionsChecks
# Isolate duplicate Solution classes and the judge fixture per problem.
for problem in 144 94 145 102; do
    isolated="$build_dir/judge-$problem"
    mkdir "$isolated"
    cat > "$isolated/TreeNode.java" <<'JAVA'
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) { this.val = val; }
}
JAVA
    "${compiler[@]}" "${flags[@]}" -d "$isolated" "$isolated/TreeNode.java" \
        "$handbook_dir/13-trees/leetcode-solutions/$problem/Solution.java"
done
printf 'Standalone examples compiled and executed: %s; isolated judge wrappers compiled: 4\n' "$sources"
python3 "$handbook_dir/scripts/audit.py"

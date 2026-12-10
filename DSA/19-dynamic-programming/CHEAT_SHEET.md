# Chapter 19: Dynamic Programming — Cheat Sheet

- Define input constraints and return contract before selecting an algorithm.
- State the invariant and prove why each update preserves it.
- Test empty, singleton, duplicate, extreme and overflow-sensitive cases.
- Java target: 17; prefer explicit types, safe arithmetic and `ArrayDeque` for stacks/queues.
- See [the Java reference](../JAVA_DSA_REFERENCE.md) and [complexity sheet](../COMPLEXITY_CHEAT_SHEET.md).

DP foundations: write state/meaning, legal transitions, base/unreachable semantics and dependency order. Cache null separately from zero. Exact F/stairs counts grow in bit width; rolling is constant references, not bytes. Frog energy uses index; crossing needs(index,lastJump). Right/down counts add disjoint last moves, blocked cells reset0. Signed grid costs use min and exact sums. Triangle c/c+1 permits left-to-right rolling; falling prior c−1/c/c+1 needs a fresh row.

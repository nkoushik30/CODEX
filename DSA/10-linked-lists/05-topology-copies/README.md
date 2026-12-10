# Flattening multilevel links and deep-copying random pointers

## A — Purpose and contract

A linked topology includes identity relationships, not only values. MultiNode has previous/next/child; flatten consumes a trusted unique acyclic next/child hierarchy in depth-first child-before-next order, clears child and repairs backward links. Previous back-links are not traversed for acyclicity. RandomNode has next/random; next must be null-terminated acyclic, while random can self/cross-cycle within that chain. Copy outputs fresh nodes with the same indexed topology.

## B — Invariant and correctness

Flatten's stack holds unvisited continuations. Push old next then child so LIFO visits child first; append popped node after the last flattened node, set previous, clear child. Each unique reachable node is processed once, then final tail.next/head.previous are null. Map copy first creates one fresh node per original identity, then assigns edges through that bijection; equal values cannot merge identities. It rejects external random references without changing original. Interleaving inserts each clone after its original, making original.random.next the target clone; after random assignment unweave both next chains, restoring original on normal completion.

## C — Model

```text
original A(7)->B(7), A.random=B, B.random=A
clone    A'(7)->B'(7), A'.random=B', B'.random=A'
interleave temporarily A->A'->B->B'
flatten: 1->2 with1.child=3 ->1->3->2, all child=null
```

## D — Steps

For flatten capture/push original successors before overwriting output links; preserve child-before-next DFS order and repair both directions. For map copy use IdentityHashMap, validate random membership and never mutate original. For interleaving require valid internal random targets and structural ownership, allocate all adjacent clones before translating random, then separate. The O(1)-workspace variant temporarily changes input and restores only normal completion; use map version when temporary mutation is unsuitable.

## E — Complete Java

[ListCopies.java](../examples/ListCopies.java): MultiNode/flatten,RandomNode/copyWithMap/copyInterleaved. [ListCopyChecks.java](../tests/ListCopyChecks.java) compares flattened identities with an independent recursive DFS, checks forward/backward/child fields, validates clone disjointness/random edges, independent copies and exact original restoration. External random rejection is tested only for the validating map API.

## F — Normal and boundary dry runs

Flatten normal1→2 with child3 under1 gives1→3→2, previous linksnull,1,3, allchildnull. Tricky nested1→2→3,2.child7→8,8.child11→12,3.child9 gives1,2,7,8,11,12,3,9; null returnsnull and a deep child chain uses the iterative stack, not Java recursion.

Map normal equal-valued A/B from diagram produces distinct A'/B' with cross random links. Tricky a single A.random=A gives clone self-reference A'.random=A', never original A; external random rejects while original remains intact.

Interleave normal A→A'→B→B', assign A'.random=B',B'.random=A', then restore A→B and output A'→B'. Tricky nullheadnull; singleton self-random translates through A.next=A' before unweaving and restores A.next=null. Unsupported external random/next cycles are caller-domain violations for this variant, not promised validation.

## G — Approaches

Flatten recursively can be elegant but child-depth stack may overflow; an explicit stack stores continuations safely. Rebuilding only values loses original flatten identities/random topology. Map copy is simplest/read-only O(n) map; interleaving saves map workspace at the cost of temporary mutation and a stronger trusted domain. Output clone nodes are unavoidable O(n) retained memory in both.

## H — Complexity

Flatten O(n) time/O(n) worst pending stack, reused nodes/no new payload nodes. Map copy expected O(n) time/O(n) identity map plus O(n) output, under ordinary identity-hash behavior. Interleave O(n) time/O(1) auxiliary state excluding O(n) clones; three passes. Tests/diagnostic identity maps allocate additional oracle memory, not claimed as core workspace.

## I — Recognition

“Copy random pointer” means preserve edge identity through a mapping, not copy target values. “Flatten child-before-next” means DFS order and explicit continuations. Decide whether original may be temporarily mutated and whether shared/cyclic forward topology is allowed.

## J — Common mistakes

Do not use values as clone-map keys, retain original random targets, allocate clones only as random edges are visited without a complete mapping, overwrite next before saving it, forget clearing child/repairing previous, or promise O(1) total memory when n output nodes are created.

## K — Practice

[138. Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) (reported Medium), [430. Flatten a Multilevel Doubly Linked List](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/) (Medium). Official metadata/access unverified. Must Do both;40/45 minutes; Not Started. Standalone fields previous/value translate to conventional judge prev/val explicitly.

## L — Worked task

Local138 equal payload7 on two originals still needs two distinct clones. A map keyed only by7 would collapse nodes and corrupt next/random structure. The tests require no clone to be any original and all random targets to equal the appropriate clone identity. Local430 requires child-first output and child=null after flatten, not merely a set of sorted values.

## M — Exercises

1. Compare both clone algorithms against original index topology, including self/cross/null random edges and source restoration.
2. Generate unique acyclic multilevel hierarchies and compare flatten with recursive child-first identity order and backward traversal. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why identity mapping? Equal payloads are different graph vertices. Why interleave all clones first? Every valid random target then has an adjacent clone. Why push next before child? LIFO child-first order. Why not traverse previous for acyclicity? Valid doubly links inherently point backward.

## O — Revision and references

Specify topology/ownership and output identity guarantees. OpenJDK IdentityHashMap documents topology-preserving copy use, retrieved2026-12-09; [receipt](../../research/source-checks.json). Code/proofs original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [138. Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) | Medium | Hash Table, Linked List | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#138) | Not Started |
| [430. Flatten a Multilevel Doubly Linked List](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/) | Medium | Depth-First Search, Linked List, Doubly-Linked List | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#430) | Not Started |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Easy | Recursion, Linked List | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#21) | Not Started |

[Previous lesson](../04-rearrangements/README.md) · [Next lesson](../06-lru/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

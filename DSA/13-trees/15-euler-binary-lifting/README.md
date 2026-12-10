# Euler subtree intervals and binary lifting over a captured tree

## A — Purpose and contract

Assign DFS entry tin and half-open exit tout, incrementing the clock ONLY on entry. Every captured subtree occupies [tin,tout), so tout−tin is its size. This n-entry flattening differs from the 2n−1 full walk used for RMQ LCA. up[bit][id] stores the 2^bit ancestor; root is its own internal parent. Public kth returns empty if k exceeds actual depth.

## B — Invariant and correctness

DFS finishes a subtree before visiting the next sibling, so subtree entry times are contiguous. Enter assigns tin=timer++, schedules exit after children, and exit records the current timer without increment. Therefore u is ancestor-or-self of v iff tin[u]≤tin[v]<tout[u]. Doubling starts with up[0]=parent; up[b][v]=up[b−1][up[b−1][v]] combines two jumps of length2^(b−1). Applying set bits of k composes exactly k ancestor steps.

## C — Model

```text
sample values in DFS entry order: 1 2 4 5 3 6
tin:                             0 1 2 3 4 5
tout:                            6 4 3 4 6 6
subtree2 -> interval[1,4) -> nodes2,4,5
up[0](4)=2; up[1](4)=1; kth(4,2)=1
```

## D — Steps

Capture validated BFS IDs for array addressing. Allocate bitlength(n) table rows, copy parent IDs into row0, then fill each higher row by doubling. For timing, use explicit enter/exit frames, pushing exit/right/left. Each node enters once, so the final timer is n rather than2n. Ancestor checks use half-open containment. kth checks membership, nonnegative k and depth before applying binary jumps.

## E — Complete Java

[TreeIndex.java](../examples/TreeIndex.java): constructor,entry,exit,isAncestor,lift,kthAncestor. [TreeIndexChecks.java](../tests/TreeIndexChecks.java) independently enumerates descendants and walks parents for every small-tree query. A 20000-node chain checks root exit=20000. Compile with TreeTraversals/TreeMetrics on Java17 and run TreeIndexChecks.

## F — Normal and boundary dry runs

Normal Euler trace: enter1 at0,2 at1,4 at2; exit4 at3; enter5 at3; exit5/2 at4; enter3 at4,6 at5; exit6/3/1 at6. Subtree2 occupies[1,4): 4/5 are inside and3 is outside. Boundary singleton7 has tin0/tout1 and is its own ancestor. Null has no entries. A chain has nested intervals; BFS IDs need not equal DFS times.

Normal lifting from4 at depth2: k1 uses row0→2; k2 uses row1→1. Boundary k0 returns4, k3 or MAX returns empty before jumping, negative k rejects. Root k1 is empty despite internal root-to-root jumps. Repeated payloads do not change identity IDs.

## G — Approaches

Parent walking costs O(k) per kth query and supplies an independent oracle. Storing all ancestors costs quadratic space on a chain; doubling costs O(n log n). Euler intervals can feed range-sum structures for subtree values. RMQ LCA needs a different full Euler walk plus depth minimum queries; the n-entry list cannot be substituted without a new derivation.

## H — Complexity

Construction O(n log n) time/space; iterative timing O(n). Ancestor check O(1) after expected constant-time identity lookup, kth O(log n). The entry-only clock advances n times and stays within the int-indexed node count. Snapshot structure is fixed; the index alone implements neither subtree aggregates nor dynamic structural updates.

## I — Recognition

Subtree queries often become intervals after entry-order flattening. Repeated ancestor jumps suggest binary decomposition. Specify what “Euler tour” means and whether interval ends are inclusive before using formulas.

## J — Common mistakes

Do not mix inclusive exit formulas with half-open intervals, increment twice while claiming an n-step clock, assume BFS ID equals tin, confuse bit number with jump length, or return root for an overshooting public kth query. Mutable original child fields do not make this static index dynamic.

## K — Practice

Must Do original interval/ancestor tasks against enumeration. Recommended [1483.Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/), reported Hard,45minutes. Its parent-array general-tree contract needs its own adapter; current TreeIndex accepts binary nodes. Metadata/access unverified; Not Started.

## L — Worked task

Sample BFS IDs order nodes1/2/3/4/5/6, while DFS entries order1/2/4/5/3/6. A values array at tin positions makes subtree2 the range[1,4). Using BFS positions would incorrectly include3. This is the practical reason to distinguish storage IDs from traversal coordinates.

## M — Exercises

1. Reproduce every sample tin/tout and check subtree size by subtraction.
2. Build the jump table and compare k0/1/2/3/MAX with actual parent walking. [Answers](../RELATION_SOLUTIONS.md#5-euler-and-binary-lifting).

## N — Interview checks

Why no exit increment? Each entry already assigns one array slot; exit marks the first slot outside the subtree. Can an ancestor and last child share tout? Yes. Why root self-parent? It avoids undefined table entries; public depth checks preserve absence semantics.

## O — Revision and references

Pinned CP-Algorithms LCA/binary lifting was retrieved/read2026-12-09. Its classic two-event clock and this entry-only half-open clock use different conventions. Original proofs/tests validate the actual implementation. TreeIndexChecks passed771,293 focused assertions. [Receipts](../../research/source-checks.json).

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1483. Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node) | Hard | Bit Manipulation, Tree, Depth-First Search, Breadth-First Search, Design, Binary Search, Dynamic Programming, Binary Lifting | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#1483) | Not Started |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |

[Previous lesson](../14-ancestor-distance-index/README.md) · [Next lesson](../16-serialization-codec/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

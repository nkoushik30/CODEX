# Tree inversion and preorder flattening with original node identities

## A — Purpose and contract

invert swaps left/right at every node in place,returns the same root identity. flatten rewires original nodes into preorder right-only chain,sets every left=null and the last right=null. Null is accepted. Proper ownership is validated BEFORE editing;all nodes/payloads are reused unchanged. Operations require exclusive mutation access. An earlier TreeIndex remains a snapshot of its original topology.

## B — Invariant and correctness

Inversion processes each original node once;swapping its children reflects that local ordering,and applying the same operation to descendants mirrors the whole tree. Applying it twice restores every original ordered link. Flatten's pending stack contains original yet-unvisited subtrees in preorder. Push original right then left BEFORE editing the previous node;popnextis exactly the nextpreorderidentity. Connectprevious.right=next,clearprevious.left;atendclear both final links. Saving pending children before overwrites prevents losing subtrees.

## C — Model

```text
    1             invert:    1          flatten: 1 -> 2 -> 4 -> 5 -> 3 -> 6
   / \                     / \                  every left=null
  2   3                   3   2
 / \   \                 /   / 4   5   6               6   5   4
```

## D — Steps

Validate using TreeMetrics before editing. Invert pops a node, swaps its children and schedules present children. Flatten begins with root; pop a node, save its ORIGINAL right/left children on the stack, link the previous node to it, then advance previous. Clear both links on the final node. Validation rejects malformed ownership before any mutation; failure atomicity during later allocation/runtime interruptions is not separately guaranteed.

## E — Complete Java

[TreeRelations.java](../examples/TreeRelations.java):invert,flatten. [TreeRelationChecks.java](../tests/TreeRelationChecks.java) compares inversion with an independently generated mirrored serialization,then repeats inversion and checks original serialization. Flatten checks every resulting node against an independently collected preorder IDENTITY list and verifies leftnull/tailnull. Adapters[226](../leetcode-solutions/226/Solution.java),[114](../leetcode-solutions/114/Solution.java).

## F — Normal and boundary dry runs

Inversion normal: sample preorder1/2/4/5/3/6 becomes1/3/6/2/5/4. A second inversion restores the original order. Boundary singleton7 swaps null/null and keeps its identity; null returns null. A left chain1→2→3 becomes a right chain and then returns to its original links after another inversion.

Flatten normal: pop1 and save3then2; pop2 and save5then4, link1→2; pop4 links2→4; pop5 links4→5; pop3 saves6 and links5→3; pop6 links3→6, then clear its tail. Boundary root1(left2) ends as1.right=2 with both left links null and2.right=null. A singleton keeps its identity with null links. Equal values must not collapse distinct nodes. The iterative implementation handles a20000-node chain.

## G — Approaches

Recursive inversion is concise but linear-depth trees can exhaust JVM frames. Flatten can use recursive predecessor returns or an in-place predecessor rewiring strategy;their mutation/complexity proofs differ. This explicit preorder stack makes retained-subtree ownership visible. Allocating new nodes with the right values would not satisfy the declared original-identity transformation.

## H — Complexity

Both operations take O(n) time. The validated core uses O(n) total auxiliary memory because TreeMetrics retains ownership/summary maps; the mutation stack alone is O(h). Judge adapters omit validation under proper-tree preconditions and retain O(h) explicit stack space. Flatten allocates no replacement nodes or output list. Two successful inversions restore every original ordered link.

## I — Recognition

Use inversion for full recursive mirror transformations. Flatten is an ordered destructive representation change,not value sorting and not an arbitrary DFS list. Preserve original children before writing links,then reason about which references still own future work.

## J — Common mistakes

Do not overwrite node.right before saving its original subtree,clear only someleftlinks,allocate replacementnodes,leave a nonnull tail,or claimO(1)spacewhileusinga stack/maps. Do not assume an oldindexdynamicallytracksrewiring. Do not reuse recursion on an unbounded chain without a depth policy.

## K — Practice

Must Do[226.Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/)(reportedEasy,20minutes),[114.Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)(Medium,35minutes). Metadata/access unverified;Not Started.

## L — Worked task

For114, root1(left2,right3) must reuse identities[1,2,3]. Push3then2 before overwriting links. After popping2, the pending3 still preserves the original right subtree even when1.right is changed to2. The final chain1→2→3 has every left link null and3.right null.

## M — Exercises

1. Snapshotlinkidentities,inverttwiceandcompareexactoriginaltopology.
2. Flattenwithduplicatevaluesandchecktheentireidentitysequence,notjustvalues. [Answers](../RELATION_SOLUTIONS.md#3-transformations).

## N — Interview checks

Why push right before left? LIFO must process left first. Why clear the tail? A stale original edge must not survive the last rewrite. Is inversion merely reversing preorder output? No; it reflects every local child pair. Can the validated core claim O(h) total space? No, its ownership maps are linear.

## O — Revision and references

Original Java17 tests compare random-tree flattening identities, independent mirrored serialization, inversion involution and deep20000-node cases within111,507 combined checks. Shared identity/deque references are in the [receipts](../../research/source-checks.json). No online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [114. Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | Medium | Stack, Tree, Depth-First Search, Linked List, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#114) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |

[Previous lesson](../12-tree-relations/README.md) · [Next lesson](../14-ancestor-distance-index/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

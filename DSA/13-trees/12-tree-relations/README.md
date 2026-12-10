# Identity-independent structural equality, mirror symmetry and subtree matching

## A — Purpose and contract

identical compares ordered shape AND values;it does not require the same node identities. symmetric compares root's left/right subtrees as mirrors. containsSubtree asks whether some node roots a tree identical to the candidate;empty candidate is accepted for every proper root. Inputs are validated individually,allow repeated payloads,and are unchanged. A candidate may be an actual subtree reference inside root;that is valid.

## B — Invariant and correctness

Pair stack entries represent obligations to compare corresponding subtrees. Two nulls satisfy an obligation;exactly one null fails;different values fail. Ordinary equality schedules(left,left)/(right,right);mirror equality schedules(left,right)/(right,left). Conjunction over all obligations establishes shape/value equality by structural induction. Subtree matching tries this exact comparison at every root candidate;every possible occurrence has one such root,so scanning all nodes is complete.

## C — Model

```text
identical: (a.left,b.left), (a.right,b.right)
mirror:    (a.left,b.right),(a.right,b.left)
null/nonnull pair -> false even when every present value equals1
```

## D — Steps

Validate proper ownership and push the initial pair. Pop obligations, handle null/value cases, then push corresponding or reflected children. Symmetry accepts an empty root or compares its left/right trees with mirrored pairing. Subtree matching handles an empty candidate first, traverses every possible root, and requires a complete ordinary match. Equal root values alone do not establish a subtree.

## E — Complete Java

[TreeRelations.java](../examples/TreeRelations.java):compare,identical,symmetric,containsSubtree. [TreeRelationChecks.java](../tests/TreeRelationChecks.java) independently encodes shapes with explicit nulls for equality/mirror/subtree decisions on small trees. Adapters[100](../leetcode-solutions/100/Solution.java),[101](../leetcode-solutions/101/Solution.java),[572](../leetcode-solutions/572/Solution.java)trust their proper judge-tree domain.

## F — Normal and boundary dry runs

Equality normal: separately allocated trees2(left1,right3) compare2/2,1/1,3/3 and all corresponding null slots, returning true. Boundary trees1(left2) and1(right2) fail at(left2,null) even though both preorders are[1,2]. Two null roots compare equal; one null and one nonnull do not.

Symmetry normal: root1 has left2(left3) and right2(right3). Opposite outer child pairs3/3 match. Boundary: putting3 on the LEFT of both2nodes is not symmetric, because reflection compares the left3 with the other node's absent right child. Empty and singleton trees are symmetric.

Subtree normal: root1(left2,right3), candidate2leaf, succeeds at node2. Boundary candidate1leaf fails because root1 has extra descendants and the other roots have different values. An empty candidate is accepted; a nonempty candidate in an empty root is not.

## G — Approaches

Pair iteration avoids recursive call depth. Serialization with nullmarkers can reduce subtree search to token-sequence matching,provided values/tokens are unambiguous and linear search is actually implemented. Structural hashing needs collision verification or an exact canonical representation. This transparent candidate-by-candidate implementation is intentionally O(nm)worst-case,not an optimized hash claim.

## H — Complexity

Equality/mirrorO(n+m)including validation/O(n+m)workspace maps;comparison itself visits matched pairs until failure,with pending stackO(height)for proper trees. SubtreeO(nm+n+m)worst-case time,O(n+m)validation plus traversal/comparison stacks;m=0is handledimmediatelyaftervalidation. Same-valued large trees with late mismatches expose the quadratic behavior.

## I — Recognition

Separate node identity,root value and whole structural identity. “Same tree”requires ordered links;“symmetric”reflects links;“subtree”requires all descendants at the candidate root,not an arbitrary selected subgraph.

## J — Common mistakes

Do not compare preorder values without null markers,require pointer equality for separately allocated copies,ignore extra children,swap only values for mirror checks,or treat a matching root value as an entire subtree match. Repeated payloads are common adversarial cases.

## K — Practice

Must Do[100.Same Tree](https://leetcode.com/problems/same-tree/),[101.Symmetric Tree](https://leetcode.com/problems/symmetric-tree/),[572.Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree/),reportedEasy,20–35minutes. Metadata/access unverified;Not Started.

## L — Worked task

For572, root1(left2) does not contain a candidate1leaf: matching the value1 does not erase the root's child. Candidate2leaf does match. For100, root1(left2) and root1(right2) differ. For101, root1(left2,right2) is symmetric because the comparison intentionally reflects child positions.

## M — Exercises

1. Construct equal-preorder/different-shape trees and show the exact failing pair.
2. Contrast mirror/ordinary comparisons and explain nullcandidate semantics. [Answers](../RELATION_SOLUTIONS.md#2-relations).

## N — Interview checks

Can identical trees have different node identities? Yes. Does a matching subtree share nodes necessarily? No,it may be a structural copy. Why nullmarkers? Encode missing ordered children. Why O(nm)? Up to nroot candidates each may require comparing mcandidate nodes.

## O — Revision and references

Original pair engine,independent null-marked serialization oracle and111,507combined relation/path/transform checks executed on Java17. Shared container references:[receipts](../../research/source-checks.json). No copied problem statements or online acceptance claim.

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [572. Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree) | Easy | Tree, Depth-First Search, Binary Tree, String Matching, Hash Function | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#572) | Not Started |
| [101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#101) | Not Started |
| [100. Same Tree](https://leetcode.com/problems/same-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#100) | Not Started |

[Previous lesson](../11-tree-paths/README.md) · [Next lesson](../13-tree-transformations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

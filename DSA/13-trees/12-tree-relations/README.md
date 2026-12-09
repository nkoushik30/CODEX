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

Validate proper ownership;push initialPair. Repeatedly pop,handle null/value cases,then push the appropriate child obligations. Symmetric accepts nullroot or comparesitsleft/rightmirrored. Subtree handles nullcandidatefirst,then traverses every root node and invokes nonmirrored compare,stopping on a complete match. Never identify a candidate solely by equal root value.

## E — Complete Java

[TreeRelations.java](../examples/TreeRelations.java):compare,identical,symmetric,containsSubtree. [TreeRelationChecks.java](../tests/TreeRelationChecks.java) independently encodes shapes with explicit nulls for equality/mirror/subtree decisions on small trees. Adapters[100](../leetcode-solutions/100/Solution.java),[101](../leetcode-solutions/101/Solution.java),[572](../leetcode-solutions/572/Solution.java)trust their proper judge-tree domain.

## F — Normal and boundary dry runs

Equality normal separately allocated2(left1,right3)trees:compare2/2,1/1,null/nullpairs,3/3,nullpairs→true. Boundary1(left2)versus1(right2)fails at(left2,null)even though preorders[1,2]match. Null/nulltrue,null/nonemptyfalse.

Symmetry normalroot1,left2(left3),right2(right3):mirrorpairs2/2then3/3onouteredges→true. Boundaryput3underbothLEFTedges:mirrorleft3versusright-nullfails. Null and singleton symmetric.

Subtree normalroot1(left2,right3),candidate2leaf:root1failsvalue,root2matchesallnullchildren→true. Boundarycandidate1leafdoesnotmatchroot1's extra children;allotherrootsvaluediffer→false. Nullcandidatealways true,nonemptycandidatein nullrootfalse.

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

572root1(left2),candidate1leafreturnsfalse:matching1values do not erase the root's child. Candidate2leafreturnstrue.100root1(left2)versusroot1(right2)isfalse;101root1(left2,right2)is true because the comparison intentionally reflects.

## M — Exercises

1. Construct equal-preorder/different-shape trees and show the exact failing pair.
2. Contrast mirror/ordinary comparisons and explain nullcandidate semantics. [Answers](../RELATION_SOLUTIONS.md#2-relations).

## N — Interview checks

Can identical trees have different node identities? Yes. Does a matching subtree share nodes necessarily? No,it may be a structural copy. Why nullmarkers? Encode missing ordered children. Why O(nm)? Up to nroot candidates each may require comparing mcandidate nodes.

## O — Revision and references

Original pair engine,independent null-marked serialization oracle and111,507combined relation/path/transform checks executed on Java17. Shared container references:[receipts](../../research/source-checks.json). No copied problem statements or online acceptance claim.

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)

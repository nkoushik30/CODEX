# Tree DP states: weighted independent sets and minimum vertex cover

## A — Purpose and contract

independentSet chooses vertices with no adjacent pair, maximizing the sum of node int weights;the empty set is allowed,so all-negative trees return0. minimumVertexCover chooses the fewest vertices touching every parent-child edge;weights are ignored and an isolated root needs0. Both validate a proper binary tree,leave links unchanged and compute iteratively. These contracts differ from maximum NONEMPTY path sum.

## B — Invariant and correctness

Cutting a parent-child edge separates disjoint child subtrees. Condition on whether a node is chosen. Independent take=value+sum(child skip);independent skip=sum(max(child take,child skip)). Vertex-cover take=1+sum(min(child take,child skip));vertex-cover skip=sum(child take),because every incident child edge must be covered at its child when parent is absent. Children are independent once the parent state is fixed,so the recurrences combine optimal compatible subsolutions. Induction from leaves proves optimality.

## C — Model

```text
independent set: chosen parent forces every child skipped
vertex cover:   skipped parent forces every child chosen
states describe a subtree CONDITIONAL on its root's choice
```

The state meanings,not the code shape,determine which child states may be combined.

## D — Steps

Capture parent-before-child BFS IDs and child arrays after ownership validation. Process IDs in reverse order,which guarantees every child state exists before its parent. Initialize independent take=node.value/skip0,or cover take1/skip0;add the correct child contributions with checked arithmetic. Return max/min of root states,or0for null.

## E — Complete Java

[TreeDynamic.java](../examples/TreeDynamic.java):capture,independentSet,minimumVertexCover. [TreeDynamicChecks.java](../tests/TreeDynamicChecks.java) independently enumerates every vertex subset on small random trees,checks edge constraints and compares optimal weighted/cardinality objectives. Adapter[337](../leetcode-solutions/337/Solution.java) uses the weighted independent-set recurrence with checked int result.

## F — Normal and boundary dry runs

Independent normal sample:leaves4/5/6 have(take,skip)=(4,0),(5,0),(6,0). Node2=(2,9),node3=(3,6);root=(1+9+6,9+6)=(16,15),answer16withnodes1/4/5/6. Cover leaves=(1,0),node2=(1,2),node3=(1,1),root=(3,2),answer2choosing2/3.

Boundary singleton−5 independent states(−5,0)→0,while its maximum nonempty path would be−5. Singleton cover(1,0)→0because no edge exists. Two unit nodes give independent1andcover1. Empty tree gives0forboth. A20000-node unit chain yields10000for each objective without recursive frames.

## G — Approaches

Exhaustive subsets are O(2^n)and supply an independent small-instance oracle. Greedily taking the largest current value can block a better combination of grandchildren. Memoized recursive states use the same recurrence but need depth protection. Tree structure is essential:cycles create dependencies not captured by these two child states.

## H — Complexity

O(n)time/O(n)workspace for capture,validation and state arrays;output is scalar. Counts use checked ints,weighted sums checked longs. Reversing parent-before-child BFS order is a valid dependency order even though it is not the conventional recursive postorder list.

## I — Recognition

When a parent choice restricts each child independently,define chosen/skipped states and derive legal transitions. State what is optimized and whether the empty solution is allowed. A label like “tree DP” alone does not specify the recurrence.

## J — Common mistakes

Do not add a chosen child to a chosen independent parent,permit both endpoints skipped in vertex cover,confuse node weights with unit cover cost,or initialize negative-weight independent answers as forced nonempty. Do not apply the recurrence to a graph with shared children/cycles without new reasoning.

## K — Practice

Must Do[337.House Robber III](https://leetcode.com/problems/house-robber-iii/),reportedMedium,45minutes. Original minimum vertex-cover/subset-oracle tasks. Metadata/access unverified;Not Started.337's judge domain is a specialization of the core's signed-weight/empty-allowed contract.

## L — Worked task

337tree3withchildren2/3,left.right3,right.right1has optimum7(root3+grandchildren3+1),not the two children total5. The take/skip states preserve exactly the information needed to compare those choices;sorting values loses adjacency.

## M — Exercises

1. Derive every sample take/skip state for both objectives,then test all-negative/singleton cases.
2. Enumerate small subsets independently and verify edge constraints/objective values. [Answers](../CODEC_DP_SOLUTIONS.md#3-tree-dp).

## N — Interview checks

Why only two states? Parent compatibility depends only on whether the child root is chosen. Why reverse BFS works? Every edge points from an earlier parent ID to a later child ID. What changes on a cycle? Child problems are no longer disjoint independent subtrees.

## O — Revision and references

Expanded Java17 TreeDynamicChecks passed32,218assertions across exhaustive subsets,all-pairs reroot checks,general-tree validation and a20000-node chain. Original algorithms/proofs/tests;shared Java references:[receipts](../../research/source-checks.json). No online acceptance claim.

[Chapter](../README.md) · [Exercises](../CODEC_DP_EXERCISES.md) · [Separate answers](../CODEC_DP_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [337. House Robber III](https://leetcode.com/problems/house-robber-iii/) | Medium | Tree, Depth-First Search, Dynamic Programming, Binary Tree, Tree DP | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#337) | Not Started |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |

[Previous lesson](../17-traversal-reconstruction/README.md) · [Next lesson](../19-rerooting-distance-sums/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

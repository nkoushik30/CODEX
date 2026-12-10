# Bottom-up tree metrics: depths, balance, diameter and maximum path sum

## A — Purpose and contract

Analyze a finite proper binary tree with any int values. Node identity matters: cycles and children shared by different parents reject. Return node count, maximum/minimum root-to-leaf depth counted in NODES(null0,leaf1),height balance at every node,diameter in EDGES,and maximum sum of a NONEMPTY simple path as OptionalLong. Null has diameter0/balancedtrue/no path. Input links are unchanged. These conventions differ deliberately from edge-counted height in some terminology references.

## B — Invariant and correctness

A finishing frame is processed only after both child summaries exist. Each summary describes exactly its subtree; induction from null proves the following recurrences. Maximum depth=1+max(child heights). Minimum depth must choose a real child when the other is absent;only with two children may it use min. Balanced means both children balanced and their heights differ by at most1. Every longest path lies inside one child or crosses this node,so diameter=max(child diameters,leftHeight+rightHeight). A path crossing this node can take at most one descending arm from each child. Its best arm is value+max(0,leftArm,rightArm);its crossing candidate is value+max(0,leftArm)+max(0,rightArm). Taking the best of crossing/child bests considers every possible highest node of a path. Clamp arms,never the final best,to preserve all-negative cases.

## C — Model

```text
        1                  height3,minimum3
       / \                 left height2,right height2
      2   3                diameter=2+2=4 edges
     / \   \               best path5-2-1-3-6 sums17
    4   5   6

pending enter(node) -> enter children -> finish(node)
identity discovery set rejects a repeated node,not repeated values
```

## D — Steps

Push an enter frame for root. Enter marks its node discovered,then pushes finish,right-enter,left-enter. Finish reads child summaries or the null identity summary and computes all fields once. IdentityHashMap prevents distinct equal-valued nodes from colliding. Counts/heights/diameter and long sums use checked arithmetic. The method stores its own maps and never writes a child pointer. Return OptionalLong.empty only for an empty tree.

## E — Complete Java

[TreeMetrics.java](../examples/TreeMetrics.java),using the canonical Node from[TreeTraversals.java](../examples/TreeTraversals.java). Compile from repository root:

```sh
mkdir -p /tmp/dsa-tree-metrics
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-tree-metrics DSA/13-trees/examples/TreeTraversals.java DSA/13-trees/examples/TreeMetrics.java DSA/13-trees/tests/TreeMetricChecks.java
java -cp /tmp/dsa-tree-metrics TreeMetricChecks
java -cp /tmp/dsa-tree-metrics TreeMetrics
```

## F — Normal and boundary dry runs

Normal sample:leaves4/5/6have(height1,min1,diameter0,arm=value,best=value). Node2has(height2,min2,diameter2,arm7,best11);node3has(height2,min2,diameter1,arm9,best9). Root gives count6,maxDepth3,minDepth3,balancedtrue,diameter4,arm10,best17. This traces both depths,balance,diameter and path sum to their actual returned values.

Depth boundary chain−3→left−5:leaf−5hasheight/min1;rootheight/min2. Missing right does NOT give minimum1:the root is not a leaf. Both nodes balanced,diameter1;negative child arm is dropped,so best−3,not0. Singleton−7hasdepths1/1,balance true,diameter0,best−7. Null depths0/0,balancedtrue,diameter0,no maximum path.

Balance boundary chain1→2→3:leafheight1;node2height2/balancedtrue;rootheight3with child heights2/0is unbalanced. Diameter2and maximum path6. All-negative−3/−5still has diameter1while its best sum is−3:the optimal length and optimal weighted path need not coincide. ThreeMAX-valued nodes have best6442450941,requiring long.

## G — Approaches

Repeatedly computing heights for each balance/diameter query can be quadratic on a chain. Recursive postorder shares these recurrences with O(h)call frames but may fail at deep JVM recursion. This iterative method validates proper ownership and retains per-node summaries with O(n)memory;it intentionally does not claim O(h)space. An explicit return-stack-only implementation can reduce summary retention when validation is unnecessary. All-pairs path enumeration is slower but an independent small-tree oracle.

## H — Complexity

O(n)time and O(n)auxiliary space including discovery/summary maps and pending frames. Each node is entered/finished once,each child edge examined a constant number of times. The output record is O(1). Identity-map operations have expected constant cost under the Java map implementation. Arithmetic is checked fixed-width int/long;unrepresentable intermediates reject. Input is unchanged even when validation rejects because no input links are edited.

## I — Recognition

Questions whose answer combines child results suggest postorder summaries. First decide whether a returned quantity describes one descending arm or an arbitrary whole-subtree solution. A parent can extend one arm;it cannot attach both child branches and still offer that as a single arm to its parent. Distinguish node depth,edge diameter and weighted path score before coding.

## J — Common mistakes

Do not use min(0,nonemptyChildDepth)for one-child minimum depth;check leaf/absent-child cases. Do not test balance only at root. Do not add1to an edge diameter crossing when child heights already count nodes. Do not clamp an all-negative best to0. Do not pass a two-arm path upward as if it were a single chain. Do not identify nodes by payload or promise O(h)space while retaining maps for every node.

## K — Practice

Must Do104.Maximum Depth,111.Minimum Depth,110.Balanced Binary Tree,543.Diameter of Binary Tree(reported Easy);124.Binary Tree Maximum Path Sum(reported Hard). Canonical URLs:[104](https://leetcode.com/problems/maximum-depth-of-binary-tree/),[111](https://leetcode.com/problems/minimum-depth-of-binary-tree/),[110](https://leetcode.com/problems/balanced-binary-tree/),[543](https://leetcode.com/problems/diameter-of-binary-tree/),[124](https://leetcode.com/problems/binary-tree-maximum-path-sum/). Metadata/access remain unverified;Not Started. Estimate20–45minutes each and revisit the negative/one-child cases before comparing answers.

## L — Worked task

For124-style tree−10withleft9andright20(children15,7),arms9/15/7lead to node20arm35,best42. Root arm25,crossing34,so whole best remains42from15→20→7. The globally best path need not include root. For543,the same tree's longest edge path9→−10→20→15(or7)has3edges. These answers optimize different quantities;both follow from the same bottom-up dependency order.

## M — Exercises

1. Derive every summary for the normal sample,all-negative chain,and−10/9/20/15/7 tree;state both depth conventions.
2. Implement a small-tree independent all-pairs path oracle and BFS leaf-depth oracle. Reject cycles/shared children and test a deep chain without recursive oracle calls. [Separate answers](../METRIC_SOLUTIONS.md).

## N — Interview checks

Why minimum depth special-cases a missing child? A root-to-leaf path must reach an actual leaf. Why balance includes child flags? A shallow root height difference can hide a deeper imbalance. Why two arms only in the complete path candidate? A simple path cannot branch when extended upward. Why OptionalLong? Empty input has no nonempty path and every long value must remain distinguishable from absence.

## O — Revision and references

Reconstruct the five recurrences and prove each by partitioning cases. [TreeMetricChecks.java](../tests/TreeMetricChecks.java) passed18,016checks:random trees compare graph all-pairs paths/diameters and BFS depth layers,independent recursive small-tree balance,extreme values,ownership rejection and an iterative20000-node all-negative chain. Existing postorder dependency lessons and pinned Java IdentityHashMap/ArrayDeque references are in[receipts](../../research/source-checks.json). Recurrences/code/oracles are original;no online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../METRIC_EXERCISES.md) · [Answers](../METRIC_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |
| [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | Tree, Depth-First Search, Dynamic Programming, Binary Tree, Tree DP | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#124) | Not Started |
| [543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree, Tree DP | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#543) | Not Started |
| [111. Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#111) | Not Started |

[Previous lesson](../06-level-order-traversal/README.md) · [Next lesson](../08-morris-traversal/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# AVL balance, rotations, deletion repair and cached order statistics

## A — Purpose and contract

BalancedSets.Avl is a unique-int ordered set with private nodes. add/remove report whether membership changed;contains,size,rank,select and immutable keys expose ordered content. rank counts keys strictly smaller;select uses0-based rank,negative rejects and out-of-range returns empty. Each node caches node-counted height and subtree size. Private identity is not an API guarantee:unlike the basic transplant core,AVL deletion may copy a successor key internally.

## B — Invariant and correctness

BST ordering,correct caches and |height(left)−height(right)|≤1hold at every node. Right rotation replaces y with its left child x,reattaching x.right between them;all key intervals remain ordered. Update y before x because x's summary depends on y. A heavy side whose child leans oppositely needs a child rotation then parent rotation. After deletion,repair every ancestor because height can continue falling. Subtree sizes follow the same dependency order and make rank/select correct.

## C — Model

```text
right rotation:     y          x
                  / \        /                  x   C  ->  A   y
                / \            /                A   B          B   C
ordering: A < x < B < y < C is unchanged
```

Null height0,leaf1;node height1+max(children),size1+leftSize+rightSize.

## D — Steps

Insert/delete recursively follow strict BST comparisons. On return,fix caches and inspect leftHeight−rightHeight. Difference>1uses right rotation,preceded by left rotation of the left child only when its right side is taller. Mirror for difference<−1. A heavy child with equal subtree heights during deletion uses a SINGLE rotation. Search/size do not rebalance. rank skips a root and its left subtree when key>root;select compares the requested rank with cached left size.

## E — Complete Java

[BalancedSets.java](../examples/BalancedSets.java):Avl,fix,left,right,rank,select. [BalancedSetChecks.java](../tests/BalancedSetChecks.java) compares TreeSet operations,checks all four rotation patterns,caches/order/balance and20000sorted insertions/deletions. Diagnostics valid/keys traverse the tree;rootKey/height expose cached shape observations without mutable links.

## F — Normal and boundary dry runs

Normal LR insertion30,10,20:first root30height1,then30height2. Inserting20makes30left-heavy with10right-heavy;rotate10left,then30right. Root20,left10,right30,height2,size3. Single-rotation case30,20,10also endsroot20,height2. Mirror sequences10,20,30and10,30,20are tested and end at20.

Deletion boundary tree2(left1,right4(children3,5)):remove1leaves root2right-heavy,child4has equal heights;single left rotation gives root4,left2(right3),right5. Choosing a double rotation on a zero child balance is unnecessary. Empty remove is false,duplicate insert false;singleton insert/delete returns to size0/height0. MIN/MAX remain ordinary keys. select0/2on10/20/30gives10/30;select3empty,negative rejects.

## G — Approaches

Unbalanced BST can reach heightn. AVL's minimum node count for heighth obeysN(h)=1+N(h−1)+N(h−2),so height is O(log n). Red-black trees use weaker color constraints and a different repair policy;treaps use randomized priorities. Rotations are local ordering-preserving primitives,not sufficient alone without an invariant deciding when to apply them.

## H — Complexity

add/remove/contains/rank/select O(log n)worst-case;size/height/rootKey O(1). Recursive update frames O(log n);persistent storageO(n). keys/valid O(n)time with output/audit workspace separate from update bounds. Cached size fixes take constant time per rotated node;rank/select are logarithmic,unlike the basic inorder-consuming kth implementation.

## I — Recognition

Use strict height balance for predictable ordered operations and augmented order statistics. State which caches rotate with the structure. A balanced shape built once and a self-balancing update policy are different guarantees.

## J — Common mistakes

Do not update the new root cache before its demoted child,forget size during rotations,repair only the first deletion imbalance,use a double rotation for every heavy child,or expose private node identities as stable values. Ignore duplicate insertions without growing cached sizes.

## K — Practice

Original Must Do:four rotation sequences,delete-to-empty,TreeSet/rank/select differential testing and monotone insertion. Recommended[1382.Balance a BST](https://leetcode.com/problems/balance-a-binary-search-tree/)is static rebuilding,a different contract from ongoing AVL updates. Metadata/access unverified;Not Started.

## L — Worked task

Dynamic ordered keys10/20/30have rank25=2andselect1=20. Rotating the root does not alter those answers because inorder order is preserved and caches are repaired. The LR trace's observed roots30/30/20andheights1/2/2match the executable main.

## M — Exercises

1. Draw LL/RR/LR/RL edits and update every height/size bottom-up.
2. Trace the zero-child-balance deletion case and compare random rank/select with sorted model lists. [Answers](../SOLUTIONS.md#4-avl-and-rotations).

## N — Interview checks

Why logarithmic height? Minimum-node recurrence grows like Fibonacci. Why deletion repairs upward? Removing a node can reduce subtree height repeatedly. Why size survives rotation only after repair? Its child membership changed even though total keys did not.

## O — Revision and references

Actual Java17 balanced suite passed217,032checks covering AVL and treaps. Original invariants/code/tests;shared ordered-tree references:[receipts](../../research/source-checks.json). Initial helper-name qualification compile issue was corrected before the successful execution.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#98) | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#230) | Not Started |

[Previous lesson](../03-recovery-balanced-build/README.md) · [Next lesson](../05-red-black/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# Left-leaning red-black sets: colors, black height and top-down deletion

## A — Purpose and contract

RedBlackSet provides the same unique-int OrderedSet interface with private nodes/colors and cached sizes. Root is black;null links are treated black. The chosen LEFT-LEANING variant forbids red right links and consecutive red links,with equal black counts on every descendant path. This is a particular red-black representation;OpenJDK TreeMap uses its own implementation and is not claimed to run this exact repair code.

## B — Invariant and correctness

A red link joins keys inside a conceptual multi-key node;black links separate conceptual levels. Equal black height plus no consecutive reds bounds actual height by twice black height,hence O(log n). Rotations preserve BST ordering while transferring the old root color to the promoted node and marking the demoted link red. Color flips split/merge temporary conceptual nodes without changing key order. Size caches are recomputed after structural edits. The final public root is black.

## C — Model

```text
insert1,2,3 ->        2 black
                   /                       1 black   3 black
remove1 ->           3 black
                    /
                  2 red
```

Both final trees have equal black height through every null endpoint.

## D — Steps

Insert a red leaf;repair a lone red right link with left rotation,two red left links with right rotation,and two red children with a color flip. For deletion,precheck membership,temporarily redden an all-black-child root if needed,and move red capacity toward the child BEFORE descending into a black2-node. moveRedLeft/moveRedRight flip and conditionally rotate using sibling red grandchildren. Replace an internal target with its successor and delete that minimum. Balance on return and blacken the final root.

## E — Complete Java

[RedBlackSet.java](../examples/RedBlackSet.java) implements insertion,deletion,move-red repairs,rank/select and a validator for ordering,leaning,red adjacency,black height and sizes. [RedBlackChecks.java](../tests/RedBlackChecks.java) compares TreeSet,enumerates every insertion permutation through7with three deletion orders,and tests20000monotone updates. It depends only on BalancedSets.OrderedSet for the public interface.

## F — Normal and boundary dry runs

Normal insert1→root1black. Insert2creates red right child,rotateleft→root2black,left1red. Insert3creates temporary two red children;flip then blacken root→2black with1/3black. Observed roots1,2,2match the main. Rank2=1andselect1=2.

Delete1fromthatthree-keytree:prepare red root,move-red-left flips colors,remove leaf1,then repair a red right link by rotating left. Finalroot3black,left2red,keys[2,3]. Boundary removing the remaining2/3eventually givesnullblackroot,size0. Missing removal returnsfalsebefore color edits;duplicate insertion does not grow size. MIN/MAX pass ordering checks without sentinel collisions.

## G — Approaches

AVL enforces tighter height differences;red-black uses black-height constraints with at most twice as many actual edges per black level. Ordinary red-black implementations may allow right red links and use parent pointers;their case logic differs. The left-leaning variant here uses recursive top-down preparation and bottom-up normalization. A library TreeSet is preferable to a teaching implementation in ordinary applications.

## H — Complexity

Membership/update/rank/select O(log n)worst-case;size/rootKeyO(1). Recursive update depthO(log n),storageO(n). height,keys andvalid are O(n)diagnostics,not constant-time operations. Each local rotation/flip/cache repair is O(1). Deletion's preliminary contains adds another logarithmic walk without changing the asymptotic bound.

## I — Recognition

Color constraints encode a balanced multiway structure using binary links. Correctness needs both BST order and equal black height;sorted output alone cannot detect a color imbalance. Define the exact red-black variant before comparing case rules.

## J — Common mistakes

Do not copy generic red-black cases into an LLRB implementation without translating invariants,forget root blackening,flip colors outside helper preconditions,descend into a deficient black2-node without preparation,or forget cached sizes. A red right link can violate this variant even when ordinary red-black properties otherwise hold.

## K — Practice

Original Must Do:insert1/2/3,delete1anddelete-to-empty,then exhaust small permutations and validate black heights after each operation. Ordered-map applications follow in the final lesson. Java TreeMap/TreeSet are library practice,not LeetCode acceptance claims. Learner status Not Started.

## L — Worked task

A sorted inorder list[2,3]does not prove balance. The actual post-delete colors3black/2red give black-height1along both left and right null paths under this validator's convention. A red-red chain or black-height mismatch would fail even with the same sorted keys.

## M — Exercises

1. Trace rotations/flips/root colors for the normal insertion/deletion examples.
2. Write an independent structural audit and compare every small permutation/deletion order with TreeSet. [Answers](../SOLUTIONS.md#5-red-black).

## N — Interview checks

Why temporary root red? Top-down deletion can then redistribute red capacity without losing a black level. Why precheck membership? It keeps absent deletion from entering cases requiring a real target. Why validate sizes separately? Colors alone do not guarantee order statistics.

## O — Revision and references

Actual Java17 RedBlackChecks passed747,532assertions. Pinned OpenJDK TreeMap source/docs were previously retrieved/read;[receipts](../../research/source-checks.json). The LLRB implementation,proofs and tests here are original;it is not presented as copied TreeMap internals.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#98) | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#230) | Not Started |

[Previous lesson](../04-avl-rotations/README.md) · [Next lesson](../06-multiway-btrees/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

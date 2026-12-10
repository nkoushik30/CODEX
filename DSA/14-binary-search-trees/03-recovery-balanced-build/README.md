# Recovering two swapped BST keys and building a balanced tree from sorted input

## A — Purpose and contract

recoverSwapped accepts a proper binary shape whose strict inorder ordering is either valid or repairable by exchanging two keys. Valid returns false;successful repair true;unrepairable input rolls back the attempted swap and rejects. Nodes/links remain the same. fromSorted accepts a strictly increasing int[]and returns freshly allocated height-balanced nodes without changing the array. Empty builds null. This builder is static construction,not a self-balancing update structure.

## B — Invariant and correctness

A strictly increasing inorder sequence with two exchanged positions has one inversion if adjacent,otherwise two boundary inversions. First erroneous predecessor is the first swapped node;the current node at the last inversion is the second. Swapping them restores order under the promised domain. The implementation validates afterward and reverses its own swap on failure,so arbitrary malformed orderings are not silently accepted. Balanced construction chooses the middle key,recursively builds disjoint lower/upper ranges,and satisfies strict ordering plus child-size difference≤1by induction.

## C — Model

```text
adjacent swap:  [1,3,2,4] -> first3,second2 -> [1,2,3,4]
separated swap: [4,2,3,1] -> first4,last bad current1 -> [1,2,3,4]
sorted range[0,n): choose mid,build[0,mid),build[mid+1,n)
```

## D — Steps

Validate shape ownership,perform iterative inorder tracking previous/first/second,swap only the two detected keys,then run strict validation. If validation fails,restore the original pair and throw. Builder first validates the entire sorted array;for a half-open range,emptyreturnsnull,otherwise allocate its middle and recurse on two smaller ranges. Unlike arbitrary-tree recursion,this range-halving depth is logarithmic.

## E — Complete Java

[BstAlgorithms.java](../examples/BstAlgorithms.java):recoverSwapped,fromSorted,balanced. [BstChecks.java](../tests/BstChecks.java) exchanges random node pairs in sizes0..100,checks unchanged ordering after failure,and exercises duplicates/invalid sorted arrays. Adapters[99](../leetcode-solutions/99/Solution.java),[108](../leetcode-solutions/108/Solution.java).

## F — Normal and boundary dry runs

Recovery normal inorder[4,2,3,1]:4>2recordsfirst4/second2;3>1updatessecond1;swap4/1restores[1,2,3,4]. Adjacent boundary[1,3,2,4]hasoneinversion3>2andrepairswiththatswap. Alreadyvalidreturnsfalsewithoutchanges. Unrepairable[2,1,4,3]failsafterthecandidate swap,rollsbackandthrows;duplicate[1,1]also rejects without changing keys.

Build normal[1,2,3,4,5,6,7]chooses4,left2with1/3,right6with5/7,height3. Boundary[MIN,MAX]choosesMAXwithleftMIN,height2;singleton7isoneleaf;emptyisnull. Reversed/duplicate input rejects before a tree is returned. Later sorted insertions into this ordinary BST can still unbalance it.

## G — Approaches

Sorting all inorder values then assigning back repairs arbitrary key permutations but costs O(n log n)and changes the problem contract. Detecting two swapped positions uses O(n)time. Building by repeated sorted insertion degenerates to a chain and O(n²)work;middle-range construction is O(n). It does not supply AVL/red-black maintenance for future updates.

## H — Complexity

Recovery O(n)time/O(n)total workspace because shape/strict validation retains identity maps,with O(h)inorder stack. It does not allocate replacement tree nodes. Balanced build O(n)time/O(log n)call frames plus O(n)output;range-halving bounds depth regardless of input length. Invalid sortedness checking costs O(n).

## I — Recognition

Separate repairing values on a fixed shape from rebuilding shape. The two-swapped-key promise yields inversion detection;arbitrary corruption needs another algorithm. Static sorted construction gives a balanced starting state,not a lifelong update guarantee.

## J — Common mistakes

Do not swap the first two inversion CURRENT nodes,forget the second separated inversion,modify links during key recovery,return a partially repaired invalid tree,accept duplicate sorted keys,or claim arbitrary insertion preserves initial balance. Widen validation bounds for int extremes.

## K — Practice

Must Do[99.Recover BST](https://leetcode.com/problems/recover-binary-search-tree/)(reportedMedium,45minutes),[108.Sorted Array to BST](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)(Easy,25minutes). Metadata/access unverified;Not Started.

## L — Worked task

99tree root2,left3,right1hasinorder[3,2,1]. First inversion3>2setsfirst3;second2>1setssecond1;exchange those leaf values and preserve all original child identities.108[1,2,3]returnsroot2,left1,right3;the shape is balanced by construction.

## M — Exercises

1. Trace adjacent/separated swaps and an unrepairable ordering,checking rollback.
2. Build odd/even/empty sorted arrays and prove range sizes/order/height. [Answers](../SOLUTIONS.md#3-recovery-and-construction).

## N — Interview checks

Why validate after swapping? It enforces the domain when callers supply more than two errors. Why rollback? Rejection should preserve the original key state. Why safe recursive construction? Each range halves,unlike a linear-height pointer chain. Can recovery rebalance? No,links stay fixed.

## O — Revision and references

Original random-swap/rollback/extreme tests execute on genuine Java17;[BstChecks](../tests/BstChecks.java). Shared references:[receipts](../../research/source-checks.json). Implementations/proofs are original,no online acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [108. Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) | Easy | Tree, Binary Search Tree, Array, Divide and Conquer, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#108) | Not Started |
| [99. Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#99) | Not Started |
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |

[Previous lesson](../02-order-queries/README.md) · [Next lesson](../04-avl-rotations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

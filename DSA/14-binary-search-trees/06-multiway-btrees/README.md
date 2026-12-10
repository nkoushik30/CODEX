# B-trees and B+ trees: occupancy, splits, deletion repair and leaf ranges

## A — Purpose and contract

BTreeSet and BPlusSet are in-memory unique-int sets with minimum degree t from2..64. B-tree nodes hold up to2t−1actual keys and2tchildren;nonroot nodes hold at leastt−1keys. B+ actual data lives ONLY in linked leaves,witht−1..2t−1leafkeys;nonroot internal nodes havet..2tchildren and separators equal the minimum of each RIGHT child. Root occupancy is exempt and collapses when needed. No disk IO or durability is implemented.

## B — Invariant and correctness

Sorted keys partition disjoint child ranges. Uniform leaf depth and minimum occupancy give logarithmic height in base t. B-tree splits promote a median actual key and partition the remaining keys/children. Its deletion borrows a separator through a sibling or merges child+separator+sibling before descending. B+ splits retain all data in leaves and COPY right minima into separator levels. After borrow/merge,refresh separators/cached minima. Linked leaves must follow exactly the DFS leaf order. These invariants jointly prove search routing and ordered range scans.

## C — Model

```text
B-tree t2,keys1..8: root[2,4,6],leaves[1]|[3]|[5]|[7,8]
B+ t2,keys1..8:    root[3,5,7],leaves[1,2]->[3,4]->[5,6]->[7,8]
```

B-tree root keys are data;B+ root keys are routing copies. Counting all B+ separators as records would overcount size.

## D — Steps

B-tree insertion splits a full root/child BEFORE descent;insert into a nonfull leaf. Delete a leaf key directly;for an internal key,use a sufficiently large predecessor/successor child,otherwise merge. Before descending into a minimum child,borrow from a larger sibling or merge;shrink an empty root.

B+ insertion descends by upper-bound separators,adds to a leaf and splits overflow2tkeys into t/t. Internal overflow2t+1children splits into t/t+1. Leaf deletion may underflow;borrow a sibling key/child or merge siblings,repair leaf links,refresh ancestors and collapse a one-child root. Cached minima keep refresh O(t),not an extra subtree search per separator.

## E — Complete Java

[BTreeSet.java](../examples/BTreeSet.java),[BPlusSet.java](../examples/BPlusSet.java),[BTreeChecks.java](../tests/BTreeChecks.java),[BPlusChecks.java](../tests/BPlusChecks.java). Validators check key ranges,occupancy,uniform depth,size and B+ separator/minimum/leaf links. levels()is a read-only teaching snapshot. Tests compare degrees2/3/4/8/64with TreeSet and range subsets.

## F — Normal and boundary dry runs

B-tree normal t2insert1..8produceslevels[[[2,4,6]],[[1],[3],[5],[7,8]]]. Delete1merges the minimum left child through separator2,then removes1;delete4uses predecessor3;delete8removes from its leaf. Finallevels[[[3,6]],[[2],[5],[7]]],keys[2,3,5,6,7]. Boundary inserting1intoemptycreatesoneleaf;firstsplit at inserting4promotes2fromfull[1,2,3],then inserts4right. Repeated deletion collapses roots and eventually height0. Duplicate/missing updates returnfalse.

B+ normal t2insert1..8producesroot[3,5,7],leaves[1,2]/[3,4]/[5,6]/[7,8]. Inclusive range3..6returns[3,4,5,6]by one descent then leaf links. Delete1/4/8producesroot[3,5,7],leaves[2]/[3]/[5,6]/[7],the observed main output. Boundary deleting the first key of a right leaf updates its copied minimum;deleting its last key requires borrow/merge and leaf-link repair. Empty/reversed ranges return[]. Singleton deletion returnsnullroot/height0;extreme int keys work without±1arithmetic.

## G — Approaches

Binary balancing uses many small nodes;multiway trees reduce height and can group keys into conceptual pages. B-tree point queries may stop at internal data;B+ point queries always reach a leaf,while linked leaves simplify ranges. Actual storage engines add page layouts,concurrency,logging and recovery beyond these in-memory algorithms. A sorted array is a simpler immutable baseline but shifts on updates.

## H — Complexity

HeightO(log_t n). B-tree linear node search and key/child shifts yieldO(t log_t n)CPUupdate/search bounds. B+ uses binary separator search,withO(t)split/refresh/borrow work per level;updatesO(t log_t n),lookupsO(log t*log_t n). B+ rangeO(log t*log_t n+t+k)CPUfor kresults. Storage/validation/snapshotsO(n). Conceptual page-count analyses are educational comparisons,not measured disk IO. t is bounded by the teaching API.

## I — Recognition

Large fanout and ordered range access motivate multiway trees. Distinguish data movement from separator copying. State minimum degree versus maximum order explicitly because textbooks use different parameter conventions.

## J — Common mistakes

Do not promote-and-remove B+ leaf data as if it were B-tree data,leave stale right-minimum separators,borrow without moving the corresponding child pointer,forget root collapse or next-leaf repair,count separators as records,or infer disk persistence from an in-memory class. Numeric key comparisons must include MIN/MAX safely.

## K — Practice

Original Must Do:reproduce both normal levels,force left/right borrow and merge,delete roots repeatedly,scan ranges across leaf boundaries and compare with TreeSet. Database-index discussion is conceptual;no external service work or LeetCode submission is claimed. Learner status Not Started.

## L — Worked task

The same keys1..8give different root separators[2,4,6]versus[3,5,7]. In B+,key3still exists in the second leaf and at root as a routing copy;its unique-data size remains8. Range3..6walks contiguous leaf records and never emits the root separator copies separately.

## M — Exercises

1. Track occupancy/parent separators/children for the paired insertion/deletion examples.
2. Validate every leaf link and compare random ranges with model subsets,including root shrink and integer extremes. [Answers](../SOLUTIONS.md#6-b-trees-and-b-plus-trees).

## N — Interview checks

Why all leaves same depth? Splits add siblings at the same level,and only a root split adds a level. Why top-down B-tree deletion repair? It avoids descending into a child that cannot lose another key. Why B+ cached minima? Ancestor refresh stays local. Why linked leaves? Efficient ordered continuation after one search.

## O — Revision and references

Actual Java17 BTreeChecks311,219andBPlusChecks361,223assertions passed;read-only levels were then executed for exact trace matching. Implementations/proofs/TreeSet oracles are original. Shared Java array/list references:[receipts](../../research/source-checks.json);no external storage-engine behavior is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#98) | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#230) | Not Started |

[Previous lesson](../05-red-black/README.md) · [Next lesson](../07-treaps/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

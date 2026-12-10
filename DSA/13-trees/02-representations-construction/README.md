# Binary representations and recursive/iterative construction from positional slots

## A — Purpose and contract

Input Integer[]uses HEAP POSITIONS:root0,left2i+1,right2i+2;null denotes a missing node. This differs from compressed level-order token streams where only existing parents consume child tokens. Every occupied nonroot slot must have an occupied parent;otherwise reject as an orphan. Empty/all-null arrays represent null. Payloads may repeat or use any int. Return freshly allocated canonical TreeTraversals.Node objects without modifying input.

## B — Invariant and correctness

Validation ensures every occupied position's ancestor chain exists. Recursive build(i)returns precisely the occupied subtree below positional indexi;null/out-of-range returnsnull,otherwise create valueiand recursively attach its two slot subtrees. Children have larger indices,and descent exits the finite array,so termination follows. Iterative construction processes increasing indices;each occupied node's parent was already built because(i−1)/2<i. Attaching by odd/even index assigns the unique correct ordered slot. Both build exactly one fresh node per occupied slot and preserve the positional tree.

## C — Model

```text
slot:    0  1  2  3  4   5    6
value:   1  2  3  4  5  null  6
parent:  -  0  0  1  1   2    2
side:    -  L  R  L  R   L    R
```

An object-node representation stores only existing nodes/links. A complete positional array is compact;encoding a depthhchain can require indices exponential in h. An adjacency list needs ordered-child information if left/right must remain distinguishable. Parent arrays identify ancestry but require separate child enumeration/indexing.

## D — Steps

First scan nonroot occupied slots and reject if their immediate parent slot is null. Recursive method starts at long index0and uses long2i+1/2i+2so index arithmetic cannot wrap int before range checks;only valid indices are cast. Iterative method allocates an auxiliary node-reference array,creates occupied slots in order,and attaches to the already-created parent. Return node0or null. Neither method treats a null as an omitted token that shifts later indices.

## E — Complete Java

[TreeStructures.java](../examples/TreeStructures.java):fromSlotsRecursive,fromSlotsIterative,validation and build. Dependencies include[TreeTraversals](../examples/TreeTraversals.java)/[TreeMetrics](../examples/TreeMetrics.java)for this source's other methods.

```sh
mkdir -p /tmp/dsa-tree-structures
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-tree-structures DSA/13-trees/examples/TreeTraversals.java DSA/13-trees/examples/TreeMetrics.java DSA/13-trees/examples/TreeStructures.java DSA/13-trees/tests/TreeStructureChecks.java
java -cp /tmp/dsa-tree-structures TreeStructureChecks
java -cp /tmp/dsa-tree-structures TreeStructures
```

## F — Normal and boundary dry runs

Normal slots[1,2,3,4,5,null,6]:recursivebuild0creates1;build1creates2with4/5;build2creates3withnull/6;preorder[1,2,4,5,3,6]. Iterative0createsroot;1/2attachleft/rightof0;3/4attachto1;5skips;6attachrightof2. Both return the same shape/values with separate node identities.

Boundary[1,null,2]:recursiveleftbuild1returnsnull;rightbuild2creates2,out-of-rangechildrenreturnnull. Iterative skips1and attaches2asrightof0. Preorder[1,2],inorder[1,2];left-child representation[1,2,null]has same preorderbut inorder[2,1],showing why value sequences alone do not encode shape. Empty input returnsnullwithout indexing0. [null,1]and[1,null,2,3]reject validation because1/3have absent parents;no partial tree is returned.

## G — Approaches

Recursive construction mirrors subtree grammar. Iterative positional construction exploits parent-before-child order and uses an auxiliary array. A compressed BFS codec instead queues only present parents and consumes tokens in pairs;it needs a different parser/validation contract and appears in the later serialization lesson. Reconstruction from preorder/inorder requires value uniqueness or another disambiguation policy;it is not this direct positional operation.

## H — Complexity

Let m=inputslotcount,n=occupiedcount. Both validate O(m). Recursive build visits occupied nodes and their two boundary/null calls,O(n)aftervalidation,usesO(h)frames andO(n)output. Positional-array depth h≤O(log(m+1));it is not an arbitrary deep sparse pointer-tree recursion. Iterative methodO(m)time/O(m)auxiliary references plusO(n)output. A long sparse array may spend much more thanO(n)work on null slots;do not erase that input-size cost.

## I — Recognition

Clarify whether an array is heap-positioned,compressed BFS,preorder-with-null markers or a traversal value list. These formats are not interchangeable. Choose a representation suited to sparsity and needed navigation;complete heaps suit arrays,arbitrary binary shapes often suit nodes.

## J — Common mistakes

Do not compact null slots,compute child indices in unchecked int,attach before a parent exists,accept an occupied orphan,or claim array length equals node count. Do not infer left/right shape from preorder alone. Validate the entire input before construction so malformed slots do not silently disappear below an absent root.

## K — Practice

Must Do:implement both builders,compare ordered traversals and positional occupancy on generated valid slots,then test invalid orphans. Recommended[108.Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/)after BST ordering and[105.Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)in the reconstruction lesson;their contracts differ. Metadata/access unverified;Not Started.

## L — Worked task

To encode root7with only right child8,use[7,null,8],not[7,8]. The latter creates a LEFT child under positional rules. For a right-right grandchild9,the positional input needsindex6:[7,null,8,null,null,null,9]. Compressed BFS would instead encode[7,null,8,null,9]. Naming the format prevents a correct algorithm from constructing the wrong intended tree.

## M — Exercises

1. Build the normal and right-only trees with both methods,tracking everyindex,parent/side and allocation.
2. Compare positional versus compressed representations for a long skewed tree and explain different storage costs. [Separate answers](../STRUCTURE_SOLUTIONS.md).

## N — Interview checks

Why immediate-parent validation suffices? Applying it repeatedly reaches root,so all ancestors exist. Why long indices? Child arithmetic may exceed int before the bounds check. Why recursive depth logarithmic here? Each child approximately doubles its positional index. Does this make recursion safe on arbitrary pointer chains? No,that is a different input representation.

## O — Revision and references

Original Java17 TreeStructureChecks passed46,036checks across3000generatedslotarrays and N-arystars,including occupancy,parent-position traversal checks,independent shape predicates and orphan rejection. [Tests](../tests/TreeStructureChecks.java),[source](../examples/TreeStructures.java). Pinned Java container/identity references:[receipts](../../research/source-checks.json). No online acceptance claimed.

[Chapter](../README.md) · [Terminology](../01-structure-terminology/README.md) · [Exercises](../STRUCTURE_EXERCISES.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |

[Previous lesson](../01-structure-terminology/README.md) · [Next lesson](../03-preorder-traversal/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

# Morris inorder/preorder: temporary predecessor threads and exact restoration

## A — Purpose and contract

Return inorder or preorder values from a trusted finite proper binary tree with exclusive access. Input has no cycles/shared children. Temporary right-link threads replace the explicit traversal stack;all original links are restored on NORMAL completion. Do not concurrently inspect/mutate the tree,stop early,or insert callbacks that can throw while threads are live. Allocation failure/asynchronous interruption is outside the restoration guarantee. O(1)auxiliary workspace excludes the returned O(n)list.

## B — Invariant and correctness

When current has a left child,its inorder predecessor is the rightmost node in that left subtree. Its originally null right link can temporarily point back to current. A null predecessor.right means first arrival:create the return thread and descend left. predecessor.right==current means the left subtree has finished:remove the thread and continue right. Inorder emits current on second arrival;preorder on first arrival. With no left child,both emit immediately and move right,possibly following a return thread. Each created thread is removed at its matching second arrival before normal termination.

## C — Model

```text
    2             1.right=null -> temporary 1.right=2
   / \            descend left; visit1; follow thread back2
  1   3           remove 1.right=2; visit2(inorder); move3
```

The predecessor is a NODE identity,not a matching payload. Duplicate values cannot identify whether a thread points to current.

## D — Steps

At current with no left child,append value and move right. Otherwise scan predecessor.right until null or current. If null,emit only for preorder,install the thread,move left. If current,clear the thread,emit only for inorder,move right. Use one shared engine parameter to keep restoration mechanics identical. No recursion,discovery map,parent map or auxiliary stack is allocated.

## E — Complete Java

[TreeMorris.java](../examples/TreeMorris.java) uses canonical[TreeTraversals.Node](../examples/TreeTraversals.java). [TreeMorrisChecks.java](../tests/TreeMorrisChecks.java) compares explicit-stack orders and snapshots EVERY left/right reference before/after each traversal. Compile both sources and the test with Java17 `--release 17 -Xlint:all -Werror`,then run TreeMorrisChecks. Tests deliberately use extra memory as an oracle;this does not alter the production traversal's workspace bound.

## F — Normal and boundary dry runs

Normal2withleft1/right3:inorder at2creates1→2thread,descends1;emit1,followthread2;find1.right==2,clearit,emit2;move3,emit3,finish[1,2,3]. Preorder emits2beforecreatingthread,then1;secondarrival2clearswithoutemitting;then3,output[2,1,3]. Both leave1.right=null.

Boundary singleton7hasnoleft:emit7,move originalnullright,finish;both orders[7],no threads. Leftchain3→2→1creates2→3then1→2. Inorder emits1,clears1→2/emits2,clears2→3/emits3→[1,2,3]. Preorder emits3,2onfirstarrivals,then1→[3,2,1],clearsbothwithoutsecondemissions. Null returns[];a rightchain emits top-to-bottom in both orders with no threads. Repeated traversal must produce identical outputs and preserve exact links each time.

## G — Approaches

Recursive DFS uses O(h)frames;explicit-stack DFS uses O(h)stored ancestors and never threads input. Morris trades exclusive temporary mutation for constant workspace. If concurrent readers,exception-safe early exit or immutable nodes are required,prefer explicit-stack traversal. An O(n)ownership-validation map would defeat an end-to-end constant-workspace claim,so proper-tree ownership is a precondition here rather than an allocated validation phase.

## H — Complexity

O(n)time/O(1)auxiliary workspace plus O(n)output. Each thread is created/removed once. Rightward predecessor scans traverse relevant subtree right-boundary edges only a bounded number of times overall,so nested scans do not imply quadratic work. Output ArrayList growth is amortized linear overall. On a skewed tree,the production traversal avoids JVM call frames;the test oracle uses an explicit stack.

## I — Recognition

Use when traversal must avoid both recursion and an explicit ancestor stack,and temporary mutation/exclusive access is acceptable. Predecessor threads encode exactly the pending return continuation. Inorder/preorder differ in emission timing,not in how a thread is restored.

## J — Common mistakes

Do not overwrite a nonnull original right child,forget the predecessor.right==current stop,emit twice,compare values instead of node identity,return early with live threads,or claim output storage is constant. Do not run on a cyclic/shared-node graph. The normal-completion guarantee must not be promoted to exception-safe restoration without a separate algorithm/proof.

## K — Practice

Must Do original inorder/preorder Morris implementations with exact link snapshots. Recommended[94.Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/)and[144.Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/),reported Easy. Existing chapter adapters use their own traversal variants;Morris is an additional approach,not a claim that those sources thread nodes. Metadata/access unverified;Not Started.

## L — Worked task

The chapter sample yields inorder[4,2,5,1,3,6]andpreorder[1,2,4,5,3,6]. Thread5→1returnsaftertheentireleftsubtree,while4→2returnsafter2'sleftleaf. Clearing4→2doesnotclear5→1prematurely;each is matched to its own current ancestor. Afterward ordinary level order remains[[1],[2,3],[4,5,6]],providing a visible restoration check in addition to identity snapshots.

## M — Exercises

1. Trace every installed/removed pointer and emission for2(1,3)andleftchain3→2→1,in both orders.
2. Compare output with explicit stacks,and verify original child identities after each traversal and after repeated runs. [Separate answers](../MORRIS_SOLUTIONS.md).

## N — Interview checks

Why predecessor rather than any left-subtree node? Its inorder successor is current,and its missing right link is available. Why not thread a nonnull link? It would destroy an original subtree edge. Can an output callback throw safely? Not under this contract. Why no global visited set? Proper-tree ownership is trusted,and a set would consume O(n)workspace.

## O — Revision and references

Original TreeMorrisChecks passed335,429checks across3000random duplicate-valued trees,null/sample and20000-node leftchain. It verifies exact left/right identity restoration after each run and repeated inorder,not merely output equality. Shared Java array-list/traversal references:[receipts](../../research/source-checks.json);implementation/proof/tests are original,no external-source verification for Morris itself is claimed. [Exercises](../MORRIS_EXERCISES.md),[answers](../MORRIS_SOLUTIONS.md).

[Chapter](../README.md) · [Inorder](../04-inorder-traversal/README.md) · [Preorder](../03-preorder-traversal/README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |

[Previous lesson](../07-bottom-up-metrics/README.md) · [Next lesson](../09-tree-views/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

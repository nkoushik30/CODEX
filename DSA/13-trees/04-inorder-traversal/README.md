# Inorder traversal

## A — Concept overview

Inorder pauses at a parent until its entire left subtree has been processed, then emits the parent and visits right. For a binary search tree this gives sorted values because every left key precedes the parent and every right key follows it. An arbitrary binary tree does not have that numeric ordering. Use inorder for ordered-tree iteration, kth-selection reasoning, or expression-tree presentation. Plain inorder without parentheses cannot preserve expression grouping. Prerequisites are stacks, left/right child links and the distinction between a binary tree and a BST.

Traversal order: **Left → Root → Right**. Input is a finite binary tree, allowing null and repeated integer values. Nodes cannot be cyclic or shared across multiple parents. Output contains one value per node and leaves all links intact.

## B — Internal working and correctness

Recursive proof: left recursion appends precisely the left subtree, then the node is emitted, then right recursion appends precisely the right subtree. For iteration, `current` is the root of the next subtree whose left spine has not yet been explored. The stack stores ancestors waiting for their own visit; a top node is safe to emit only once `current` becomes null. After emitting that node, set current to its right child. Each node is pushed and popped once, so there is no hidden quadratic scan.

## C — Graphical representation

```mermaid
graph TD
  n1["1"] --> n2["2"]
  n1 --> n3["3"]
  n2 --> n4["4"]
  n2 --> n5["5"]
  n3 --> n6["6: right child"]
```

```text
        1
       / \
      2   3
     / \   \
    4   5   6
```

The diagram labels nodes by value; the missing left child of 3 is intentional. The execution table below records the actual data structure after each visit.

## D — Algorithm steps

Begin with current=root and empty stack. Push current and move left until null. Pop the waiting node, emit it, then switch current to its right child. Stop only when both current is null and the stack is empty. An empty stack alone is insufficient: the popped node may have a right subtree still to explore.

## E — Java implementation

The complete [standalone Java source](../examples/TreeTraversals.java) contains `inorderRecursive` and `inorderIterative`, node definition and imports. Compile/run all examples and regression tests with `bash DSA/scripts/verify.sh` from the repository root. Judge submission wrappers are stored in [leetcode-solutions](../leetcode-solutions/README.md); each wrapper has its own directory to prevent duplicate `Solution` conflicts.

## F — Dry runs

### Normal six-node example

Stack states are shown with the top first; queue states show the head first. For inorder, rows combine left-descent pushes with one pop/visit. For postorder, the intermediate column is not final until reversal.

| Step | Node | Before / pending work | Operation | Updated state | Output so far |
|---:|---|---|---|---|---|
| 1 | 4 | `current=1, stack=[]` | Push 1,2,4; pop 4 | `current=null, stack=[2,1]` | `[4]` |
| 2 | 2 | `current=null, stack=[2,1]` | Pop 2; enter right 5 | `current=5, stack=[1]` | `[4,2]` |
| 3 | 5 | `current=5, stack=[1]` | Push/pop 5 | `current=null, stack=[1]` | `[4,2,5]` |
| 4 | 1 | `current=null, stack=[1]` | Pop 1; enter right 3 | `current=3, stack=[]` | `[4,2,5,1]` |
| 5 | 3 | `current=3, stack=[]` | Push/pop 3; enter right 6 | `current=6, stack=[]` | `[4,2,5,1,3]` |
| 6 | 6 | `current=6, stack=[]` | Push/pop 6; finish | `current=null, stack=[]` | `[4,2,5,1,3,6]` |

### Sparse / boundary example

For left-only `9 →left 8 →left 7`, push stack `[7,8,9]` (top first), then pop 7,8,9 to emit `[7,8,9]`. Stack size reaches h=3. A singleton -1 produces `[-1]`; null produces `[]`. Numerical signs play no role in traversal.

## G — Comparing approaches

A naive inorder implementation can return and concatenate many subtree lists, copying O(n²) items on a chain. Shared-list recursion and explicit-stack iteration avoid that. Both cost Θ(n) time and O(h) traversal workspace. Morris traversal obtains O(1) traversal workspace by threading links temporarily; it must restore every link and may be inappropriate for shared or immutable trees. The returned list still occupies Θ(n), even with Morris.

## H — Complexity derivation

Every node is emitted exactly once. Recursion reaches two child references per node, including null links, still Θ(n) operations. Iterative methods enqueue/push and remove each node at most once; any extra reversal remains linear. Best, average and worst time for producing a full traversal of n nodes are Θ(n); there is no probability model needed. The result occupies Θ(n) space. DFS auxiliary stack is O(h), bounded by O(n) in a chain; BFS auxiliary frontier is O(w), bounded by O(n). In a balanced binary tree recursive height is O(log n), while a wide BFS frontier can still be Θ(n). Exclude the output only when explicitly reporting auxiliary space.

## I — Pattern recognition

Requested visitation order and dependency direction select a traversal. If a parent must be processed first, consider preorder; sorted BST iteration suggests inorder; child aggregates suggest postorder; minimum edge depth or per-level groups suggests BFS. These signals are conditional on the input actually being a tree. General graphs require visited tracking, and numeric shortest paths with unequal weights require different methods.

## J — Common mistakes and edge cases

Emitting the node as soon as it is pushed gives preorder-like behavior. Checking only `!stack.isEmpty()` misses the initial descent and possibly right subtrees. Assuming sorted output for the sample is false: its inorder starts `[4,2,5]`. Forgetting to change current to right after pop repeats work or loops.

All methods return empty output for null. Duplicate and negative values are ordinary payloads; no arithmetic comparison is needed. The test suite checks every binary shape through eight nodes, comparing recursion and iteration, and a deep iterative chain. That does not promise recursive safety at arbitrary depth.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | Easy | Direct inorder | Must Do | 20 min | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Strict BST validation | Must Do | 35 min | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Ordered kth selection | Must Do | 35 min | Not Started |
| [173. Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | Medium | Lazy inorder iterator | Recommended | 35 min | Not Started |
| [99. Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | Medium | Detect inorder inversions | Recommended | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked representative problem

For candidate problem 94, the original task summary is: produce inorder traversal values/groups for a binary tree. Constraints affecting this implementation: finite tree, arbitrary integer payloads, possible empty root, and depth potentially unsafe for recursive Java calls. Use `inorderIterative` from the shared source and the corresponding wrapper for the judge's TreeNode. The six-node input and expected result are fully traced in F. Derivation: direct concatenating recursion risks repeated copying; a shared accumulator or explicit traversal state removes that cost. The invariant in B proves correctness. A null root is the first test; the sample, one-sided chain and duplicate-value trees test shape handling. Official current judge constraints remain unverified, so no accepted-submission claim is made.

## M — Implementation exercises

1. Implement a lazy BST iterator with `hasNext` and `next`, using a stack of the next left spine. Test BST 2 with children 1,3 returns 1,2,3; empty iterator has no next.
2. Check whether a binary tree is a strict BST using inorder; reject duplicates. Test root 2 with left 2 is false and root 2 with children 1,3 is true.

Attempt these before opening [the separate exercise solutions](../SOLUTIONS.md). Test both a normal tree and an empty or one-sided tree.

## N — Interview questions and follow-ups

**Why sorted on a BST?** The ordering invariant holds for entire subtrees and induction preserves it. **Time per iterator next?** O(h) worst for one call but O(1) amortized over all n calls. **What if duplicates are allowed?** Specify the BST's equality placement and validation policy; nondecreasing order alone does not enforce a particular side rule.

## O — Revision notes

Remember **Left → Root → Right**, define n/h/w, state whether output space is counted, and reproduce both recursive and explicit-state methods from memory. Must-attempt candidate: [94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/); review the official metadata when accessible.

Five checks: (1) State the invariant. (2) Explain null handling. (3) Trace the six-node tree. (4) Derive stack/frontier bounds on balanced and skewed trees. (5) Give a counterexample for the most common wrong ordering or loop bound.

## References

[Java 17 ArrayDeque API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html), [Princeton Algorithms](https://algs4.cs.princeton.edu/), and the candidate official problem page above. Reference page accessibility was not independently verified here; see the [research log](../../REFERENCES.md).

[Previous lesson](../03-preorder-traversal/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next lesson](../05-postorder-traversal/README.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |

[Previous lesson](../03-preorder-traversal/README.md) · [Next lesson](../05-postorder-traversal/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

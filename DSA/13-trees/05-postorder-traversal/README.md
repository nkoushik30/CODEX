# Postorder traversal

## A — Concept overview

Postorder processes descendants before the parent. It is the natural order for subtree size, height, arithmetic expression evaluation and cleanup of owned subtrees. A parent result can depend on both child results because both are ready before it is processed. Do not use this order when the consumer requires parents to be created before child attachment unless you maintain extra context. Prerequisites are recursive evaluation and explicit stacks.

Traversal order: **Left → Right → Root**. Input is a finite binary tree, allowing null and repeated integer values. Nodes cannot be cyclic or shared across multiple parents. Output contains one value per node and leaves all links intact.

## B — Internal working and correctness

The recursive invariant is that each child subtree has been fully processed before appending the current node. For the iterative method used here, a stack first produces root-right-left: append the root, push left, push right. Reversing the complete sequence gives left-right-root. Algebraically, reverse(root + R + L) equals reverse(L) + reverse(R) + root, and applying this recursively yields postorder. This proof depends on reversing the completed sequence; the intermediate buffer is not already postorder.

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

Return for null. Recursive code visits left, visits right, then appends. Iterative code seeds root, pops/appends each node, pushes left then right, and finally reverses the result list in place. The reversal is another Θ(n) pass, preserving Θ(n) total time. This implementation is suitable for list output; it is not a streaming postorder visitor because it must collect/reverse first.

## E — Java implementation

The complete [standalone Java source](../examples/TreeTraversals.java) contains `postorderRecursive` and `postorderIterative`, node definition and imports. Compile/run all examples and regression tests with `bash DSA/scripts/verify.sh` from the repository root. Judge submission wrappers are stored in [leetcode-solutions](../leetcode-solutions/README.md); each wrapper has its own directory to prevent duplicate `Solution` conflicts.

## F — Dry runs

### Normal six-node example

Stack states are shown with the top first; queue states show the head first. For inorder, rows combine left-descent pushes with one pop/visit. For postorder, the intermediate column is not final until reversal.

| Step | Node | Before / pending work | Operation | Updated state | Output so far |
|---:|---|---|---|---|---|
| 1 | 1 | `[1]` | Append; push 2 then 3 | `[3,2]` | `[1]` |
| 2 | 3 | `[3,2]` | Append; push 6 | `[6,2]` | `[1,3]` |
| 3 | 6 | `[6,2]` | Append leaf | `[2]` | `[1,3,6]` |
| 4 | 2 | `[2]` | Append; push 4 then 5 | `[5,4]` | `[1,3,6,2]` |
| 5 | 5 | `[5,4]` | Append leaf | `[4]` | `[1,3,6,2,5]` |
| 6 | 4 | `[4]` | Append leaf | `[]` | `[1,3,6,2,5,4]` |
| 7 | — | `[]` | Reverse result in place | `[]` | `[4,5,2,6,3,1]` |

### Sparse / boundary example

For root 7 with only right child 8, the intermediate output is `[7,8]`; after reversal it is `[8,7]`. The parent follows the child even when left is missing. Empty root creates no stack and returns `[]`; a singleton stays unchanged by reversal.

## G — Comparing approaches

Naive list concatenation may be quadratic on skewed trees. Shared-output recursion avoids copying but uses the Java call stack. Reverse-output iteration is simple and avoids recursive depth; its returned output buffer is Θ(n), stack O(h). A one-stack/last-visited algorithm can invoke a callback in true postorder without reversing a full output buffer; it needs a different invariant that remembers whether the right subtree has finished. Do not claim reverse-output iteration provides immediate child-before-parent callbacks.

## H — Complexity derivation

Every node is emitted exactly once. Recursion reaches two child references per node, including null links, still Θ(n) operations. Iterative methods enqueue/push and remove each node at most once; any extra reversal remains linear. Best, average and worst time for producing a full traversal of n nodes are Θ(n); there is no probability model needed. The result occupies Θ(n) space. DFS auxiliary stack is O(h), bounded by O(n) in a chain; BFS auxiliary frontier is O(w), bounded by O(n). In a balanced binary tree recursive height is O(log n), while a wide BFS frontier can still be Θ(n). Exclude the output only when explicitly reporting auxiliary space.

## I — Pattern recognition

Requested visitation order and dependency direction select a traversal. If a parent must be processed first, consider preorder; sorted BST iteration suggests inorder; child aggregates suggest postorder; minimum edge depth or per-level groups suggests BFS. These signals are conditional on the input actually being a tree. General graphs require visited tracking, and numeric shortest paths with unequal weights require different methods.

## J — Common mistakes and edge cases

Returning the intermediate buffer without reversal produces root-right-left. Pushing right then left and reversing produces right-left-root, which is also wrong. Evaluating a parent's expression while building the intermediate sequence uses unavailable child results. Distinguish retained output memory from traversal-stack workspace.

All methods return empty output for null. Duplicate and negative values are ordinary payloads; no arithmetic comparison is needed. The test suite checks every binary shape through eight nodes, comparing recursion and iteration, and a deep iterative chain. That does not promise recursive safety at arbitrary depth.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [145. Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) | Easy | Direct postorder | Must Do | 20 min | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Child-height aggregation | Must Do | 20 min | Not Started |
| [543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | Bottom-up diameter | Recommended | 20 min | Not Started |
| [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | Tree DP over child gains | Must Do | 55 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked representative problem

For candidate problem 145, the original task summary is: produce postorder traversal values/groups for a binary tree. Constraints affecting this implementation: finite tree, arbitrary integer payloads, possible empty root, and depth potentially unsafe for recursive Java calls. Use `postorderIterative` from the shared source and the corresponding wrapper for the judge's TreeNode. The six-node input and expected result are fully traced in F. Derivation: direct concatenating recursion risks repeated copying; a shared accumulator or explicit traversal state removes that cost. The invariant in B proves correctness. A null root is the first test; the sample, one-sided chain and duplicate-value trees test shape handling. Official current judge constraints remain unverified, so no accepted-submission claim is made.

## M — Implementation exercises

1. Compute subtree sizes in postorder; sample sizes are 4→1,5→1,2→3,6→1,3→2,1→6. Null size is zero.
2. Implement expression-tree evaluation with explicit division-by-zero behavior; test `(2+3)*4 = 20` and a zero denominator rejection.

Attempt these before opening [the separate exercise solutions](../SOLUTIONS.md). Test both a normal tree and an empty or one-sided tree.

## N — Interview questions and follow-ups

**Why suited to tree DP?** Child states are available before the parent's transition. **Does reversal make it quadratic?** No; it adds one linear pass. **Can it stream?** The shown iterative method cannot; choose recursive visitor or a stateful explicit-stack variant. **How handle cycles?** Input contract forbids them; general graphs need visited/state tracking.

## O — Revision notes

Remember **Left → Right → Root**, define n/h/w, state whether output space is counted, and reproduce both recursive and explicit-state methods from memory. Must-attempt candidate: [145. Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/); review the official metadata when accessible.

Five checks: (1) State the invariant. (2) Explain null handling. (3) Trace the six-node tree. (4) Derive stack/frontier bounds on balanced and skewed trees. (5) Give a counterexample for the most common wrong ordering or loop bound.

## References

[Java 17 ArrayDeque API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html), [Princeton Algorithms](https://algs4.cs.princeton.edu/), and the candidate official problem page above. Reference page accessibility was not independently verified here; see the [research log](../../REFERENCES.md).

[Previous lesson](../04-inorder-traversal/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next lesson](../06-level-order-traversal/README.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |

[Previous lesson](../04-inorder-traversal/README.md) · [Next lesson](../06-level-order-traversal/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

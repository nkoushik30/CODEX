# Preorder traversal

## A — Concept overview

Preorder records a parent before its descendants. Use it when a downstream consumer needs the parent first: emit a directory entry before recursing into its subdirectories, copy a tree while maintaining parent context, or serialize a structure with explicit null markers. Values alone cannot reconstruct an arbitrary tree: a root 1 with left child 2 and a root 1 with right child 2 both have preorder `[1,2]`. A traversal visits structure, not numeric sort order. Prerequisites are recursive calls and LIFO stacks. For bottom-up calculations such as subtree sizes, postorder is usually more direct.

Traversal order: **Root → Left → Right**. Input is a finite binary tree, allowing null and repeated integer values. Nodes cannot be cyclic or shared across multiple parents. Output contains one value per node and leaves all links intact.

## B — Internal working and correctness

Recursive invariant: `preorder(node,result)` appends exactly that subtree in root-left-right order, preserving the earlier prefix. The null case appends nothing. For a non-null node, appending its value first and then applying the induction hypothesis to left and right establishes the claim. Termination follows from finite subtree size strictly decreasing. Iterative invariant: reading the pending stack from top to bottom gives the roots of unexplored subtrees in their required next-visit order. Pushing right before left preserves that order because the stack is LIFO.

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

Recursive steps: return immediately for null; append the current value; completely process left; completely process right. Iterative steps: seed stack with root if present; pop one node; append its value; push non-null right; push non-null left; repeat until empty. Never push null into `ArrayDeque`. The return value is a list and the tree is not modified.

## E — Java implementation

The complete [standalone Java source](../examples/TreeTraversals.java) contains `preorderRecursive` and `preorderIterative`, node definition and imports. Compile/run all examples and regression tests with `bash DSA/scripts/verify.sh` from the repository root. Judge submission wrappers are stored in [leetcode-solutions](../leetcode-solutions/README.md); each wrapper has its own directory to prevent duplicate `Solution` conflicts.

## F — Dry runs

### Normal six-node example

Stack states are shown with the top first; queue states show the head first. For inorder, rows combine left-descent pushes with one pop/visit. For postorder, the intermediate column is not final until reversal.

| Step | Node | Before / pending work | Operation | Updated state | Output so far |
|---:|---|---|---|---|---|
| 1 | 1 | `[1]` | Emit 1; push 3 then 2 | `[2,3]` | `[1]` |
| 2 | 2 | `[2,3]` | Emit 2; push 5 then 4 | `[4,5,3]` | `[1,2]` |
| 3 | 4 | `[4,5,3]` | Leaf: emit only | `[5,3]` | `[1,2,4]` |
| 4 | 5 | `[5,3]` | Leaf: emit only | `[3]` | `[1,2,4,5]` |
| 5 | 3 | `[3]` | Emit 3; push 6 | `[6]` | `[1,2,4,5,3]` |
| 6 | 6 | `[6]` | Emit 6; finish | `[]` | `[1,2,4,5,3,6]` |

### Sparse / boundary example

For the right-only tree `7 →right 8 →right 9`, states are `[7] → [8] → [9] → []`; output is `[7,8,9]`. The explicit preorder stack has only one element here even though recursive depth is three; O(h) is an upper bound, not a claim that every tree realizes it. For null root, no stack is seeded and result is `[]`.

## G — Comparing approaches

A recursive method that repeatedly concatenates returned subtree lists can copy values at each ancestor: O(n²) on a chain. Accumulating into one list avoids that repeated copying. Recursive and iterative versions both perform Θ(n) work. Explicit iteration avoids unbounded Java call-stack growth but still has a pending frontier. Threaded traversal can reduce workspace by temporarily modifying pointers, with restoration obligations; it is a separate algorithm, not an unqualified improvement.

## H — Complexity derivation

Every node is emitted exactly once. Recursion reaches two child references per node, including null links, still Θ(n) operations. Iterative methods enqueue/push and remove each node at most once; any extra reversal remains linear. Best, average and worst time for producing a full traversal of n nodes are Θ(n); there is no probability model needed. The result occupies Θ(n) space. DFS auxiliary stack is O(h), bounded by O(n) in a chain; BFS auxiliary frontier is O(w), bounded by O(n). In a balanced binary tree recursive height is O(log n), while a wide BFS frontier can still be Θ(n). Exclude the output only when explicitly reporting auxiliary space.

## I — Pattern recognition

Requested visitation order and dependency direction select a traversal. If a parent must be processed first, consider preorder; sorted BST iteration suggests inorder; child aggregates suggest postorder; minimum edge depth or per-level groups suggests BFS. These signals are conditional on the input actually being a tree. General graphs require visited tracking, and numeric shortest paths with unequal weights require different methods.

## J — Common mistakes and edge cases

Pushing left before right makes the right subtree execute first, producing `[1,3,6,2,5,4]` on the sample. Using values as a visited set drops distinct nodes whose values are equal; the tree structure identifies nodes. Omitting null markers from serialization loses shape. Recursive traversal on a long chain can throw `StackOverflowError`.

All methods return empty output for null. Duplicate and negative values are ordinary payloads; no arithmetic comparison is needed. The test suite checks every binary shape through eight nodes, comparing recursion and iteration, and a deep iterative chain. That does not promise recursive safety at arbitrary depth.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [144. Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | Easy | Direct preorder | Must Do | 20 min | Not Started |
| [105. Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | Medium | Construct from preorder/inorder | Must Do | 35 min | Not Started |
| [114. Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | Medium | Preorder-preserving flatten | Recommended | 35 min | Not Started |
| [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | Hard | Traversal with shape encoding | Must Do | 55 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked representative problem

For candidate problem 144, the original task summary is: produce preorder traversal values/groups for a binary tree. Constraints affecting this implementation: finite tree, arbitrary integer payloads, possible empty root, and depth potentially unsafe for recursive Java calls. Use `preorderIterative` from the shared source and the corresponding wrapper for the judge's TreeNode. The six-node input and expected result are fully traced in F. Derivation: direct concatenating recursion risks repeated copying; a shared accumulator or explicit traversal state removes that cost. The invariant in B proves correctness. A null root is the first test; the sample, one-sided chain and duplicate-value trees test shape handling. Official current judge constraints remain unverified, so no accepted-submission claim is made.

## M — Implementation exercises

1. Emit `(value,depth)` pairs in preorder. Test sample: `(1,0),(2,1),(4,2),(5,2),(3,1),(6,2)`; edge: empty tree emits nothing.
2. Implement preorder serialization with `#` for null and explain why nulls matter. For a root 7 with only right child 8, expect `7,#,8,#,#`; see separate solutions.

Attempt these before opening [the separate exercise solutions](../SOLUTIONS.md). Test both a normal tree and an empty or one-sided tree.

## N — Interview questions and follow-ups

**Why push right first?** LIFO reverses push order, so left becomes next. **Is preorder sorted?** No; a BST inorder is sorted under its ordering rule. **Follow-up: bounded memory?** Discuss recursion depth, explicit frontier and pointer-threading tradeoffs. **Can duplicates occur?** Yes; visit each node, not each distinct value.

## O — Revision notes

Remember **Root → Left → Right**, define n/h/w, state whether output space is counted, and reproduce both recursive and explicit-state methods from memory. Must-attempt candidate: [144. Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/); review the official metadata when accessible.

Five checks: (1) State the invariant. (2) Explain null handling. (3) Trace the six-node tree. (4) Derive stack/frontier bounds on balanced and skewed trees. (5) Give a counterexample for the most common wrong ordering or loop bound.

## References

[Java 17 ArrayDeque API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html), [Princeton Algorithms](https://algs4.cs.princeton.edu/), and the candidate official problem page above. Reference page accessibility was not independently verified here; see the [research log](../../REFERENCES.md).

[Previous lesson](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next lesson](../04-inorder-traversal/README.md) · [Practice problems](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |

[Previous lesson](../02-representations-construction/README.md) · [Next lesson](../04-inorder-traversal/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

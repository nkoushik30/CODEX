# Level-order traversal

## A — Concept overview

Level order groups nodes by distance in edges from the root. A FIFO queue processes the earliest discovered nodes first, making it natural for breadth-first views, shallowest-leaf search and per-depth summaries. A tree gives each non-root node one parent; general graph BFS additionally needs visited tracking. Grouping by level differs from simply returning a flat BFS list. Prerequisites are queues and depth.

Traversal order: **Depth 0 → Depth 1 → …**. Input is a finite binary tree, allowing null and repeated integer values. Nodes cannot be cyclic or shared across multiple parents. Output contains one value per node and leaves all links intact.

## B — Internal working and correctness

At the beginning of an outer iteration the queue contains exactly the next level in left-to-right order. Capture its size k; removing exactly k nodes and enqueuing their left then right children leaves precisely the following level. Induction from the root proves grouping and order. The recursive alternative is DFS that appends each node to a list indexed by its depth; left-first DFS preserves left-to-right ordering within each list, even though the actual visitation order is depth-first.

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

Empty root returns no levels. Otherwise offer root. While the queue has work, save levelSize=queue.size(), allocate one level list, remove levelSize nodes, append their values and enqueue non-null children, then append the completed level. Do not reevaluate queue.size() as the loop bound while changing the queue.

## E — Java implementation

The complete [standalone Java source](../examples/TreeTraversals.java) contains `levelOrderRecursive` and `levelOrder`, node definition and imports. Compile/run all examples and regression tests with `bash DSA/scripts/verify.sh` from the repository root. Judge submission wrappers are stored in [leetcode-solutions](../leetcode-solutions/README.md); each wrapper has its own directory to prevent duplicate `Solution` conflicts.

## F — Dry runs

### Normal six-node example

Stack states are shown with the top first; queue states show the head first. For inorder, rows combine left-descent pushes with one pop/visit. For postorder, the intermediate column is not final until reversal.

| Step | Node | Before / pending work | Operation | Updated state | Output so far |
|---:|---|---|---|---|---|
| 1 | 1 | `queue=[1], size=1` | Remove 1; enqueue 2,3 | `[2,3]` | `[[1]]` |
| 2 | 2 | `queue=[2,3], size=2` | Remove 2; enqueue 4,5 | `[3,4,5]` | current level `[2]` |
| 3 | 3 | remaining original level count 1 | Remove 3; enqueue 6 | `[4,5,6]` | `[[1],[2,3]]` |
| 4 | 4 | `queue=[4,5,6], size=3` | Remove leaf | `[5,6]` | current level `[4]` |
| 5 | 5 | remaining original level count 2 | Remove leaf | `[6]` | current level `[4,5]` |
| 6 | 6 | remaining original level count 1 | Remove leaf; append level | `[]` | `[[1],[2,3],[4,5,6]]` |

### Sparse / boundary example

For a right-only chain 7→8→9, queue frames are `[7]→[8]→[9]→[]` and levels are `[[7],[8],[9]]`. Queue width stays one while recursive depth is three. Null returns `[]`, not `[[]]`. A singleton returns `[[value]]`.

## G — Comparing approaches

Repeatedly finding each depth with a fresh DFS may cost O(nh), hence O(n²) on a chain. One BFS is Θ(n) with O(w) frontier space, where w is maximum width. The provided depth-indexed DFS also takes Θ(n), with O(h) stack. Both retain Θ(n) values in the output. BFS finds a minimum-depth leaf directly; depth-indexed DFS constructs level groups but does not process nodes in increasing depth.

## H — Complexity derivation

Every node is emitted exactly once. Recursion reaches two child references per node, including null links, still Θ(n) operations. Iterative methods enqueue/push and remove each node at most once; any extra reversal remains linear. Best, average and worst time for producing a full traversal of n nodes are Θ(n); there is no probability model needed. The result occupies Θ(n) space. DFS auxiliary stack is O(h), bounded by O(n) in a chain; BFS auxiliary frontier is O(w), bounded by O(n). In a balanced binary tree recursive height is O(log n), while a wide BFS frontier can still be Θ(n). Exclude the output only when explicitly reporting auxiliary space.

## I — Pattern recognition

Requested visitation order and dependency direction select a traversal. If a parent must be processed first, consider preorder; sorted BST iteration suggests inorder; child aggregates suggest postorder; minimum edge depth or per-level groups suggests BFS. These signals are conditional on the input actually being a tree. General graphs require visited tracking, and numeric shortest paths with unequal weights require different methods.

## J — Common mistakes and edge cases

Using `for(i=0;i<queue.size();i++)` changes the bound as children arrive: levels can mix or stop early. Pushing children into a stack gives DFS rather than BFS. Enqueueing null fails for ArrayDeque. A queue can be Θ(n) on a broad balanced tree even though height is logarithmic.

All methods return empty output for null. Duplicate and negative values are ordinary payloads; no arithmetic comparison is needed. The test suite checks every binary shape through eight nodes, comparing recursion and iteration, and a deep iterative chain. That does not promise recursive safety at arbitrary depth.

## K — Practice immediately after the algorithm

| Problem ID and title | Reported difficulty (unverified) | Pattern | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | Level-order traversal | Must Do | 25 min | Not Started |

Official ID/title/difficulty/access metadata is **unverified in this environment**: a direct official-source request was blocked by the proxy on 2026-12-09. These canonical candidate links come from the user's brief. They do not count as verified problem metadata. Further related problems and required 3–8 problem selections remain in the chapter coverage backlog.

## L — Worked representative problem

For candidate problem 102, the original task summary is: produce level-order traversal values/groups for a binary tree. Constraints affecting this implementation: finite tree, arbitrary integer payloads, possible empty root, and depth potentially unsafe for recursive Java calls. Use `levelOrder` from the shared source and the corresponding wrapper for the judge's TreeNode. The six-node input and expected result are fully traced in F. Derivation: direct concatenating recursion risks repeated copying; a shared accumulator or explicit traversal state removes that cost. The invariant in B proves correctness. A null root is the first test; the sample, one-sided chain and duplicate-value trees test shape handling. Official current judge constraints remain unverified, so no accepted-submission claim is made.

## M — Implementation exercises

1. Compute per-level sums as long; sample sums `[1,5,15]`, empty `[]`; test values near Integer.MAX_VALUE.
2. Return zigzag levels without costly front-insertion into ArrayList. Sample `[[1],[3,2],[4,5,6]]`; singleton unchanged.

Attempt these before opening [the separate exercise solutions](../SOLUTIONS.md). Test both a normal tree and an empty or one-sided tree.

## N — Interview questions and follow-ups

**Why capture size?** It separates this frontier from its children. **Space?** O(w) frontier plus O(n) output; width may be linear. **DFS alternative?** Pass depth and append to levels[depth]. **Minimum depth?** Return at first leaf in FIFO BFS; a node with one missing child is not automatically a leaf.

## O — Revision notes

Remember **Depth 0 → Depth 1 → …**, define n/h/w, state whether output space is counted, and reproduce both recursive and explicit-state methods from memory. Must-attempt candidate: [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/); review the official metadata when accessible.

Five checks: (1) State the invariant. (2) Explain null handling. (3) Trace the six-node tree. (4) Derive stack/frontier bounds on balanced and skewed trees. (5) Give a counterexample for the most common wrong ordering or loop bound.

## References

[Java 17 ArrayDeque API](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html), [Princeton Algorithms](https://algs4.cs.princeton.edu/), and the candidate official problem page above. Reference page accessibility was not independently verified here; see the [research log](../../REFERENCES.md).

[Previous lesson](../05-postorder-traversal/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next lesson](../README.md) · [Practice problems](../PROBLEMS.md)

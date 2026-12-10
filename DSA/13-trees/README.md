# Chapter 13 — Trees

A tree is a connected acyclic graph. For a rooted binary tree, each node has at most two ordered children. Depth counts edges from the root; height counts the longest downward edge path (state convention explicitly; some sources count nodes). A subtree is itself a tree rooted at a node. General trees allow arbitrary children; N-ary trees bound or leave the number of children open.

## Binary tree forms

A full/proper tree has zero or two children per node; a complete tree fills levels left-to-right except possibly the last; a perfect tree has all internal nodes with two children and all leaves on one level. Balanced usually means height O(log n) under a specified balance invariant. A skewed tree can have height n−1. These definitions are distinct. Array representation is efficient for complete trees/heaps; object nodes are convenient for sparse general binary trees.

## Four essential traversals

For the example tree below, recursive DFS visits each node once:

```text
        1
       / \\
      2   3
     / \\   \\
    4   5   6
```

- Preorder: process node, left, right → `1,2,4,5,3,6`.
- Inorder: left, node, right → `4,2,5,1,3,6`.
- Postorder: left, right, node → `4,5,2,6,3,1`.
- Level order: FIFO by depth → `1 | 2,3 | 4,5,6`.

Each is O(n) time because each node is processed once. Recursive DFS uses O(h) call frames; h=O(log n) for balanced trees and O(n) for a skewed tree. Iterative DFS uses an explicit stack, similarly O(h) for standard traversal; BFS queue can hold O(w), where w is maximum level width (worst O(n)).

Preorder call-stack trace begins `pre(1) → pre(2) → pre(4) → pre(null) → pre(null) → pre(5)...`; return from each null base case resumes the parent's next call. Inorder's explicit stack pushes `1,2,4`, then pops/visits `4`, then `2`, then reaches `5`; the invariant is that the stack holds ancestors whose left subtree is explored but node/right work remains. Postorder here reverses a root-right-left-style stack output; alternative one-stack algorithms need a last-visited marker. Level order captures queue size before processing each level so child nodes are placed in the next level, not current.

The exact executable code and all four expected sequences are in [TreeTraversals.java](examples/TreeTraversals.java). Empty tree produces empty outputs. For deeply skewed input, recursive traversal may overflow the Java call stack; use iterative traversal when depth is not bounded.

## Broader tree curriculum

The topic matrix enumerates tree views, Morris traversal, height/depth, diameter, path sums, LCA, distance-K/burning, width, invert/flatten, serialization, reconstruction, Euler tours, binary lifting, tree DP and rerooting DP. These require separate lessons and tests, not extrapolated claims from the four foundational traversals.

- [Problems](PROBLEMS.md) · [solutions](SOLUTIONS.md) · [cheat sheet](CHEAT_SHEET.md) · [revision](REVISION.md)

## Detailed traversal lessons

- [Preorder: root before descendants](03-preorder-traversal/README.md)
- [Inorder: explicit left-spine invariant](04-inorder-traversal/README.md)
- [Postorder: child dependencies and reverse-output iteration](05-postorder-traversal/README.md)
- [Level order: frontier boundaries and recursive depth grouping](06-level-order-traversal/README.md)

[Isolated judge wrappers](leetcode-solutions/README.md) and [exercise solutions](SOLUTIONS.md) accompany these lessons.

## Bottom-up metrics

[Depths,balance,diameter and maximum path sum](07-bottom-up-metrics/README.md) adds an original iterative ownership-validating implementation,paired normal/boundary traces and18,016independent checks. [Exercises](METRIC_EXERCISES.md) and[separate answers](METRIC_SOLUTIONS.md) complement the traversal exercises. Other advanced tree topics remain in progress.

## Structure and construction

[Rooted terminology/N-ary trees/shape predicates](01-structure-terminology/README.md) and[positional representations with recursive/iterative construction](02-representations-construction/README.md) add original Java17 implementations and46,036independent checks. [Exercises](STRUCTURE_EXERCISES.md) and[answers](STRUCTURE_SOLUTIONS.md) are separate. These lessons distinguish identity from payload,child degree from graph degree,and positional slots from compressed BFS tokens.

## Morris traversal

[Constant-workspace inorder/preorder with temporary threads](08-morris-traversal/README.md) includes normal-completion restoration proof,paired traces and335,429focused output/link-identity checks. [Exercises](MORRIS_EXERCISES.md) and[answers](MORRIS_SOLUTIONS.md) are separate. TreeViews source/tests are also under development;their dedicated instruction/integration remains pending.

## Views and positional width

[Vertical/top/bottom/side/zigzag/boundary views](09-tree-views/README.md) and[exact sparse positional width](10-positional-width/README.md) include explicit tie policies,paired traces and independent DFS-coordinate/path oracles. [Exercises](VIEW_EXERCISES.md),[separate answers](VIEW_SOLUTIONS.md),[full source](examples/TreeViews.java) and judge adapters103/199/987/662 accompany them.

## Paths, relations, transformations and ancestor indexing

- [Root-to-leaf and arbitrary downward path sums](11-tree-paths/README.md)
- [Structural equality, symmetry and subtree matching](12-tree-relations/README.md)
- [Inversion and preorder identity-preserving flattening](13-tree-transformations/README.md)
- [LCA, distances, distance-K and burning queries](14-ancestor-distance-index/README.md)
- [Euler subtree intervals and binary lifting](15-euler-binary-lifting/README.md)

[Exercises](RELATION_EXERCISES.md), [separate answers](RELATION_SOLUTIONS.md), [TreeRelations](examples/TreeRelations.java) and [TreeIndex](examples/TreeIndex.java) accompany these lessons. The index captures topology once and deliberately ignores later child-link edits. Focused suites passed111,507 and771,293 independent assertions; integrated evidence is maintained in the validation report.

## Codec, reconstruction, tree DP and rerooting

- [Explicit-null iterative serialization/deserialization](16-serialization-codec/README.md)
- [Preorder/inorder and postorder/inorder reconstruction](17-traversal-reconstruction/README.md)
- [Independent-set and vertex-cover tree DP](18-tree-dynamic-programming/README.md)
- [All-source distance sums through rerooting](19-rerooting-distance-sums/README.md)

[Exercises](CODEC_DP_EXERCISES.md), [separate answers](CODEC_DP_SOLUTIONS.md), [TreeCodec](examples/TreeCodec.java) and [TreeDynamic](examples/TreeDynamic.java) accompany the lessons. The general rerooting method supports arbitrary-degree undirected trees and validates their structure. Reconstruction requires unique payloads; the explicit-null codec supports duplicates.

## Recursive DFS, iterative DFS and BFS routes

The [preorder lesson](03-preorder-traversal/README.md) proves recursive/explicit-stack DFS and call order; [inorder](04-inorder-traversal/README.md) explains the pending-ancestor stack, while [postorder](05-postorder-traversal/README.md) handles child-before-parent dependencies. Together they cover recursive/iterative DFS independently of numeric BST ordering. [Level order](06-level-order-traversal/README.md) proves FIFO frontier boundaries, shows both a normal sparse tree and empty/singleton cases, and distinguishes true BFS from DFS grouped by depth. Canonical recursive/iterative implementations and exhaustive-shape tests remain shared rather than duplicated. Related [general unit/multi-source BFS](../12-queues-deques/05-breadth-first-frontiers/README.md) demonstrates the queue-order counterexample.

<!-- generated-chapter-index -->

## Complete subtopic index

- [Rooted tree structure, terminology and shape predicates](01-structure-terminology/README.md)
- [Binary representations and recursive/iterative construction from positional slots](02-representations-construction/README.md)
- [Preorder traversal](03-preorder-traversal/README.md)
- [Inorder traversal](04-inorder-traversal/README.md)
- [Postorder traversal](05-postorder-traversal/README.md)
- [Level-order traversal](06-level-order-traversal/README.md)
- [Bottom-up tree metrics: depths, balance, diameter and maximum path sum](07-bottom-up-metrics/README.md)
- [Morris inorder/preorder: temporary predecessor threads and exact restoration](08-morris-traversal/README.md)
- [Tree views: level sides, zigzag, boundaries and ordered vertical coordinates](09-tree-views/README.md)
- [Maximum positional width: sparse gaps and exact normalized indices](10-positional-width/README.md)
- [Tree paths: root-to-leaf output, target filtering and arbitrary downward sums](11-tree-paths/README.md)
- [Identity-independent structural equality, mirror symmetry and subtree matching](12-tree-relations/README.md)
- [Tree inversion and preorder flattening with original node identities](13-tree-transformations/README.md)
- [Lowest common ancestors, distances, distance-K sets and burning time](14-ancestor-distance-index/README.md)
- [Euler subtree intervals and binary lifting over a captured tree](15-euler-binary-lifting/README.md)
- [A shape-preserving preorder codec with null markers and iterative parsing](16-serialization-codec/README.md)
- [Reconstruction from preorder/inorder or postorder/inorder with unique values](17-traversal-reconstruction/README.md)
- [Tree DP states: weighted independent sets and minimum vertex cover](18-tree-dynamic-programming/README.md)
- [Rerooting DP: sum of distances from every vertex in linear time](19-rerooting-distance-sums/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).

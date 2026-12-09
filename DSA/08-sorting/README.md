# Chapter 08 — Sorting

Sorting rearranges values into an order so later operations can exploit adjacency, binary search, greedy ordering or deduplication. Before sorting, decide whether stability, in-place behavior, custom ordering, original indices, worst-case latency or bounded key ranges matter.

| Algorithm family | Typical time | Extra memory | Stable? | Use/limits |
|---|---:|---:|---|---|
| Insertion | O(n²), best O(n) | O(1) | Yes | Small or nearly sorted arrays. |
| Merge | O(n log n) | O(n) | Yes | Predictable bound and stable ordering. |
| Quick | expected O(n log n), worst O(n²) | recursion | Usually no | Good locality; pivot strategy matters. |
| Heap | O(n log n) | O(1) iterative | No | In-place worst-case bound, weaker locality. |
| Counting | O(n+k) | O(n+k) | Can be | Bounded integer key range k. |
| Radix | O(d(n+b)) | O(n+b) | Per-pass stable | Fixed-width/key representation and digit count d. |

The [merge sort example](../07-searching/examples/SearchAlgorithms.java) illustrates split/recurse/merge and stability (`<=` chooses the left item first on equal keys). Java library sorting is the default choice unless the task requires a different contract. Comparator subtraction can overflow; use `Integer.compare` or comparator combinators.

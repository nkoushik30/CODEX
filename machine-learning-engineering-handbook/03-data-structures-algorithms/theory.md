# Data Structures and Algorithms for Machine Learning Engineering

Data structures and algorithms support preprocessing, indexing, inference and training pipelines. Correctness includes shape/ordering and boundary behavior; performance includes memory movement and allocation, not only asymptotic complexity. This Python chapter covers arrays/lists, hash maps/sets, heaps, sorting/searching, graph traversal, recursion, dynamic programming and algorithm validation. The lab implements merge sort, lower-bound search and BFS on small Python inputs.

## Complexity and representations

Define n and the operation before giving complexity. Python list indexing is O(1), while middle insertion shifts items. Dict/set operations are expected O(1) under ordinary hashing, but collision/adversarial behavior matters. Heap push/pop are O(log n); obtaining only the smallest item is O(1). NumPy arrays use contiguous typed buffers and vectorized operations but may allocate intermediates; Python list-of-number memory differs substantially. Algorithmic complexity does not capture cache locality, vectorization or interpreter overhead.

## Search, sort and graphs

Binary search requires sorted data and an explicit duplicate/boundary contract. Merge sort is stable O(n log n) with auxiliary storage. BFS on adjacency lists is O(V+E) and gives unweighted shortest path lengths. DFS can recurse deeply; iterative traversal avoids interpreter recursion limits. Dijkstra requires nonnegative edge weights. Use a heap for priority work and define tie-breaking for reproducibility.

## Dynamic programming and validation

Dynamic programming identifies state, transition, base case and evaluation order; memoization avoids repeated recursive subproblems. Greedy methods require a proof of the greedy-choice property. Validate with brute force on small generated inputs, property tests and reference implementations. Measure memory, allocation and data conversion costs in addition to runtime. For ML systems, preserve row identity and feature/label alignment during sorting and joins.

The lab checks merge sort against Python's trusted sorting, lower-bound behavior and BFS order. Unit tests do not validate large-scale vectorized kernels or production throughput. [Python complexity reference](https://wiki.python.org/moin/TimeComplexity), [Python heapq](https://docs.python.org/3/library/heapq.html), [NumPy arrays](https://numpy.org/doc/stable/user/basics.creation.html).

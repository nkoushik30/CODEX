# Data structures and algorithms for ML pipelines

A Python list supports append with amortized constant work and indexed access. Inserting at the front shifts elements. A deque supports fast operations at both ends. Dictionaries and sets give expected constant-time lookup under a suitable hash distribution, but memory and iteration semantics matter. A heap can maintain top-k candidates without holding the full stream. Sorting is useful when global ordering is required. Binary search requires a monotonic condition. For graph workloads, BFS finds shortest unweighted paths and adjacency lists scale with edges and vertices.

For data pipelines, complexity depends on both observations and dimension. A naive pairwise distance between n vectors of dimension d costs O(n²d), and retaining all distances uses O(n²) memory. Chunking reduces memory even if compute remains quadratic. A heap with k elements gives O(n log k) selection and O(k) auxiliary memory. Stable tie-breakers prevent nondeterministic ordering across processing workers. Vectorization can reduce interpreter overhead. Continue measuring memory exposure from temporary arrays, broadcasting and data copies.

## Interview and revision

Explain how a heap bounds memory compared with an all-pairs or all-items materialization and when approximate selection becomes useful.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [CPython 3.12.14 control flow and functions](https://raw.githubusercontent.com/python/cpython/v3.12.14/Doc/tutorial/controlflow.rst)
- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)

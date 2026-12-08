# Data structures and algorithms using Java

Choose data structures by operations, cardinality and workload. Arrays favor indexed reads and contiguous scans. A stack supports LIFO processing, a queue supports FIFO and `ArrayDeque` works well for both when you control capacity and synchronization. A hash map supports expected constant-time lookup when keys distribute well. A priority queue retrieves pending items by priority but arbitrary removal or membership may have different costs. Balanced search structures support ordered scans and range queries. Graphs can be dense or sparse, affecting storage layout and algorithm costs.

Binary search needs a sorted or monotonic predicate and a loop invariant. Define a half-open search interval to avoid off-by-one errors. BFS finds fewest edges in an unweighted graph using queue order. DFS can explore reachability and detect cycles with appropriate visited and active state. Dijkstra assumes nonnegative edge weights. Dynamic programming stores results for overlapping subproblems and must consider base cases and whether in-place updates are safe. Benchmark against realistic data distribution after choosing correct complexity.

## Interview and revision

Explain the conditions under which a binary-search predicate is monotonic and how lower and upper bound differ with duplicates.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OpenJDK ArrayList API and implementation](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/ArrayList.java)

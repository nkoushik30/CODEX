# Data Structures and Algorithms Using Java

Data structures define how data is represented and updated; algorithms define operations over that representation. Choose based on invariant, access pattern, input scale, memory budget and worst-case behavior. This Java 21 chapter covers asymptotic analysis, arrays/lists, stacks/queues, hash tables, trees/heaps, sorting/searching, graphs, recursion and dynamic programming. The lab implements merge sort, binary search and breadth-first traversal on synthetic inputs; it is not a benchmark suite.

## Complexity and data structures

Big-O describes growth class, not elapsed time or a complete cost model. State input size and operation. Arrays provide indexed access and contiguous storage; insertion may shift elements. Linked structures support local relinking but carry pointer/allocation costs. Hash tables offer expected constant-time lookup under suitable hashing, with worst-case degradation. Balanced search trees support ordered navigation in logarithmic time. Heaps expose an extremum efficiently but are not fully sorted. Amortized analysis averages occasional expensive operations over a sequence; it is distinct from average-case probability assumptions.

## Algorithms and invariants

Binary search requires sorted input and careful interval invariants; use an overflow-safe midpoint. Merge sort is stable and O(n log n) with extra memory. Quicksort has good expected behavior but quadratic worst case absent protections. BFS explores unweighted graph distances by layers in O(V+E); DFS supports reachability/topological patterns. Dijkstra requires nonnegative edge weights. Dynamic programming stores overlapping subproblem results; define state and transition before implementation. Greedy algorithms require a proof property, not an intuitive choice.

## Correctness and performance

For every algorithm define empty, duplicate, malformed and boundary behavior; prove loop invariants or use a reference implementation for generated cases. Avoid recursion depth assumptions for unbounded input. Measure allocation and memory as well as runtime. Inputs from users may be adversarial; consider collision behavior, integer overflow and denial-of-service complexity. Big-O alone does not establish production suitability.

The lab sorts without mutating caller arrays, searches duplicates with lower-bound semantics and traverses graphs with deterministic neighbor order. Checks include generated sorted comparisons, empty arrays and disconnected vertices. They establish only these contracts. [OpenJDK collections](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/package-summary.html), [Princeton Algorithms resources](https://algs4.cs.princeton.edu/home/), [Java Arrays API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html).

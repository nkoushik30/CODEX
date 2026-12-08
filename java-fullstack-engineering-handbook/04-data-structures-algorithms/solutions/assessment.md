# Data Structures and Algorithms assessment key

1. Growth trend with input size under stated measure.
2. Average-case assumes distribution; amortized averages a sequence under potential/accounting.
3. Array access O(1), insert shift O(n); list indexed access O(n), local relink O(1) after node found.
4. Expected O(1) suitable hashes; pathological cases can degrade.
5. Ordered navigation with logarithmic height.
6. Extremum at root; not sorted full iteration.
7. LIFO versus FIFO.
8. Sorted/monotone input.
9. First index whose value is ≥ target.
10. `lo+(hi-lo)/2` avoids sum overflow for valid nonnegative bounds.
11. O(n log n), O(n) auxiliary memory.
12. Equal keys retain prior relative order.
13. O(V+E).
14. Unweighted graph shortest edge-count distance.
15. Negative edge can improve already-finalized distance.
16. Store results of overlapping subproblems with defined transitions.
17. State encodes subproblem; recurrence relates smaller states.
18. Locally optimal may block global solution absent exchange/greedy-choice proof.
19. Property maintained around every loop iteration.
20. Compare implementation with trusted reference across varied generated inputs.
21. Sorted, reverse, duplicates, extremes, empty/singleton and adversarial patterns.
22. Stable equality/hash contract and input limits; inspect collision behavior.
23. Heap O(n log k), O(k) memory versus O(n log n) full sort.
24. Stack overflow/resource exhaustion.
25. Memory can be binding production resource, especially large structures.
26. Reproducible generated test sequence.
27. Start/neighbor bounds and graph representation assumptions.
28. Selected algorithm behavior and generated merge-sort agreement.
29. Throughput, allocation and latency under representative runtime/input distribution.
30. Passing correctness/property tests plus independent performance/security evidence for scale claims; synthetic fixtures are not a benchmark.

# Sorting — compact reference

| Algorithm | Time | Auxiliary storage | Stable? / assumptions |
|---|---|---|---|
| Bubble early exit | Best O(n), worst O(n²) | O(1) | Yes, strict>swaps |
| Selection | Θ(n²) comparisons | O(1) | No |
| Insertion | O(n+inversions), worst O(n²) | O(1) | Yes, strict>shifts |
| Shell halving gaps | O(n²) worst; gap dependent | O(1) | No |
| Merge with boundary skip | Sorted O(n), worst O(n log n) | O(n)+O(log n) stack | Yes, left ties |
| Quick Lomuto/Hoare | Average/appropriate model O(n log n), worst O(n²) | O(log n) smaller-side stack | No; return contracts differ |
| Random three-way | Expected O(n log n), worst O(n²); equals O(n) | O(log n) stack | No; pivot model stated |
| Heap | O(n) build,O(n log n) worst total | O(1) | No |
| Counting | O(n+range) | O(n+range) | Stable scatter; budget guard |
| Signed radix | O(4(n+256)) | O(n+256) | Stable passes;32-bit keys |
| Bucket | Uniform expected O(n+B+n²/B), worst O(n²+B) | O(n+B) | Per-bucket stable insertion; finite[0,1) |
| Cyclic permutation | O(n) | O(1) | Restricted1..n unique domain; duplicate may partly mutate |
| Inversion/reverse count | O(n log n) | O(n)+stack | Clone input; long strict predicates |

Lomuto pivot finalized; recurse excluding it. Hoare split not pivot; recurse[lo,p] and[p+1,hi]. Three-way equal band excluded. Smaller-side recursion bounds stack but does not remove quadratic time. Reverse pairs compare(long)a[i]>2L*a[j] and must count even already-sorted negatives.

Object/List library sorting is stable; primitive equal values have no separate identity. Use comparingInt/Integer.compare, explicit null/tie policy and a modifiable list. Arrays.asList supports sort but not resizing; List.of cannot sort. TimSort/hybrid observations are pinned implementation details; read API guarantees separately.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)

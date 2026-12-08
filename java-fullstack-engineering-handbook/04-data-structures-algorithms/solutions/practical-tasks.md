# Data structures and algorithms practical answers

1. Merge sort T(n)=2T(n/2)+O(n)=O(n log n), O(n) auxiliary space.
2. Maintain half-open [low,high), move high on value≥target; return insertion position.
3. Array index access O(1), interior insert O(n); linked insertion O(1) only after node found, indexed access O(n).
4. Transfer input to output stack only when needed; amortized O(1) queue ops.
5. Immutable equality fields and equal objects same hash; force collisions to validate equals resolution.
6. Heap O(n log k) time/O(k) space versus full sort O(n log n)/O(n) result space, assuming k≪n.
7. BFS parent map from source; reconstruct backward; O(V+E).
8. Negative edges can invalidate settled shortest-distance greedy assumption.
9. Define state, base cases and transition; test against brute force for small inputs.
10. Construct an instance where locally best choice blocks a better complete solution; then do not use greedy without proof.
11. Include sorted, reverse, duplicate-heavy, min/max integer and random seeded arrays.
12. Use overflow-safe midpoint/arithmetic and iterative algorithm or explicit depth bounds for untrusted size.

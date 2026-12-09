# Chapter 04 — Two Pointers

Two pointers reduce repeated search by moving boundaries under a proof. For sorted pair sum, if `a[left]+a[right]` is too small, no pair using this left endpoint and any index ≤right can reach the target; discard left. If too large, discard right symmetrically. The sorted-order precondition is essential. Use `long` for sum.

For sorted duplicate compaction, `write` marks the next unique slot and `read` scans. The prefix `[0,write)` remains unique and equal to the distinct values scanned. The method mutates in O(n) time and O(1) extra space; only the returned prefix is meaningful.

The chapter examples cover opposite-direction and same-direction pointers. Fast/slow pointers on linked structures appear in Chapter 10. Pair/triplet/four-sum generalization requires duplicate skipping and careful overflow-safe sums; do not infer a K-sum implementation solely from the pair example.

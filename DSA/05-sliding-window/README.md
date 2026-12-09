# Chapter 05 — Sliding Window

A sliding window maintains a contiguous interval while each endpoint moves forward. Fixed-size maximum sum uses add-right/remove-left in O(n), even when values are negative. For variable-size windows, the validity predicate must support monotone expansion/contraction. For example, sum ≤K is monotone under adding/removing nonnegative values, but fails with negatives; use prefix sums plus an appropriate structure instead.

For at-most-K-distinct strings, maintain frequencies and a distinct count; shrink from left until valid. Each UTF-16 code-unit index enters and leaves once, so O(n) time; this implementation uses a fixed 65,536-counter array (O(1) with respect to n but substantial fixed memory) and treats surrogate halves separately. Use code-point-aware maps if problem semantics require Unicode code points.

Exactly K distinct can be derived as `atMost(K) - atMost(K-1)` when counting subarrays and the at-most helper's contract is proven. Sliding maximum needs a monotonic deque of candidate indices, expiring stale indices and removing dominated tails; see the topic inventory and add a dedicated implementation before treating it as complete.

# Distributed Time and Ordering assessment answer key

1. **Expected answer:** Elapsed-time measurement without wall-clock jumps affecting duration.
2. **Expected answer:** If event A causally precedes B, timestamp A is lower than B.
3. **Expected answer:** No; concurrent events can have ordered scalar values.
4. **Expected answer:** Ability to distinguish concurrent histories under tracked membership.
5. **Expected answer:** Physical time with logical component.
6. **Expected answer:** Clock skew, synchronization uncertainty and clock corrections.
7. **Expected answer:** Deterministic total order for equal logical timestamps.
8. **Expected answer:** No.
9. **Expected answer:** Sequence guarantees within one data partition or key scope.
10. **Expected answer:** Coordination limits availability/throughput and introduces central dependency.
11. **Expected answer:** Synchronizes clocks within uncertainty; it does not create perfect global time.
12. **Expected answer:** Missing expected event number in ordered stream.
13. **Expected answer:** Compare received sequence with expected next index.
14. **Expected answer:** Physical time estimates have bounded error, not exact global agreement.
15. **Expected answer:** When event occurred in domain, distinct from processing/arrival time.
16. **Expected answer:** When system processed the event.
17. **Expected answer:** Client clock can be skewed, delayed or maliciously set.
18. **Expected answer:** Order implied by communication/dependency between events.
19. **Expected answer:** Every pair is comparable under a consistent ordering rule.
20. **Expected answer:** max(local,remote)+1.
21. **Expected answer:** Preserve useful physical-time proximity with logical ordering component.
22. **Expected answer:** Metadata size grows with tracked participants/epochs.
23. **Expected answer:** Misrepresenting causality due to skew or late arrival.
24. **Expected answer:** No.
25. **Expected answer:** Logical tick/receive and deterministic `(clock,node)` comparison.
26. **Expected answer:** Use a monotonic clock rather than wall time.
27. **Expected answer:** Partition/sequence by account and define gap handling.
28. **Expected answer:** Set clock to max(local,remote)+1 before processing event.
29. **Expected answer:** Lamport greater values respect causal order, but cannot infer causal relation from comparison alone.
30. **Expected answer:** Use stable node id but describe it as deterministic total ordering, not causality.

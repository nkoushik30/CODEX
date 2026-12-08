# Distributed Time and Ordering interview questions and answers

1. **Question:** What does a monotonic clock provide?
   **Answer:** Elapsed-time measurement without wall-clock jumps affecting duration.

2. **Question:** What does Lamport clock preserve?
   **Answer:** If event A causally precedes B, timestamp A is lower than B.

3. **Question:** Can Lamport comparison prove causality?
   **Answer:** No; concurrent events can have ordered scalar values.

4. **Question:** What does vector clock add?
   **Answer:** Ability to distinguish concurrent histories under tracked membership.

5. **Question:** What does HLC combine?
   **Answer:** Physical time with logical component.

6. **Question:** Why is wall clock unreliable globally?
   **Answer:** Clock skew, synchronization uncertainty and clock corrections.

7. **Question:** What is a tie-breaker for?
   **Answer:** Deterministic total order for equal logical timestamps.

8. **Question:** Does tie-breaker imply cause?
   **Answer:** No.

9. **Question:** What is per-partition ordering?
   **Answer:** Sequence guarantees within one data partition or key scope.

10. **Question:** Why is global order expensive?
   **Answer:** Coordination limits availability/throughput and introduces central dependency.

11. **Question:** What does NTP do?
   **Answer:** Synchronizes clocks within uncertainty; it does not create perfect global time.

12. **Question:** What is a sequence gap?
   **Answer:** Missing expected event number in ordered stream.

13. **Question:** How detect a sequence gap?
   **Answer:** Compare received sequence with expected next index.

14. **Question:** Why track uncertainty?
   **Answer:** Physical time estimates have bounded error, not exact global agreement.

15. **Question:** What is event time?
   **Answer:** When event occurred in domain, distinct from processing/arrival time.

16. **Question:** What is processing time?
   **Answer:** When system processed the event.

17. **Question:** Why distrust client timestamp?
   **Answer:** Client clock can be skewed, delayed or maliciously set.

18. **Question:** What is causal order?
   **Answer:** Order implied by communication/dependency between events.

19. **Question:** What does a total order require?
   **Answer:** Every pair is comparable under a consistent ordering rule.

20. **Question:** What does Lamport receive calculate?
   **Answer:** max(local,remote)+1.

21. **Question:** Why use HLC?
   **Answer:** Preserve useful physical-time proximity with logical ordering component.

22. **Question:** What cost do vector clocks add?
   **Answer:** Metadata size grows with tracked participants/epochs.

23. **Question:** What does time-based audit sorting risk?
   **Answer:** Misrepresenting causality due to skew or late arrival.

24. **Question:** Does the lab model NTP?
   **Answer:** No.

25. **Question:** What does the lab verify?
   **Answer:** Logical tick/receive and deterministic `(clock,node)` comparison.

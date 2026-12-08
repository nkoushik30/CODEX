# Distributed Identifiers interview questions and answers

1. **Question:** What is UUIDv4 based on?
   **Answer:** Random bits with format/version constraints.

2. **Question:** What is UUIDv7 property?
   **Answer:** Time-oriented sortable UUID format with random/counter components.

3. **Question:** What is ULID?
   **Answer:** 128-bit time plus randomness identifier with lexical sortability.

4. **Question:** What does Snowflake encode?
   **Answer:** Usually timestamp, worker id and per-time-unit sequence.

5. **Question:** What guarantees uniqueness in Snowflake?
   **Answer:** Unique worker allocation plus time/sequence assumptions.

6. **Question:** What is sequence overflow?
   **Answer:** More IDs requested in time unit than available sequence space.

7. **Question:** What should rollback do?
   **Answer:** Wait/reject/use defined logical policy; avoid duplicate time/sequence.

8. **Question:** Is sortable id globally causal?
   **Answer:** No.

9. **Question:** Why can random UUID hurt indexes?
   **Answer:** Random insertion order can reduce locality in some index structures.

10. **Question:** Why separate public and internal id?
   **Answer:** Protect internal order/volume and prevent enumeration.

11. **Question:** What is collision probability?
   **Answer:** Probability random identifiers duplicate under bit-space/generation assumptions.

12. **Question:** Why define uniqueness scope?
   **Answer:** Guarantee differs across process, worker, deployment, time and namespace.

13. **Question:** What is worker ID?
   **Answer:** Generator identity bits that must be uniquely allocated.

14. **Question:** What happens on worker reuse?
   **Answer:** Possible duplicate if timestamp/sequence state overlaps.

15. **Question:** What is monotonic ULID mode?
   **Answer:** A strategy to increment randomness component within same timestamp for ordering.

16. **Question:** Does time order equal commit order?
   **Answer:** No; clocks, concurrent generation and delivery differ.

17. **Question:** How handle clock skew?
   **Answer:** Monitor, bound and define reject/wait/logic behavior.

18. **Question:** What is identifier enumeration?
   **Answer:** Guessing sequential IDs to access/extract objects.

19. **Question:** How prevent ID security bypass?
   **Answer:** Authorization on object access; obscurity is not authorization.

20. **Question:** What should generator persist?
   **Answer:** Worker/epoch/sequence state if uniqueness depends on restart continuity.

21. **Question:** What does lab test?
   **Answer:** Local monotonicity, sequence exhaustion, rollback and worker range.

22. **Question:** Does local lab prove distributed uniqueness?
   **Answer:** No.

23. **Question:** What is a central sequence tradeoff?
   **Answer:** Simple global order at coordination/availability/capacity cost.

24. **Question:** What does timestamp encoding expose?
   **Answer:** Approximate creation time/volume patterns.

25. **Question:** What does random component provide?
   **Answer:** Collision resistance under assumptions and less predictability.

# Beginner-Level Systems interview questions and answers

1. **Question:** What is URL shortener core invariant?
   **Answer:** Each active short code resolves to intended destination under uniqueness/expiry policy.

2. **Question:** What is pastebin expiration?
   **Answer:** Retention rule deleting or making content inaccessible after configured time.

3. **Question:** What is token bucket?
   **Answer:** Rate limiter allowing bursts with tokens replenished over time.

4. **Question:** What is leaky bucket?
   **Answer:** Rate shaping/limiting that processes at a bounded steady rate.

5. **Question:** Why use async notifications?
   **Answer:** Decouple request acceptance from slow provider delivery.

6. **Question:** What is fanout?
   **Answer:** Distributing one event/message to many recipients.

7. **Question:** How prevent duplicate delivery?
   **Answer:** Stable message idempotency and provider/consumer deduplication.

8. **Question:** What is signed upload URL?
   **Answer:** Time-limited scoped permission to upload directly to object store.

9. **Question:** Why scan uploads?
   **Answer:** Malicious files can exploit downstream parsers/users.

10. **Question:** What is redirect abuse?
   **Answer:** Short links used for phishing/malware or unsafe destinations.

11. **Question:** What is code space?
   **Answer:** Number of possible distinct identifiers for chosen alphabet/length.

12. **Question:** Why use CDN?
   **Answer:** Cache content near users and reduce origin load/latency.

13. **Question:** What is idempotency?
   **Answer:** Repeated operation does not create duplicate effect.

14. **Question:** What is backpressure?
   **Answer:** Limit/slow producers when downstream capacity is insufficient.

15. **Question:** What is DLQ?
   **Answer:** Queue for messages failing bounded processing.

16. **Question:** What is staleness?
   **Answer:** Age/delay of read state relative to authoritative update.

17. **Question:** Why estimate traffic?
   **Answer:** Size storage, bandwidth, cache and capacity from explicit assumptions.

18. **Question:** What is a hot key?
   **Answer:** Key with concentrated load causing uneven partition/worker pressure.

19. **Question:** What is API contract?
   **Answer:** Defined request/response semantics, errors and constraints.

20. **Question:** Why include security in HLD?
   **Answer:** Trust boundaries and access are fundamental architecture choices.

21. **Question:** What is failure domain?
   **Answer:** Components sharing a likely common failure.

22. **Question:** What is SLO?
   **Answer:** Reliability target for measured service indicator over window.

23. **Question:** How present trade-off?
   **Answer:** Tie choice to requirements and quantify consequences/alternatives.

24. **Question:** What is graceful degradation?
   **Answer:** Safe reduced capability when dependencies fail.

25. **Question:** What belongs in beginner design?
   **Answer:** Clear requirements, simple architecture, basic estimates and key risks.

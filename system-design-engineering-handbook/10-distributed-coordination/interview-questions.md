# Distributed Coordination interview questions and answers

1. **Question:** What is distributed coordination?
   **Answer:** Agreement/synchronization among independent processes around shared decisions.

2. **Question:** What is a lease?
   **Answer:** Time-bounded ownership claim renewed under coordination service rules.

3. **Question:** Why is lease alone insufficient?
   **Answer:** A paused stale holder can resume and act after expiry.

4. **Question:** What is fencing token?
   **Answer:** Monotonically increasing ownership epoch checked by protected resource.

5. **Question:** Where validate fencing token?
   **Answer:** At the resource accepting writes.

6. **Question:** What is an ephemeral node?
   **Answer:** Coordination record tied to client session and removed after session expiry.

7. **Question:** Are watches durable event logs?
   **Answer:** No; they can be delayed/one-shot and clients should reread state.

8. **Question:** What is compare-and-set?
   **Answer:** Atomic update conditional on an expected version/value.

9. **Question:** Why version configuration?
   **Answer:** Detect stale reads and coordinate conditional updates.

10. **Question:** Does leader election fence writes?
   **Answer:** No; resource must reject stale epoch.

11. **Question:** What is session churn?
   **Answer:** Frequent coordination session expiry/reconnect activity.

12. **Question:** Why avoid coordinator on data-plane request?
   **Answer:** It adds latency/load and creates availability dependency.

13. **Question:** What does quorum loss mean?
   **Answer:** Coordination service cannot safely make decisions under its protocol.

14. **Question:** What is lock timeout uncertainty?
   **Answer:** Client has no response; lock state/work may still exist.

15. **Question:** How test stale holder?
   **Answer:** Pause old client, acquire newer token, resume and attempt write; require rejection.

16. **Question:** What is idempotent operation?
   **Answer:** Repeated logical operation produces same effect as one execution.

17. **Question:** Why have resource check token?
   **Answer:** Lock client’s belief can be stale or bypassed.

18. **Question:** What is a watch used for?
   **Answer:** Notification to reread changed coordination state.

19. **Question:** What should recovery do after reconnect?
   **Answer:** Reestablish session, reread authoritative version and validate ownership.

20. **Question:** What is fencing issuer limitation in lab?
   **Answer:** Single process only; no durable multi-node token generation.

21. **Question:** What is a coordinator hot spot?
   **Answer:** Many clients generate excessive load on central coordination service.

22. **Question:** What does fail-closed mean?
   **Answer:** Reject operation when authority cannot be verified.

23. **Question:** When might fail-open be acceptable?
   **Answer:** Only if invariant and product risk explicitly permit operation without coordinator.

24. **Question:** What is a lock service not?
   **Answer:** A substitute for idempotency or resource-level safety.

25. **Question:** Does the lab implement a lease?
   **Answer:** No, only monotonically increasing local tokens.

# Replication interview questions and answers

1. **Question:** What is synchronous replication?
   **Answer:** Acknowledgment waits for required replica confirmation under the configured protocol.

2. **Question:** What is asynchronous replication?
   **Answer:** Primary can acknowledge before followers apply; lag/data-loss window may exist.

3. **Question:** What is replication lag?
   **Answer:** Difference/delay between committed primary position and replica-applied position.

4. **Question:** What is RPO?
   **Answer:** Maximum acceptable data-loss interval.

5. **Question:** What is RTO?
   **Answer:** Target time to restore service.

6. **Question:** Why is replica not backup?
   **Answer:** Deletion/corruption can replicate; backup has independent retention and restore capability.

7. **Question:** What is leader-follower replication?
   **Answer:** Leader accepts ordered writes; followers apply and may serve reads.

8. **Question:** Why can follower read be stale?
   **Answer:** Replication applies after primary commit.

9. **Question:** How implement read-your-writes?
   **Answer:** Use session commit token, route to primary or wait until replica catches up.

10. **Question:** What is split brain?
   **Answer:** Multiple nodes believe they can act as authoritative leader.

11. **Question:** What is fencing?
   **Answer:** Reject operations from stale owner/epoch at the resource.

12. **Question:** What is multi-leader conflict?
   **Answer:** Concurrent writes to same logical data require detection and resolution.

13. **Question:** What should failover test measure?
   **Answer:** Detection, promotion, routing, lost writes, consistency and recovery duration.

14. **Question:** What is resynchronization?
   **Answer:** Bringing a replica back in sync after downtime/divergence.

15. **Question:** Why independent backup retention?
   **Answer:** Protects against replicated logical corruption or deletion.

16. **Question:** What does synchronous ack trade?
   **Answer:** Latency/availability for stronger durability under its assumptions.

17. **Question:** What does replica count guarantee?
   **Answer:** Only number of configured copies, not RPO/RTO or independence.

18. **Question:** What is applied log position?
   **Answer:** Replica progress marker indicating records processed through a point.

19. **Question:** When should stale replica be rejected?
   **Answer:** When lag exceeds application freshness requirement.

20. **Question:** What does a read-routing helper prove?
   **Answer:** Only offset-selection behavior under synthetic integers.

21. **Question:** What is replication divergence?
   **Answer:** Different replicas contain inconsistent state beyond expected transient lag.

22. **Question:** What metrics detect stalled replication?
   **Answer:** Lag age/bytes, apply rate, queue depth and error counts.

23. **Question:** What is a point-in-time restore?
   **Answer:** Restore from backup/logs to a chosen historical time.

24. **Question:** Why are cross-region failures correlated?
   **Answer:** Shared control plane, network, identity or deployment can affect both.

25. **Question:** Does failover eliminate data loss?
   **Answer:** No; recovery depends on acknowledgment, replication and failure timing.

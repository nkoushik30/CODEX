# Distributed Systems Interview Preparation interview questions and answers

1. **Question:** What is consensus?
   **Answer:** Agreement among distributed processes on a value despite specified faults.

2. **Question:** What is safety?
   **Answer:** Nothing bad occurs, such as two conflicting committed values.

3. **Question:** What is liveness?
   **Answer:** Something good eventually occurs, such as a decision.

4. **Question:** What is FLP result?
   **Answer:** Deterministic consensus cannot guarantee termination in fully asynchronous system with one crash failure.

5. **Question:** What is Paxos?
   **Answer:** Consensus family using proposer/acceptor/learner roles and quorum promises/accepts.

6. **Question:** What is Multi-Paxos?
   **Answer:** Optimization using stable leader for repeated consensus instances.

7. **Question:** What is Raft?
   **Answer:** Consensus protocol with leader election, log replication and safety rules.

8. **Question:** What is Raft term?
   **Answer:** Monotonic election epoch/leader generation.

9. **Question:** What is leader completeness?
   **Answer:** Committed entries appear in future leaders’ logs under Raft rules.

10. **Question:** What is commit index?
   **Answer:** Highest log index known committed by leader/state machine.

11. **Question:** What is crash fault?
   **Answer:** Node stops or loses state/communication but does not act maliciously.

12. **Question:** What is Byzantine fault?
   **Answer:** Node may behave arbitrarily or adversarially.

13. **Question:** What is quorum intersection?
   **Answer:** Overlap of replica sets needed to preserve state across operations.

14. **Question:** What is vector clock?
   **Answer:** Version vector encoding causal ordering/concurrency.

15. **Question:** What is CRDT?
   **Answer:** Replicated data type with merge properties for convergence under defined operations.

16. **Question:** What is G-counter?
   **Answer:** Grow-only counter with per-replica components merged by max.

17. **Question:** What is PN-counter?
   **Answer:** Counter built from positive/negative grow-only components.

18. **Question:** What is sloppy quorum?
   **Answer:** Use reachable substitute nodes when intended replicas unavailable.

19. **Question:** What is failure detector?
   **Answer:** Mechanism that suspects process failure based on timing/heartbeats.

20. **Question:** Why timeout cannot prove failure?
   **Answer:** Slow node and delayed network are indistinguishable in asynchronous system.

21. **Question:** What is fencing token?
   **Answer:** Monotonic authority token checked by resource to reject stale holder.

22. **Question:** What is membership change risk?
   **Answer:** Replica configuration changes can invalidate quorum intersection assumptions.

23. **Question:** How test consensus safety?
   **Answer:** Generate schedules/faults and assert invariant across every event trace.

24. **Question:** What is liveness testing?
   **Answer:** Check eventual progress under explicitly stated fairness/network assumptions.

25. **Question:** Are educational implementations production-ready?
   **Answer:** No; they omit hardening, persistence, membership, recovery and extensive fault validation.

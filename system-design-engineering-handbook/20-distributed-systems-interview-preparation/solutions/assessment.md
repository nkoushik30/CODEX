# Distributed Systems Interview Preparation assessment answer key

1. **Expected answer:** Agreement among distributed processes on a value despite specified faults.
2. **Expected answer:** Nothing bad occurs, such as two conflicting committed values.
3. **Expected answer:** Something good eventually occurs, such as a decision.
4. **Expected answer:** Deterministic consensus cannot guarantee termination in fully asynchronous system with one crash failure.
5. **Expected answer:** Consensus family using proposer/acceptor/learner roles and quorum promises/accepts.
6. **Expected answer:** Optimization using stable leader for repeated consensus instances.
7. **Expected answer:** Consensus protocol with leader election, log replication and safety rules.
8. **Expected answer:** Monotonic election epoch/leader generation.
9. **Expected answer:** Committed entries appear in future leaders’ logs under Raft rules.
10. **Expected answer:** Highest log index known committed by leader/state machine.
11. **Expected answer:** Node stops or loses state/communication but does not act maliciously.
12. **Expected answer:** Node may behave arbitrarily or adversarially.
13. **Expected answer:** Overlap of replica sets needed to preserve state across operations.
14. **Expected answer:** Version vector encoding causal ordering/concurrency.
15. **Expected answer:** Replicated data type with merge properties for convergence under defined operations.
16. **Expected answer:** Grow-only counter with per-replica components merged by max.
17. **Expected answer:** Counter built from positive/negative grow-only components.
18. **Expected answer:** Use reachable substitute nodes when intended replicas unavailable.
19. **Expected answer:** Mechanism that suspects process failure based on timing/heartbeats.
20. **Expected answer:** Slow node and delayed network are indistinguishable in asynchronous system.
21. **Expected answer:** Monotonic authority token checked by resource to reject stale holder.
22. **Expected answer:** Replica configuration changes can invalidate quorum intersection assumptions.
23. **Expected answer:** Generate schedules/faults and assert invariant across every event trace.
24. **Expected answer:** Check eventual progress under explicitly stated fairness/network assumptions.
25. **Expected answer:** No; they omit hardening, persistence, membership, recovery and extensive fault validation.
26. **Expected answer:** Explain safety/liveness assumptions, leader role, log/commit behavior and operational readability without claiming one universally faster.
27. **Expected answer:** State asynchronous model and crash failure; explain deterministic consensus termination limitation with possible delay/failure indistinguishability.
28. **Expected answer:** Define faulty behavior and required assumptions/replica costs; choose threat model before BFT protocol.
29. **Expected answer:** Trace terms/index/leader completeness, AppendEntries consistency and commit rule under leader change.
30. **Expected answer:** Calculate overlap and explain membership/epoch/repair assumptions required for observed guarantee.

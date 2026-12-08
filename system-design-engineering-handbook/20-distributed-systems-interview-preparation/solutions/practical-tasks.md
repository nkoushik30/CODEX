# Distributed Systems Interview Preparation practical task solutions

1. **Solution:** Explain safety/liveness assumptions, leader role, log/commit behavior and operational readability without claiming one universally faster.
2. **Solution:** State asynchronous model and crash failure; explain deterministic consensus termination limitation with possible delay/failure indistinguishability.
3. **Solution:** Define faulty behavior and required assumptions/replica costs; choose threat model before BFT protocol.
4. **Solution:** Trace terms/index/leader completeness, AppendEntries consistency and commit rule under leader change.
5. **Solution:** Calculate overlap and explain membership/epoch/repair assumptions required for observed guarantee.
6. **Solution:** Choose grow-only or PN-counter, define merge and duplicate/replay semantics plus metadata growth.
7. **Solution:** Represent concurrent versions and explain causal relation/conflict resolution to client.
8. **Solution:** Describe temporary substitute replicas and resulting consistency/repair limits.
9. **Solution:** Discuss timeout suspicion, false positives, heartbeat load and network delay ambiguity.
10. **Solution:** Assess etcd/ZooKeeper consistency, sessions/watches, leases, fencing and outage behavior from docs.
11. **Solution:** Seed message delay/drop/partition/crash schedule and assert safety invariants separately from liveness.
12. **Solution:** Summarize problem/model, assumptions, algorithm, guarantees and implementation limitations.

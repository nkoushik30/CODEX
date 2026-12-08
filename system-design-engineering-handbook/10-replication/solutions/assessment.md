# Replication assessment answer key

1. **Expected answer:** Acknowledgment waits for required replica confirmation under the configured protocol.
2. **Expected answer:** Primary can acknowledge before followers apply; lag/data-loss window may exist.
3. **Expected answer:** Difference/delay between committed primary position and replica-applied position.
4. **Expected answer:** Maximum acceptable data-loss interval.
5. **Expected answer:** Target time to restore service.
6. **Expected answer:** Deletion/corruption can replicate; backup has independent retention and restore capability.
7. **Expected answer:** Leader accepts ordered writes; followers apply and may serve reads.
8. **Expected answer:** Replication applies after primary commit.
9. **Expected answer:** Use session commit token, route to primary or wait until replica catches up.
10. **Expected answer:** Multiple nodes believe they can act as authoritative leader.
11. **Expected answer:** Reject operations from stale owner/epoch at the resource.
12. **Expected answer:** Concurrent writes to same logical data require detection and resolution.
13. **Expected answer:** Detection, promotion, routing, lost writes, consistency and recovery duration.
14. **Expected answer:** Bringing a replica back in sync after downtime/divergence.
15. **Expected answer:** Protects against replicated logical corruption or deletion.
16. **Expected answer:** Latency/availability for stronger durability under its assumptions.
17. **Expected answer:** Only number of configured copies, not RPO/RTO or independence.
18. **Expected answer:** Replica progress marker indicating records processed through a point.
19. **Expected answer:** When lag exceeds application freshness requirement.
20. **Expected answer:** Only offset-selection behavior under synthetic integers.
21. **Expected answer:** Different replicas contain inconsistent state beyond expected transient lag.
22. **Expected answer:** Lag age/bytes, apply rate, queue depth and error counts.
23. **Expected answer:** Restore from backup/logs to a chosen historical time.
24. **Expected answer:** Shared control plane, network, identity or deployment can affect both.
25. **Expected answer:** No; recovery depends on acknowledgment, replication and failure timing.
26. **Expected answer:** Define latency/durability/partition tradeoff and acknowledgment point.
27. **Expected answer:** Pass commit position token and wait for follower apply or route to primary.
28. **Expected answer:** Define maximum accepted data-loss window and verify async lag against it.
29. **Expected answer:** Define recovery target and measure detection, promotion and traffic restoration.
30. **Expected answer:** Use epochs/fencing tokens validated by the storage resource.

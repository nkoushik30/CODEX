# Distributed Consensus assessment answer key

1. **Expected answer:** Agreement on an ordered value/state transition under stated failure assumptions.
2. **Expected answer:** No conflicting committed histories/values are accepted.
3. **Expected answer:** Progress eventually occurs under required timing and quorum conditions.
4. **Expected answer:** Three.
5. **Expected answer:** Majority can tolerate f crash failures under the model.
6. **Expected answer:** Monotonic leadership generation used to reject stale authority.
7. **Expected answer:** Prevents a voter from supporting conflicting leaders in that term.
8. **Expected answer:** Voters ensure a candidate’s replicated history is sufficiently up to date.
9. **Expected answer:** Any two sets larger than half share at least one voter.
10. **Expected answer:** No; persistence, terms, log matching and commit rules matter.
11. **Expected answer:** Votes divide across candidates so none gets majority.
12. **Expected answer:** Randomized election timeouts spread retries.
13. **Expected answer:** No; a slow or partitioned leader may still run.
14. **Expected answer:** It preserves safe quorum intersection while transitioning configurations.
15. **Expected answer:** Entry known replicated under protocol conditions so future leaders preserve it.
16. **Expected answer:** Consensus decides order/value; replication stores copies.
17. **Expected answer:** Protocol safety failure if promised state/vote/log data was not persisted.
18. **Expected answer:** Ability for enough members to communicate and satisfy protocol threshold.
19. **Expected answer:** Leadership instability affecting progress/latency.
20. **Expected answer:** A stale former leader may continue operating after being superseded.
21. **Expected answer:** Eventually communication/timing permits a quorum to operate.
22. **Expected answer:** Leadership generation associated with a log entry.
23. **Expected answer:** One-term majority counting and one-vote-per-voter behavior.
24. **Expected answer:** No.
25. **Expected answer:** No; it defines safe behavior despite them.
26. **Expected answer:** Safety prevents conflicting committed values; liveness eventually commits under timing/quorum assumptions.
27. **Expected answer:** Three votes.
28. **Expected answer:** Compare candidate log freshness/commit index before granting a vote.
29. **Expected answer:** Persist one granted candidate per voter/term and reject conflicting request.
30. **Expected answer:** Use randomized election timeout and quorum progress assumptions; suspicion is not proof of failure.

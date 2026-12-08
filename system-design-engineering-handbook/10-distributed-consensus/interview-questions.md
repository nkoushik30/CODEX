# Distributed Consensus interview questions and answers

1. **Question:** What is consensus?
   **Answer:** Agreement on an ordered value/state transition under stated failure assumptions.

2. **Question:** What is safety?
   **Answer:** No conflicting committed histories/values are accepted.

3. **Question:** What is liveness?
   **Answer:** Progress eventually occurs under required timing and quorum conditions.

4. **Question:** How many votes for majority of five?
   **Answer:** Three.

5. **Question:** Why 2f+1 nodes?
   **Answer:** Majority can tolerate f crash failures under the model.

6. **Question:** What is a term/epoch?
   **Answer:** Monotonic leadership generation used to reject stale authority.

7. **Question:** Why vote at most once per term?
   **Answer:** Prevents a voter from supporting conflicting leaders in that term.

8. **Question:** What is log freshness check?
   **Answer:** Voters ensure a candidate’s replicated history is sufficiently up to date.

9. **Question:** Why do majority quorums intersect?
   **Answer:** Any two sets larger than half share at least one voter.

10. **Question:** Does quorum intersection alone prove Raft?
   **Answer:** No; persistence, terms, log matching and commit rules matter.

11. **Question:** What is split vote?
   **Answer:** Votes divide across candidates so none gets majority.

12. **Question:** How mitigate split votes?
   **Answer:** Randomized election timeouts spread retries.

13. **Question:** Can timeout prove leader failed?
   **Answer:** No; a slow or partitioned leader may still run.

14. **Question:** Why joint consensus for membership?
   **Answer:** It preserves safe quorum intersection while transitioning configurations.

15. **Question:** What is committed log entry?
   **Answer:** Entry known replicated under protocol conditions so future leaders preserve it.

16. **Question:** How is consensus different from replication?
   **Answer:** Consensus decides order/value; replication stores copies.

17. **Question:** What can disk loss cause?
   **Answer:** Protocol safety failure if promised state/vote/log data was not persisted.

18. **Question:** What is quorum availability?
   **Answer:** Ability for enough members to communicate and satisfy protocol threshold.

19. **Question:** What should election churn alert indicate?
   **Answer:** Leadership instability affecting progress/latency.

20. **Question:** Why use fencing beyond leader election?
   **Answer:** A stale former leader may continue operating after being superseded.

21. **Question:** What does Raft assume about progress?
   **Answer:** Eventually communication/timing permits a quorum to operate.

22. **Question:** What is a log term?
   **Answer:** Leadership generation associated with a log entry.

23. **Question:** What does the lab exercise?
   **Answer:** One-term majority counting and one-vote-per-voter behavior.

24. **Question:** Does the lab simulate persistence?
   **Answer:** No.

25. **Question:** Does consensus eliminate network partitions?
   **Answer:** No; it defines safe behavior despite them.

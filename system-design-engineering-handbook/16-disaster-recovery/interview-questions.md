# Disaster Recovery interview questions and answers

1. **Question:** What is disaster recovery?
   **Answer:** Restoring critical service/data after major disruption.

2. **Question:** What is RTO?
   **Answer:** Target time to restore service after outage.

3. **Question:** What is RPO?
   **Answer:** Maximum targeted data loss expressed as time.

4. **Question:** What is backup versus replication?
   **Answer:** Backup is recoverable historical copy; replication mirrors changes and may replicate corruption.

5. **Question:** Why test restore?
   **Answer:** Presence of backup does not prove application-consistent recoverability.

6. **Question:** What is immutable backup?
   **Answer:** Backup protected from alteration/deletion for retention period.

7. **Question:** What is cold standby?
   **Answer:** Recovery environment requiring significant activation/provisioning time.

8. **Question:** What is warm standby?
   **Answer:** Partially running recovery environment needing scale/route activation.

9. **Question:** What is active-active?
   **Answer:** Multiple sites concurrently serve workload with coordination/failure considerations.

10. **Question:** What is failback?
   **Answer:** Return service to primary/normal location after recovery.

11. **Question:** Why fence old primary?
   **Answer:** Prevent split brain and conflicting writes after promotion.

12. **Question:** What is replication lag?
   **Answer:** Time/state gap between source and replica.

13. **Question:** What is business impact analysis?
   **Answer:** Assessment of process impact over disruption duration.

14. **Question:** What belongs in DR dependency map?
   **Answer:** Identity, keys, DNS, network, artifacts, people and external providers.

15. **Question:** Why separate backup credentials?
   **Answer:** Compromised production identity should not erase recovery copies.

16. **Question:** What is recovery runbook?
   **Answer:** Ordered actionable steps to restore and verify service.

17. **Question:** How measure achieved RTO?
   **Answer:** Time from defined incident start to verified recovery against scope.

18. **Question:** What should recovery validate?
   **Answer:** Integrity, completeness, access control, application behavior and objectives.

19. **Question:** Why plan communications?
   **Answer:** Stakeholders need timely accurate status and decision ownership.

20. **Question:** What is clean room recovery?
   **Answer:** Isolated restoration environment protected from compromised production.

21. **Question:** Can multi-region replace backup?
   **Answer:** No; replication can propagate deletion/corruption and needs separate recovery copies.

22. **Question:** What is recovery tier?
   **Answer:** Service classification with corresponding priority and targets.

23. **Question:** Why practice failback?
   **Answer:** Returning state/traffic safely can be harder than initial failover.

24. **Question:** What is dependency concentration risk?
   **Answer:** Common provider/service failure can defeat nominally separate recovery locations.

25. **Question:** What is DR exercise evidence?
   **Answer:** Observed times, integrity results, issues, owners and remediation.

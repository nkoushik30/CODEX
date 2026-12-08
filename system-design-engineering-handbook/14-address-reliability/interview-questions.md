# Address Reliability interview questions and answers

1. **Question:** What is SLI?
   **Answer:** Measured service behavior indicator.

2. **Question:** What is SLO?
   **Answer:** Target for SLI over defined period.

3. **Question:** What is error budget?
   **Answer:** Allowed unreliability derived from SLO.

4. **Question:** What is RTO?
   **Answer:** Target time to restore service.

5. **Question:** What is RPO?
   **Answer:** Maximum acceptable data loss interval.

6. **Question:** What is redundancy?
   **Answer:** Duplicate components/capacity to tolerate some failures.

7. **Question:** What is correlated failure?
   **Answer:** Shared cause affecting supposedly redundant components.

8. **Question:** What is FMEA?
   **Answer:** Failure mode and effects analysis.

9. **Question:** What is fault tree?
   **Answer:** Logic model of failure combinations leading to top event.

10. **Question:** Why replication not backup?
   **Answer:** Deletion/corruption may replicate to all copies.

11. **Question:** What is immutable backup?
   **Answer:** Backup protected from alteration/deletion during retention.

12. **Question:** What is failover fencing?
   **Answer:** Prevent old leader/region from writing after ownership changes.

13. **Question:** What is graceful degradation?
   **Answer:** Preserve critical functionality while reducing optional features.

14. **Question:** What is bulkhead?
   **Answer:** Isolate resource pools/workloads to contain failure.

15. **Question:** What is circuit breaker?
   **Answer:** Reject calls during dependency failure and probe recovery.

16. **Question:** What is idempotency?
   **Answer:** Repeated logical action has one intended effect.

17. **Question:** What is split brain?
   **Answer:** Multiple nodes believe they hold exclusive authority.

18. **Question:** What is restore drill?
   **Answer:** Practice recovering from backup and verify time/data objectives.

19. **Question:** What is chaos experiment?
   **Answer:** Controlled fault injection with hypothesis and safety limits.

20. **Question:** Why gradual backlog drain?
   **Answer:** Avoid overwhelming recovered dependencies.

21. **Question:** What is failback?
   **Answer:** Move service/data authority back after recovery.

22. **Question:** Why monitor saturation?
   **Answer:** Resource queues/limits often indicate impending user failure.

23. **Question:** What is multi-region conflict?
   **Answer:** Concurrent writes require authority or conflict resolution.

24. **Question:** Why incident postmortem?
   **Answer:** Capture causes and improvements without assigning blame.

25. **Question:** What proves reliability?
   **Answer:** Measured behavior under explicit tested conditions, not architecture labels.

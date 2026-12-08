# Chaos Engineering interview questions and answers

1. **Question:** What is chaos engineering?
   **Answer:** Controlled experimentation to learn system behavior under failure.

2. **Question:** What is a chaos hypothesis?
   **Answer:** Expected system/user behavior under an injected condition.

3. **Question:** What is steady state?
   **Answer:** Measured normal user-facing behavior used as experiment baseline.

4. **Question:** Why inject faults?
   **Answer:** Reveal unknown dependencies and validate resilience/recovery assumptions.

5. **Question:** What is blast radius?
   **Answer:** Scope of components/users affected by an experiment.

6. **Question:** What is abort condition?
   **Answer:** Predefined signal requiring experiment stop.

7. **Question:** Why start in staging?
   **Answer:** Reduce user impact while testing mechanics; staging still may differ from production.

8. **Question:** What is game day?
   **Answer:** Planned collaborative recovery exercise.

9. **Question:** What is fault injection?
   **Answer:** Deliberately introduce controlled failure such as latency, loss or process termination.

10. **Question:** What is experiment control plane?
   **Answer:** Mechanism that schedules/coordinates injection and observation.

11. **Question:** Why independent kill switch?
   **Answer:** Experiment must stop even if affected control path fails.

12. **Question:** What is resilience validation?
   **Answer:** Evidence that expected detection, mitigation and recovery occur.

13. **Question:** What is chaos monkey?
   **Answer:** A tool/practice that randomly terminates instances under defined scope.

14. **Question:** Why avoid random testing first?
   **Answer:** Unbounded random faults can cause harm before hypotheses and safeguards are known.

15. **Question:** What should be monitored?
   **Answer:** User SLI, dependency saturation, data correctness, alerts and recovery progress.

16. **Question:** What is fault domain?
   **Answer:** Scope sharing a common failure condition.

17. **Question:** How close an experiment?
   **Answer:** Restore steady state, verify recovery, capture evidence and assign follow-up actions.

18. **Question:** Can staging prove production resilience?
   **Answer:** No; environment differences limit inference.

19. **Question:** What is a controlled experiment?
   **Answer:** Bounded, observable change with hypothesis, comparison and stop criteria.

20. **Question:** What is resilience debt?
   **Answer:** Known failure/recovery gaps left unresolved.

21. **Question:** Why include data integrity?
   **Answer:** Availability recovery can still corrupt/lose or expose data.

22. **Question:** What is a rollback trigger?
   **Answer:** Threshold or condition that ends change/experiment and restores baseline.

23. **Question:** What is a tabletop exercise?
   **Answer:** Discussion-based incident response simulation without live system fault.

24. **Question:** How test a dependency outage?
   **Answer:** Inject bounded failure and verify fallback, timeout, SLI and recovery.

25. **Question:** What does chaos test prove?
   **Answer:** Observed behavior for one setup/fault/time, not all failures.

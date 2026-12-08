# Chaos Engineering assessment answer key

1. **Expected answer:** Controlled experimentation to learn system behavior under failure.
2. **Expected answer:** Expected system/user behavior under an injected condition.
3. **Expected answer:** Measured normal user-facing behavior used as experiment baseline.
4. **Expected answer:** Reveal unknown dependencies and validate resilience/recovery assumptions.
5. **Expected answer:** Scope of components/users affected by an experiment.
6. **Expected answer:** Predefined signal requiring experiment stop.
7. **Expected answer:** Reduce user impact while testing mechanics; staging still may differ from production.
8. **Expected answer:** Planned collaborative recovery exercise.
9. **Expected answer:** Deliberately introduce controlled failure such as latency, loss or process termination.
10. **Expected answer:** Mechanism that schedules/coordinates injection and observation.
11. **Expected answer:** Experiment must stop even if affected control path fails.
12. **Expected answer:** Evidence that expected detection, mitigation and recovery occur.
13. **Expected answer:** A tool/practice that randomly terminates instances under defined scope.
14. **Expected answer:** Unbounded random faults can cause harm before hypotheses and safeguards are known.
15. **Expected answer:** User SLI, dependency saturation, data correctness, alerts and recovery progress.
16. **Expected answer:** Scope sharing a common failure condition.
17. **Expected answer:** Restore steady state, verify recovery, capture evidence and assign follow-up actions.
18. **Expected answer:** No; environment differences limit inference.
19. **Expected answer:** Bounded, observable change with hypothesis, comparison and stop criteria.
20. **Expected answer:** Known failure/recovery gaps left unresolved.
21. **Expected answer:** Availability recovery can still corrupt/lose or expose data.
22. **Expected answer:** Threshold or condition that ends change/experiment and restores baseline.
23. **Expected answer:** Discussion-based incident response simulation without live system fault.
24. **Expected answer:** Inject bounded failure and verify fallback, timeout, SLI and recovery.
25. **Expected answer:** Observed behavior for one setup/fault/time, not all failures.
26. **Expected answer:** Name expected user-visible SLI, injected fault, blast radius, control and recovery time before experiment.
27. **Expected answer:** Start in isolated/staging or small cohort, exclude critical windows and define explicit stop conditions.
28. **Expected answer:** Inject bounded delay and verify deadlines, concurrency bounds, fallback and recovery.
29. **Expected answer:** Drain/remove one failure domain and validate capacity, routing, data integrity and alerts.
30. **Expected answer:** Restore isolated sample and confirm application consistency, permissions and measured recovery objective.

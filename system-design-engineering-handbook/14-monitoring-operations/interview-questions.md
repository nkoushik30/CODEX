# Design Monitoring and Operations interview questions and answers

1. **Question:** What is an SLI?
   **Answer:** A measured indicator of a service property experienced by users.

2. **Question:** What is an SLO?
   **Answer:** A target range for an SLI over a defined time window.

3. **Question:** What is an error budget?
   **Answer:** Allowed unreliability implied by the SLO over its window.

4. **Question:** Why use burn rate?
   **Answer:** Estimate how quickly current failures consume the error budget.

5. **Question:** What are RED metrics?
   **Answer:** Rate, errors and duration for request-oriented services.

6. **Question:** What is USE?
   **Answer:** Utilization, saturation and errors for resources.

7. **Question:** What makes an alert actionable?
   **Answer:** Clear owner, user impact, urgency, runbook and safe next action.

8. **Question:** Page versus ticket?
   **Answer:** Page for urgent time-sensitive impact; ticket for nonurgent follow-up.

9. **Question:** What is alert fatigue?
   **Answer:** Reduced response from frequent low-value or noisy alerts.

10. **Question:** What is a golden signal?
   **Answer:** A key measure of user-facing or resource health relevant to operations.

11. **Question:** What is trace context propagation?
   **Answer:** Carrying trace identifiers across service boundaries for request causality.

12. **Question:** Why avoid high-cardinality metrics?
   **Answer:** They multiply time series and can make storage/query costs or performance unmanageable.

13. **Question:** What belongs in a runbook?
   **Answer:** Symptoms, impact, safe diagnosis, mitigation, escalation and recovery verification.

14. **Question:** What is canary analysis?
   **Answer:** Compare a small rollout cohort against baseline using predefined health criteria.

15. **Question:** Liveness versus readiness?
   **Answer:** Liveness indicates process should restart; readiness indicates it should receive traffic.

16. **Question:** Why annotate deploys?
   **Answer:** Correlate behavior change with rollout timing.

17. **Question:** What is an incident timeline?
   **Answer:** Ordered record of observations, actions and impact during response.

18. **Question:** What is blameless review?
   **Answer:** Focus on system conditions and learning rather than assigning personal fault.

19. **Question:** Why measure customer impact?
   **Answer:** Infrastructure signals alone can miss or overstate experienced failures.

20. **Question:** How reduce alert noise?
   **Answer:** Improve symptom signal, windows, dedupe, thresholds and ownership.

21. **Question:** What is SRE?
   **Answer:** Engineering discipline applying software methods to reliability and operations.

22. **Question:** Why set dashboard owners?
   **Answer:** Ensure panels stay correct, useful and maintained.

23. **Question:** What is synthetic monitoring?
   **Answer:** Automated probes that exercise representative user paths.

24. **Question:** What must tracing avoid?
   **Answer:** Secrets, unnecessary personal data and uncontrolled sensitive attributes.

25. **Question:** When page on CPU?
   **Answer:** When saturation threatens user impact or a defined capacity action is needed.

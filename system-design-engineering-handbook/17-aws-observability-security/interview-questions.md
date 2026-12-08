# AWS Observability and Security interview questions and answers

1. **Question:** What is CloudWatch Metrics?
   **Answer:** Time-series AWS and custom metrics service.

2. **Question:** What are CloudWatch Logs?
   **Answer:** Log ingestion, storage, search and metric/alarm features.

3. **Question:** What is CloudTrail?
   **Answer:** Audit of AWS API actions and identity context.

4. **Question:** Why organization trail?
   **Answer:** Consistent multi-account API audit centrally managed.

5. **Question:** What is AWS Config?
   **Answer:** Resource configuration history and compliance evaluation.

6. **Question:** What is GuardDuty?
   **Answer:** Managed threat detection service using AWS telemetry/intelligence.

7. **Question:** What is Security Hub?
   **Answer:** Central security posture/findings aggregation service.

8. **Question:** What is IAM Access Analyzer?
   **Answer:** Analyze resource policies for external/unintended access.

9. **Question:** What is CloudTrail log validation?
   **Answer:** Integrity validation for delivered log files.

10. **Question:** Why separate log account?
   **Answer:** Protect evidence from workload/admin compromise and centralize retention.

11. **Question:** What is missing-data alarm behavior?
   **Answer:** Policy for treating absent metric datapoint in alarm state.

12. **Question:** Why monitor telemetry pipeline?
   **Answer:** Missing logs/metrics can create false sense of health.

13. **Question:** What is AWS Organizations delegated admin?
   **Answer:** Member account designated to manage supported organization security service.

14. **Question:** What is cost anomaly detection?
   **Answer:** Identify unusual spend relative to learned/defined baseline.

15. **Question:** Why tag resources?
   **Answer:** Ownership, allocation and operations.

16. **Question:** What is VPC Flow Logs?
   **Answer:** Network traffic metadata capture.

17. **Question:** What should incident runbook state?
   **Answer:** Trigger, scope, containment, credentials, evidence, escalation and recovery.

18. **Question:** What is security exception?
   **Answer:** Time-bound approved deviation with owner, reason and compensating control.

19. **Question:** Why audit log access?
   **Answer:** Logs may contain sensitive activity and are incident evidence.

20. **Question:** What is least privilege review?
   **Answer:** Assess and reduce unused/excess identity permissions.

21. **Question:** What is alert fatigue?
   **Answer:** Reduced response quality from excessive low-value alerts.

22. **Question:** What is Security Lake?
   **Answer:** Managed security data lake service for centralized security telemetry.

23. **Question:** Why not page on every finding?
   **Answer:** Prioritize by impact/actionability; route other findings through tracked workflow.

24. **Question:** What does GuardDuty finding prove?
   **Answer:** Signal requiring investigation, not definitive compromise determination.

25. **Question:** How test detection?
   **Answer:** Run authorized simulation and verify alert, triage and containment evidence.

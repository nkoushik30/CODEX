# AWS Fundamentals for Java Engineers interview questions and answers

1. **Question:** What is IAM role?
   **Answer:** Assumable identity granting temporary credentials and permissions.

2. **Question:** Why avoid long-lived keys?
   **Answer:** They persist, leak easily and complicate rotation.

3. **Question:** What is VPC?
   **Answer:** Logically isolated virtual network with address ranges and routing.

4. **Question:** What makes subnet public?
   **Answer:** Route to internet gateway plus associated exposure controls.

5. **Question:** Security group versus NACL?
   **Answer:** Stateful resource-level rules versus stateless subnet-level rules.

6. **Question:** What is AZ?
   **Answer:** Isolated availability zone within a region.

7. **Question:** Does multi-AZ mean multi-region?
   **Answer:** No, it addresses regional-zone failure differently.

8. **Question:** What is S3?
   **Answer:** Durable object storage addressed by keys.

9. **Question:** Is S3 POSIX?
   **Answer:** No, object API and semantics differ from filesystem.

10. **Question:** What is RTO?
   **Answer:** Target time to restore service after disruption.

11. **Question:** What is RPO?
   **Answer:** Target maximum data loss measured in time.

12. **Question:** What is CloudTrail?
   **Answer:** Audit record of AWS API activity.

13. **Question:** What is CloudWatch?
   **Answer:** Metrics, logs, alarms and observability service.

14. **Question:** What is KMS?
   **Answer:** Managed cryptographic key service integrated with AWS services.

15. **Question:** What is least privilege?
   **Answer:** Only grant necessary action/resource access.

16. **Question:** What are IAM policy layers?
   **Answer:** Identity/resource policies plus boundaries, org controls and session constraints.

17. **Question:** What is DynamoDB partition key?
   **Answer:** Key component determining item partition placement/access pattern.

18. **Question:** What is NAT gateway cost risk?
   **Answer:** Hourly and data processing/transfer costs can be material.

19. **Question:** What is VPC endpoint?
   **Answer:** Private connectivity from VPC to supported AWS service.

20. **Question:** What is AWS shared responsibility?
   **Answer:** AWS secures cloud infrastructure; customer secures workloads/configuration per service model.

21. **Question:** Why test restore?
   **Answer:** Backup existence does not prove recovery meets objectives.

22. **Question:** What is Well-Architected?
   **Answer:** Framework for reviewing workload design across operational pillars.

23. **Question:** How manage spend?
   **Answer:** Tags, budgets, usage reports, anomaly detection and optimization.

24. **Question:** What is policy-as-code?
   **Answer:** Automated evaluation/enforcement of infrastructure/security rules.

25. **Question:** Can managed service guarantee availability?
   **Answer:** No, workload architecture and configuration still matter.

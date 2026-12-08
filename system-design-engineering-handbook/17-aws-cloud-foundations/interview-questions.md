# AWS Cloud Foundations interview questions and answers

1. **Question:** What is an AWS Region?
   **Answer:** Geographic area containing multiple isolated Availability Zones.

2. **Question:** What is an Availability Zone?
   **Answer:** Isolated location within region designed for fault isolation.

3. **Question:** What is a VPC?
   **Answer:** Logically isolated virtual network in AWS.

4. **Question:** What is IAM role?
   **Answer:** Assumable identity with temporary credentials and policies.

5. **Question:** Why avoid IAM user keys?
   **Answer:** Long-lived credentials increase leak and rotation risk.

6. **Question:** What is SCP?
   **Answer:** Organization policy limiting maximum permissions for member accounts.

7. **Question:** What is S3 Block Public Access?
   **Answer:** Controls preventing public bucket/object access patterns.

8. **Question:** What is VPC endpoint?
   **Answer:** Private connectivity from VPC to supported AWS service.

9. **Question:** What is NAT Gateway?
   **Answer:** Managed network address translation for private subnet outbound access.

10. **Question:** What is CloudTrail?
   **Answer:** Audit record of AWS API activity.

11. **Question:** What is CloudWatch?
   **Answer:** AWS service for metrics, logs, alarms and observability.

12. **Question:** What is KMS key policy?
   **Answer:** Resource policy governing use/admin of a key.

13. **Question:** What is multi-AZ database?
   **Answer:** Managed database deployment with availability across zones.

14. **Question:** What is RDS?
   **Answer:** Managed relational database service.

15. **Question:** What is DynamoDB?
   **Answer:** Managed key-value/document database.

16. **Question:** What is EKS?
   **Answer:** Managed Kubernetes control plane service.

17. **Question:** What is ECS?
   **Answer:** AWS container orchestration service.

18. **Question:** What is Lambda?
   **Answer:** Event-driven serverless compute service.

19. **Question:** What is SageMaker?
   **Answer:** AWS managed ML development/training/inference platform.

20. **Question:** Why tag resources?
   **Answer:** Ownership, cost allocation and operational grouping.

21. **Question:** What is VPC flow log?
   **Answer:** Records IP traffic metadata for network interface/VPC.

22. **Question:** Why separate accounts?
   **Answer:** Isolate environments, permissions, billing and blast radius.

23. **Question:** What is cross-account role?
   **Answer:** Role in another account assumable by trusted principal.

24. **Question:** How protect logs?
   **Answer:** Centralize to restricted account, retention, integrity and access monitoring.

25. **Question:** What is AWS shared responsibility?
   **Answer:** Security tasks are divided between AWS and customer depending on service.

# AWS Architecture Case Studies interview questions and answers

1. **Question:** What is AWS architecture case study?
   **Answer:** Applying AWS service choices and design trade-offs to explicit workload requirements.

2. **Question:** Why multi-account AWS?
   **Answer:** Separate environments/security/logging and reduce blast radius.

3. **Question:** What is origin access control?
   **Answer:** Restrict direct S3 origin access so only distribution path can retrieve content.

4. **Question:** What is Glue Catalog?
   **Answer:** Metadata catalog for data sources, schemas and tables.

5. **Question:** What is Lake Formation?
   **Answer:** AWS service managing fine-grained data lake permissions.

6. **Question:** What is Athena?
   **Answer:** Serverless query service for data in S3.

7. **Question:** What is Kinesis?
   **Answer:** Managed streaming data services.

8. **Question:** What is MSK?
   **Answer:** Managed Apache Kafka service.

9. **Question:** When use SQS?
   **Answer:** Decoupled queue with managed delivery/visibility and retry semantics.

10. **Question:** What is ECS?
   **Answer:** AWS container orchestration service.

11. **Question:** What is SageMaker endpoint?
   **Answer:** Managed hosted model inference endpoint.

12. **Question:** What is AWS quota?
   **Answer:** Service/account/region limit that may constrain architecture.

13. **Question:** Why test AZ failure?
   **Answer:** Validate remaining capacity, network and data path.

14. **Question:** What is CloudFront?
   **Answer:** AWS CDN/distribution service.

15. **Question:** What is Lakehouse?
   **Answer:** Architecture combining data lake storage with table/transaction metadata capabilities.

16. **Question:** Why include NAT in cost?
   **Answer:** Data transfer/processing through NAT can create material spend.

17. **Question:** What is KMS grant?
   **Answer:** Delegated permission to use a KMS key under scoped conditions.

18. **Question:** Why separate logs account?
   **Answer:** Protect centralized audit evidence.

19. **Question:** What is AWS Well-Architected review?
   **Answer:** Assessment against AWS design pillars and documented risks.

20. **Question:** Why not choose every managed service?
   **Answer:** Service fit, constraints, cost, operational needs and dependencies differ.

21. **Question:** What is cross-AZ data transfer?
   **Answer:** Network traffic between availability zones that may add latency/cost.

22. **Question:** What is service control policy?
   **Answer:** Organization-level maximum permissions guardrail.

23. **Question:** How evaluate service availability?
   **Answer:** Check region, AZ, quota, service SLA and failure dependency model.

24. **Question:** What is infrastructure as code?
   **Answer:** Declarative/versioned representation of cloud resources.

25. **Question:** What does reference architecture prove?
   **Answer:** Starting design pattern, not workload-specific correctness or tested capacity.

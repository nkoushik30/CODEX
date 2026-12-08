# AWS Architecture Case Studies assessment answer key

1. **Expected answer:** Applying AWS service choices and design trade-offs to explicit workload requirements.
2. **Expected answer:** Separate environments/security/logging and reduce blast radius.
3. **Expected answer:** Restrict direct S3 origin access so only distribution path can retrieve content.
4. **Expected answer:** Metadata catalog for data sources, schemas and tables.
5. **Expected answer:** AWS service managing fine-grained data lake permissions.
6. **Expected answer:** Serverless query service for data in S3.
7. **Expected answer:** Managed streaming data services.
8. **Expected answer:** Managed Apache Kafka service.
9. **Expected answer:** Decoupled queue with managed delivery/visibility and retry semantics.
10. **Expected answer:** AWS container orchestration service.
11. **Expected answer:** Managed hosted model inference endpoint.
12. **Expected answer:** Service/account/region limit that may constrain architecture.
13. **Expected answer:** Validate remaining capacity, network and data path.
14. **Expected answer:** AWS CDN/distribution service.
15. **Expected answer:** Architecture combining data lake storage with table/transaction metadata capabilities.
16. **Expected answer:** Data transfer/processing through NAT can create material spend.
17. **Expected answer:** Delegated permission to use a KMS key under scoped conditions.
18. **Expected answer:** Protect centralized audit evidence.
19. **Expected answer:** Assessment against AWS design pillars and documented risks.
20. **Expected answer:** Service fit, constraints, cost, operational needs and dependencies differ.
21. **Expected answer:** Network traffic between availability zones that may add latency/cost.
22. **Expected answer:** Organization-level maximum permissions guardrail.
23. **Expected answer:** Check region, AZ, quota, service SLA and failure dependency model.
24. **Expected answer:** Declarative/versioned representation of cloud resources.
25. **Expected answer:** Starting design pattern, not workload-specific correctness or tested capacity.
26. **Expected answer:** Use CloudFront/S3 private origin, DNS/TLS/WAF, cache invalidation, deployment provenance and multi-region availability assumptions.
27. **Expected answer:** Choose ALB/API, ECS/EKS/Lambda, relational store, queues, IAM boundaries, multi-AZ, idempotency and RTO/RPO.
28. **Expected answer:** Use private artifact/model store, GPU endpoint, autoscaling/quotas, feature ingestion, audit and cost controls.
29. **Expected answer:** Use S3 zones, Glue Catalog, Lake Formation/IAM, KMS, partition/evolution, Athena cost and lineage.
30. **Expected answer:** Select Kinesis/MSK/SQS based on order/replay/throughput, private networking, consumer scaling and DLQ.

# AWS Architecture Case Studies

AWS case studies require explicit workload scale, latency, availability, consistency, data sensitivity, recovery, operating skills and cost target. Map request/data flows and trust boundaries, then verify regional availability, quotas, service limits and current pricing. A reference design is not evidence that a specific workload will meet its SLO.

## Reusable system patterns

Static web uses CloudFront with private S3 origin access, DNS/TLS/WAF and carefully scoped caching. Transactional applications combine managed compute, multi-AZ database, asynchronous queues, idempotency and tested recovery. ML inference needs versioned model artifacts, endpoint capacity/quota, feature freshness, tenant isolation, audit and cost controls. Data lakes need S3 zone/layout, catalog, Lake Formation/IAM, KMS, schema evolution, partitioning and query-cost guardrails. Streaming choices among Kinesis, MSK and SQS differ in ordering, replay, throughput and operating model.

## Review method

Use multi-account governance and workload roles. Trace ingress/egress, public exposure, data/control plane and monitoring. Test AZ/region loss, quota/capacity and degraded dependencies. Include NAT, cross-AZ/region transfer, logs, backup, idle resources and support in cost. Document alternatives, residual risk and validation evidence in an ADR.

## References

- [AWS Architecture Center](https://aws.amazon.com/architecture/)
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [AWS reference architectures](https://aws.amazon.com/architecture/reference-architecture-diagrams/)
- [AWS Pricing Calculator](https://calculator.aws/)

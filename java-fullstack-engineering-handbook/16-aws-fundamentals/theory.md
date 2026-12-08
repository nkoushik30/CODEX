# AWS Fundamentals for Java Engineers

AWS architecture begins with workload requirements, shared-responsibility boundaries and an account/region strategy. Select managed services based on availability, security, latency, durability, operational effort and cost. Verify regional feature support, quotas and current pricing before launch.

## Identity, network and compute

IAM principals assume roles with least-privilege policies; prefer workload roles and short-lived credentials over static keys. Resource policies, identity policies, boundaries, SCPs and session policies intersect. Store secrets in a secret manager and encrypt data in transit/at rest. A VPC defines address space, subnets and routes; public/private is a routing property, not just a subnet name. Security groups are stateful instance/network interfaces controls; network ACLs are stateless subnet filters. Use private subnets for application/data tiers and controlled egress/endpoints. EC2 offers instance-level control and patch responsibility; containers and Lambda change the abstraction and scaling constraints. Multi-AZ improves availability within a region; multi-region adds replication, routing, consistency and recovery complexity.

## Storage and managed services

S3 is object storage with key-based access, lifecycle, versioning, encryption and consistency semantics; it is not a POSIX filesystem. RDS/Aurora manage relational database operations with engine-specific limits, backups and failover behavior. DynamoDB is key-value/document with partition-key design, access patterns, capacity and consistency tradeoffs. CloudWatch collects metrics/logs/alarms; CloudTrail records API activity. KMS key policies and grants require deliberate ownership and rotation. Use tags, budgets and cost allocation to manage spend.

## Reliability, security and cost

Design for AZ failure, capacity/quota limits, backups, restore testing, idempotency, throttling and dependency timeout. Define RTO/RPO and validate recovery with game days. Use AWS Well-Architected pillars as review prompts, not certification. Estimate request, storage, transfer, logging, NAT, idle resource and support costs; monitor actual bills. Apply policy-as-code and drift detection. No single service guarantees workload security or availability.

## References

- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [IAM best practices](https://docs.aws.amazon.com/IAM/latest/UserGuide/best-practices.html)
- [Amazon VPC](https://docs.aws.amazon.com/vpc/latest/userguide/what-is-amazon-vpc.html)
- [AWS pricing](https://aws.amazon.com/pricing/)

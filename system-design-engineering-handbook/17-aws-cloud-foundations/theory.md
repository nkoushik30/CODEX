# AWS Cloud Foundations

AWS architecture begins with account governance, identity and failure boundaries. Services offer different managed responsibility and control; selecting a managed service does not remove customer duties for data, configuration, access and recovery. Verify current service limits and regional availability for the target design.

## Organization, identity and network

Separate production, development, security/log archive and shared services accounts according to ownership and blast radius. Use Organizations/SCP guardrails, centralized audit and federated workforce access. Workloads assume scoped IAM roles with short-lived credentials; avoid shared long-lived keys. VPC design defines CIDR, public/private subnets across AZs, routing, endpoints, egress, DNS and flow logs. Restrict security groups and network ACLs deliberately.

## Data and compute

S3 controls include block public access, encryption, ownership, versioning/retention, lifecycle and least privilege. Choose compute among EC2, ECS, EKS, Lambda and SageMaker based on duration, accelerator/control needs, team operations and economics. Databases differ by query/access pattern and consistency. Design multi-AZ, backup, key policy, failover and client reconnect behavior.

## Operations and cost

Use CloudTrail for API audit and CloudWatch/managed telemetry for service health. Centralize protected logs with retention and redaction. Model data transfer, NAT, logging, idle capacity, storage and support, then use tags/budgets. Incident readiness includes credential isolation, evidence access and tested recovery.

## References

- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [AWS IAM best practices](https://docs.aws.amazon.com/IAM/latest/UserGuide/best-practices.html)
- [AWS Organizations](https://docs.aws.amazon.com/organizations/latest/userguide/orgs_introduction.html)
- [AWS VPC](https://docs.aws.amazon.com/vpc/latest/userguide/what-is-amazon-vpc.html)

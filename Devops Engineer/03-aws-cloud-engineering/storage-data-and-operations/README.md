# Storage, data and operations

**Priority:** P0 · **Goal:** select durable services and operate them with recovery, monitoring and cost controls.

S3 is object storage with bucket/object policies, versioning, lifecycle and multiple storage classes. Block public access by default, choose encryption and retention settings, and test recovery from deletion or overwrite. EBS provides block volumes for EC2; snapshots are point-in-time backups with lifecycle/cost implications. EFS is managed shared file storage. AWS Backup can centralize policies for supported resources; confirm coverage and restore behavior.

RDS/Aurora are managed relational databases; Multi-AZ improves availability but is not the same as a read replica or backup. DynamoDB is managed NoSQL with partition/access-pattern design. SQS queues messages; SNS fans out notifications; EventBridge routes events. Lambda runs event-driven code within service limits. CloudWatch handles metrics/logs/alarms, CloudTrail records account/API events, Config tracks configuration history, Budgets alerts on spend, and Cost Explorer supports analysis.

Backups are useful only if restore is tested. Define RPO/RTO, retention, encryption-key access, account/region separation and restore ownership. For every data service, identify durability, availability, consistency, throughput, recovery and deletion characteristics.

## References

S3 docs: <https://docs.aws.amazon.com/AmazonS3/latest/userguide/> · RDS docs: <https://docs.aws.amazon.com/AmazonRDS/latest/UserGuide/> · CloudWatch: <https://docs.aws.amazon.com/AmazonCloudWatch/latest/monitoring/WhatIsCloudWatch.html> · AWS pricing: <https://aws.amazon.com/pricing/>

# AWS Observability and Security

AWS operations need customer-facing health signals and protected account-wide security evidence. Use separate governance for telemetry integrity, access and retention. Managed findings are signals for investigation, not proof that every threat is detected or a finding is a confirmed incident.

## Observability

CloudWatch metrics/logs/alarms and traces support health analysis. Organize dashboards around user journey, RED/saturation, dependency and deployment. Alarm policies specify signal, window, missing data, owner, urgency and runbook. Monitor telemetry pipeline itself to detect gaps. VPC Flow Logs provide traffic metadata, not packet payload. Redact secrets/personal data and control log access/retention.

## Security services and audit

Use organization-wide CloudTrail to a separate protected log account, with validation, retention and restrictive write/delete. AWS Config tracks configuration and evaluates rules. GuardDuty detects suspicious patterns; Security Hub aggregates findings; Access Analyzer surfaces unintended external access. Assign finding owners, severity/SLA and exception expiry. Monitor IAM role assumptions, key/policy/trail changes, public exposure and patch/recovery posture.

## Response and cost

Incident plans include account isolation, credential revocation, evidence preservation, escalation and recovery. Test detections with authorized simulations. Cost anomaly/budget alerts need tagged ownership and review. Security exceptions require scoped reason, compensating control and expiry.

## References

- [CloudTrail](https://docs.aws.amazon.com/awscloudtrail/latest/userguide/cloudtrail-user-guide.html)
- [CloudWatch](https://docs.aws.amazon.com/AmazonCloudWatch/latest/monitoring/WhatIsCloudWatch.html)
- [AWS Security Hub](https://docs.aws.amazon.com/securityhub/latest/userguide/what-is-securityhub.html)
- [Amazon GuardDuty](https://docs.aws.amazon.com/guardduty/latest/ug/what-is-guardduty.html)

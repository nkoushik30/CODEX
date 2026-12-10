# AWS identity, organizations, policy and temporary credentials

Cloud authorization is evaluated across identity policies, resource policies, permission boundaries, organization controls, session context and service-specific rules. Effective access depends on the combination and explicit denies; avoid trying to infer a permission from one policy document in isolation. AWS STS issues temporary credentials for roles and federated identities. Temporary credentials reduce secret lifetime but still require narrow trust and permissions.

```mermaid
flowchart LR
  H[Human or workload identity] --> F[Federation / role assumption]
  F --> T[Temporary session credentials]
  T --> P[Identity policy + boundaries + org controls]
  P --> R[Resource policy and service evaluation]
  R --> D[Allow or explicit deny]
  D --> L[Cloud audit event]
```

Separate workload accounts from security and log archive accounts. Use organization guardrails carefully: they cap member-account permissions but do not grant permissions. Review role trust policies, session duration, external principals, access analyzer findings and CloudTrail evidence. Avoid long-lived user keys for workloads. Protect emergency access and test recovery.

## S3 design example

Block public access at account and bucket levels where suitable; use least-privilege bucket policies, encryption, versioning and independent backups; log access centrally; and review data classification and retention. Encryption does not protect data from an identity already authorized to read it.

## Practice

Review a fictional policy offline. Identify wildcard actions/resources, conditions, trust relationships and possible escalation paths. Propose a narrowly scoped replacement and explain which legitimate workflows require validation. Do not deploy it.

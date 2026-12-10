# Security Architecture Guide

Architecture is a set of explicit trust and failure decisions. Start with business outcomes, data classification, users, workload identities, dependencies, recovery objectives and applicable obligations. For each design, record assumptions, trade-offs, owners and evidence.

## Reference patterns

### Web application

```mermaid
flowchart LR
  U[Users] --> E[Edge DDoS / WAF]
  E --> P[Reverse proxy]
  P --> A[Application tier]
  A --> D[(Private database)]
  A --> S[Secrets manager]
  A --> L[Central logs]
  I[Identity provider + MFA] --> A
```

Keep data stores private, authorize every operation server-side, use short-lived workload identity, minimize exposed data, protect backups independently and send auditable events centrally.

### Multi-account cloud

```mermaid
flowchart TB
  O[Organization policy / identity] --> S[Security account]
  O --> L[Log archive account]
  O --> W[Workload accounts]
  W --> N[Private network segments]
  W --> A[Application roles]
  A --> K[Managed keys and secrets]
  S --> M[Central monitoring and response]
  W --> L
```

Separate security administration, logging and workloads. Apply organization guardrails, federation, centralized audit, encryption, backup isolation and tested incident access.

### Microservices

Use authenticated service identity, explicit authorization, bounded request/resource limits, schema validation, private service discovery, mTLS where justified, centralized tracing with sensitive-field filtering, and independent secret rotation. Avoid assuming that internal network location implies trust.

### Financial applications

Separate duties for code, deployment, payment approval and key administration; use idempotent transactions, audit trails, fraud monitoring, strong customer authentication appropriate to jurisdiction and tested reconciliation. Have legal/compliance owners validate controls.

### Kubernetes

Use signed/pinned images, non-root pods, dropped capabilities, read-only filesystems, resource bounds, narrow RBAC, network policies, restricted admission, encrypted secrets, protected control-plane access and audit collection.

### Serverless

Give each function a narrow role, validate event sources, limit concurrency and egress, protect secrets, monitor invocation and data access, pin dependencies and test failure behavior.

## Architecture review worksheet

- Business objective, owner and service criticality
- Data types, residency and retention requirements
- Actors and human/workload identities
- Trust boundaries and data flows
- Threat scenarios and abuse cases
- Preventive/detective/recovery controls with evidence
- Availability, RTO/RPO, fail-safe behavior and operational owners
- Third parties, software provenance and exit plan
- Residual risk, assumptions, decision owner and review date

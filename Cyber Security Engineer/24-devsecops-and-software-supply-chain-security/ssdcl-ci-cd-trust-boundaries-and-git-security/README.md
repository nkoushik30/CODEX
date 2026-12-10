# CI/CD trust boundaries and Git security

A pipeline is a privileged system: it reads source, resolves dependencies, builds artifacts and may deploy to production. Each stage creates a trust boundary between contributor identity, runner, dependency registry, artifact store and deployment environment. A compromised workflow, dependency or runner can turn build authority into production access.

Protect source with reviewed changes, branch rules, short-lived federated identities, isolated or ephemeral runners, scoped secrets, protected environments and audit trails. Do not expose deployment credentials to untrusted pull requests. Pin third-party actions or dependencies to reviewed immutable versions when supported and track updates.

```mermaid
flowchart LR
  G[Reviewed source] --> B[Isolated build runner]
  D[Verified dependencies] --> B
  B --> T[Tests and security checks]
  T --> S[Signed artifact + provenance]
  S --> A[Policy-gated deployment]
  A --> M[Runtime monitoring]
```

SAST, SCA, DAST, IaC and image scanners provide different coverage. A “green” pipeline does not prove absence of vulnerabilities. SBOMs describe components; signatures verify integrity relative to a trusted key; provenance describes build origin. SLSA levels describe build integrity practices and must be interpreted against current specification.

## Exercise

Threat-model a fictional pipeline with a long-lived cloud key. Replace the identity design with short-lived workload federation, scope deployment permissions, define approval gates and state how artifact provenance will be checked.

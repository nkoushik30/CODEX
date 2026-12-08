# System Design Step 9: Address Security

Security is a system property involving assets, actors, trust boundaries, abuse cases, controls and operations. Start with data classification and threat model; apply defense in depth, least privilege and fail-safe defaults. Authentication alone does not authorize every action.

## Threat modeling

Map data flows, entry points, identities, stores, external services and trust boundaries. Use STRIDE or abuse-case analysis to identify spoofing, tampering, repudiation, information disclosure, denial of service and elevation of privilege. Rank threats by impact/likelihood/exposure, name owner and validation. Include insider, supply-chain, misconfiguration, account takeover and tenant escape. Security controls need measurable requirements and test evidence.

## Identity, data and application controls

Use strong authentication, workload identity, short-lived credentials, MFA/admin controls and authorization checks scoped to tenant/resource/action. Enforce policy at server side. Encrypt in transit and at rest with key ownership/rotation/recovery. Store secrets in a secret manager; never log tokens or sensitive payloads. Validate input/schema/size; encode output for context; parameterize queries; protect CSRF/SSRF, injection, deserialization and file upload. Apply rate limits, quotas, bot/abuse controls and secure defaults. Keep dependency/build provenance, patch process, SBOM and artifact verification.

## Operations and resilience

Audit sensitive actions, alert on suspicious access and retain evidence with privacy safeguards. Define incident containment, key rotation, breach response, backup integrity and recovery. Minimize data collection/retention; deletion covers replicas, logs, caches and derived stores within legal constraints. Test authorization boundaries, cross-tenant access, dependency compromise and fail-closed behavior. Security reviews are continuous; compliance frameworks do not guarantee secure system.

## References

- [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/)
- [NIST Secure Software Development Framework](https://csrc.nist.gov/pubs/sp/800/218/final)
- [STRIDE threat modeling](https://learn.microsoft.com/en-us/azure/security/develop/threat-modeling-tool-threats)

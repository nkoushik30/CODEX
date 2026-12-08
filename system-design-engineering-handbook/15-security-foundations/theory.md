# Security Foundations

Security architecture begins with assets, actors, trust boundaries and abuse cases. Controls should reduce concrete threats and have owners and evidence. A threat model is a living design artifact, not a one-time compliance checkbox.

## Model and prioritize threats

Inventory sensitive data, identities, credentials, administrative control planes, availability and audit evidence. Map external inputs, service-to-service flows, storage and third parties. STRIDE is a useful prompt: spoofing, tampering, repudiation, information disclosure, denial of service and elevation of privilege. Rank threats by plausible impact and likelihood; connect each to preventive, detective and recovery controls and define how to test them.

## Identity, data and application controls

Separate authentication from authorization. Enforce object-level and tenant-level permission at the data access boundary using trusted identity, not caller-supplied tenant identifiers. Prefer short-lived scoped workload identity to static secrets; use strong admin authentication, just-in-time elevation and immutable audit. Encrypt data in transit and at rest with managed keys, least-privilege key access, rotation and tested recovery. Encryption does not replace authorization.

Validate input and output, parameterize queries, constrain uploads and bound resource use. SSRF defenses combine destination allowlists, DNS/IP checks, redirect handling and network egress restriction, including cloud metadata protection. Apply dependency and artifact verification, SBOM and provenance controls. Incident plans cover containment, credential revocation, evidence preservation, notification and recovery.

## References

- [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/)
- [OWASP Cheat Sheet Series](https://cheatsheetseries.owasp.org/)
- [NIST SP 800-207 Zero Trust Architecture](https://csrc.nist.gov/pubs/sp/800/207/final)
- [SLSA framework](https://slsa.dev/)

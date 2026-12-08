# Security Architecture Case Studies

Security case studies apply threat modeling to concrete architecture rather than listing generic controls. State system scope, data classes, actors, interfaces, trust boundaries, deployment and operational constraints. Trace each abuse path to a control, owner, verification and residual risk.

## Case method

1. Establish assets, identity, data flow, third parties and privileged paths.
2. Identify trust boundaries and abuse cases, including tenant access, replay, SSRF, secret/build compromise and denial of service.
3. Rank by impact, likelihood and exposure; separate hard requirements from assumptions.
4. Select preventive, detective and recovery controls at appropriate boundaries.
5. Define repeatable acceptance tests for allowed and denied behavior, logging, alerting and recovery.
6. Record residual risk, ownership, alternatives and revisit triggers.

## Reusable cases

For multi-tenant SaaS, enforce object/tenant authorization across APIs, caches, exports and derived indexes. For payments and webhooks, validate issuer/signature/time, deduplicate side effects and reconcile external state. For cloud workload, isolate deploy/runtime identities, accounts, network, keys and audit. For document processing, sandbox parsers, restrict egress and preserve ACL/deletion through every copy. For supply chain, protect build identity/signing, provenance, artifact promotion and incident quarantine. In every case, a design argument is not evidence of deployed control; verify in code, configuration and exercises.

## References

- [OWASP Application Security Verification Standard](https://owasp.org/www-project-application-security-verification-standard/)
- [NIST Cybersecurity Framework 2.0](https://www.nist.gov/cyberframework)
- [NIST Secure Software Development Framework](https://csrc.nist.gov/projects/ssdf)
- [Cloud Security Alliance Cloud Controls Matrix](https://cloudsecurityalliance.org/research/cloud-controls-matrix)

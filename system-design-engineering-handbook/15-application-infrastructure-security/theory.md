# Application and Infrastructure Security

Security must cover application paths, cloud control planes, build pipelines, runtime and operations. Every control should map to an attack path and have a test or evidence source. A clean scanner report is not proof of security; combine automated checks with threat modeling and review.

## Application controls

Validate type, size and semantics at every trust boundary. Use parameterized queries, context-aware output encoding, CSRF defenses, secure session handling, object-level authorization and safe file upload/processing. Bound parsing and decompression resources. Protect APIs with rate limits and identity-aware quotas. Avoid secrets in URLs, client bundles, logs and errors.

## Infrastructure and supply chain

Use least-privilege cloud roles separated by deploy/runtime purpose. Prefer short-lived federated credentials. Restrict network ingress/egress, protect metadata credentials and isolate untrusted build jobs. Pin and verify dependencies and artifacts; retain SBOM and provenance. Use minimal container images, nonroot users, read-only filesystems, dropped capabilities, resource limits and restricted mounts. Protect CI/CD configuration and approval boundaries.

## Detection and response

Centralize protected audit events and configuration drift signals. Triage vulnerabilities by exploitability/exposure/impact; assign owners, patch deadlines and compensating controls. Respond to secret/build compromise with revocation, impact search, artifact quarantine and verified redeployment. Keep incident evidence and test recovery paths.

## References

- [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/)
- [CIS Benchmarks](https://www.cisecurity.org/cis-benchmarks)
- [SLSA supply-chain levels](https://slsa.dev/spec/v1.0/levels)
- [NIST SSDF](https://csrc.nist.gov/projects/ssdf)

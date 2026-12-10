# Phase 10 — DevSecOps and cloud security

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-10--devsecops) for threat modeling, scanning, SBOMs, signing, secrets and response.

Security belongs throughout design, build, deployment and operation. Threat modeling identifies assets, trust boundaries, abuse cases and mitigations before implementation. Least privilege, encryption, patching and auditability reduce exposure; no single scanner proves a system secure.

## Supply chain and policy

SAST analyzes source patterns; DAST probes a running service; SCA identifies dependency risks; secret scanners detect accidental credential commits; image scanners find known OS/package vulnerabilities. Establish severity and exception processes so findings are triaged and fixed. Generate an SBOM, sign artifacts with a managed key/workload identity, and verify provenance at deploy time where the platform supports it. SLSA describes supply-chain assurance levels; adopt controls proportionate to risk.

Trivy and Checkov are examples of scanners. OPA/Gatekeeper and Kyverno enforce policy in Kubernetes. Falco can detect runtime events. AWS GuardDuty analyzes threat signals; Inspector assesses supported workloads; Security Hub aggregates findings; WAF filters web requests; Shield provides DDoS protection. CloudTrail and Config support audit/configuration history. Confirm service support and regional availability.

Secrets belong in a managed secret store or workload identity flow, with rotation and access auditing. KMS key policy and grants are part of encryption design. A pipeline should not expose secrets to untrusted pull-request code.

## Practical assessment

Build a pipeline that runs tests, dependency and secret scans, image scan and IaC policy checks. Seed only fake vulnerable inputs, prove the pipeline blocks release, and document a reviewed exception path. Security labs must be isolated and authorized.

## References

OWASP: <https://owasp.org/> · CIS Benchmarks: <https://www.cisecurity.org/cis-benchmarks> · SLSA: <https://slsa.dev/> · AWS Security Hub: <https://docs.aws.amazon.com/securityhub/latest/userguide/>

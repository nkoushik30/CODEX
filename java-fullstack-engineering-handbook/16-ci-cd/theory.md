# CI/CD for Java Applications

Continuous integration validates each change through repeatable build and test jobs; continuous delivery keeps deployable artifacts ready for controlled release. Pipelines are production systems: protect credentials, pin tools, isolate untrusted pull requests, record provenance and make failure visible.

## Pipeline stages

A typical Java path checks formatting/static analysis, compiles, runs unit tests, integration tests, dependency/license/security scans, packages JAR/image, generates SBOM and provenance, signs when required, publishes immutable artifact, then deploys through environments. Reuse the exact artifact across stages; rebuilding per environment breaks evidence identity. Cache dependencies safely without trusting untrusted cache writes. Pin JDK, Maven/Gradle, plugins, base image and actions by version/digest. Use reproducible builds where feasible and retain logs/results with defined access and duration.

## Testing and promotion

Fast deterministic tests gate early; integration/contract tests exercise boundaries; broader end-to-end and load/security checks run by risk. Test isolation, seed, clock, network and databases should be explicit. Promote an artifact through staging and production with health checks, approval policy, progressive rollout/canary, rollback trigger and database compatibility plan. Blue/green shifts traffic between environments; canary limits exposure while representative signals are monitored. Feature flags decouple deploy and release but need ownership and expiry.

## Security and operations

Use short-lived scoped credentials/OIDC, secret manager, least privilege, protected branches and artifact registry access controls. Never execute untrusted fork code with privileged secrets. Separate build identity and deploy identity. Scan and remediate with policy, not unreviewed automatic upgrades. Track lead time, deployment frequency, change failure rate, recovery time, pipeline duration and flaky tests. A green pipeline does not prove production safety; define runbooks, observability, rollback and post-deploy checks.

## References

- [GitHub Actions security hardening](https://docs.github.com/en/actions/security-for-github-actions/security-guides/security-hardening-for-github-actions)
- [Maven lifecycle](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html)
- [DORA metrics](https://dora.dev/guides/dora-metrics/)

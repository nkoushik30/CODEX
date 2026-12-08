# Deployment Reliability

A reliable deployment limits blast radius, detects user impact quickly and offers a tested recovery path. Process health is only one signal: model quality, data/schema compatibility, latency, saturation and safety can regress while a service remains alive.

## Progressive delivery

Bind release to immutable artifact digest, configuration, dependencies, approval and provenance. Use staged promotion such as shadow, canary and wider rollout with explicit cohorts and observation windows. Guardrails should compare user SLIs, task quality/safety, latency and resource cost with enough representative samples. Stop automatically on unsafe change and route back to known-good version.

## Compatibility and rollback

Rolling releases overlap old and new application versions. Use additive, backward-compatible API/data changes. Database changes follow expand/migrate/contract; delay destructive cleanup until old consumers are gone and rollback window closes. Identify which changes are reversible versus require forward repair. Feature flags need owners and expiry. Ensure old/new replicas fit capacity and startup/cold-load demand.

## Operational controls

Separate liveness, readiness and synthetic end-to-end checks. Verify canary after deployment and monitor with release markers. Test failed gates, traffic shift, rollback, data migration and recovery in staging. Track change failure rate, rollback frequency and time to restore; use incident learning to improve pipeline and architecture.

## References

- [Google SRE: Release Engineering](https://sre.google/sre-book/release-engineering/)
- [AWS Well-Architected Operational Excellence](https://docs.aws.amazon.com/wellarchitected/latest/operational-excellence-pillar/welcome.html)
- [Martin Fowler: BlueGreenDeployment](https://martinfowler.com/bliki/BlueGreenDeployment.html)
- [Kubernetes probes](https://kubernetes.io/docs/concepts/configuration/liveness-readiness-startup-probes/)

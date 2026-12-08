# Resilience, disaster recovery and controlled failure

Reliability starts with identifying which operations require durability or correctness under failure. A backup is evidence only after a selective and full restore validates its contents, encryption material, dependencies and recovery time. RPO asks how much accepted state can be lost. RTO asks how long restoration can take. A warm standby reduces time by keeping more resources ready but adds cost, ongoing patching and state consistency questions. Active-active topology must settle write ownership, network partition and replay before admission. A standby that shares DNS, identity or storage failure remains correlated at that boundary.

Use rolling delivery, canary or blue/green according to the application's compatibility constraints. Rollback can restore code while leaving evolved schema or externally visible state. Use expand, migrate and contract, and match deploy health to actual traffic behavior. Chaos engineering states a hypothesis about steady behavior, controls scope, defines abort conditions and observes the result. Begin with a local fault or a replay. A destructive exercise without known recovery is not suitable for verifying a real service promise.

## Interview and revision

Explain what must be true before traffic can move to a restored replica, particularly when an old writer might still be up.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Kubernetes deployments](https://raw.githubusercontent.com/kubernetes/website/main/content/en/docs/concepts/workloads/controllers/deployment.md)
- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)

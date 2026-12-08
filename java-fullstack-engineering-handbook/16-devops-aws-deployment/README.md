# Delivery, containers and AWS for a Java application

Build one artifact and promote that tested artifact. A multi-stage container image can compile in a build stage and copy only the runtime artifact into a smaller final stage. Run as a non-root user, exclude development files and inject secrets at runtime. Layer caches accelerate builds. Pin meaningful versions or digests and rebuild when security patches require it. Compose is useful for local infrastructure, while production readiness needs a separately defined security, durability and network model.

Use CI to compile, test and package on a clean JDK/toolchain, report failures and publish artifacts only after policy gates pass. On AWS, a small container service can use ALB, ECS, private workload identity and RDS with governed network paths. Route logs and observability signals with consistent service metadata. A rolling deploy needs compatibility and probes, plus verification of a rollback target and data migration. Test low-cost locally before provisioning. Review prices, grants, quotas and deletion in the target region.

## Interview and revision

Distinguish an image passing startup from deployment meeting recovery, traffic and reliability requirements.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Docker multi-stage builds](https://raw.githubusercontent.com/docker/docs/main/content/manuals/build/building/multi-stage.md)
- [Kubernetes deployments](https://raw.githubusercontent.com/kubernetes/website/main/content/en/docs/concepts/workloads/controllers/deployment.md)
- [OpenTelemetry signal overview](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/overview.md)

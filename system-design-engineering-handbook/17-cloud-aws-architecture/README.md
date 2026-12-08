# Cloud architecture and AWS design

Choose managed resources based on workload and failure obligations. A typical AWS service can place public ingress in an Application Load Balancer, app compute in private subnets in multiple Availability Zones and relational state in a restricted database subnet group. Security groups enforce allowed paths. IAM roles give workload identity. Route 53 and CloudFront can front public routes where caching and origin security fit. S3 can hold durable objects or logs with explicit access, encryption, lifecycle and region settings. Managed deployment still needs subnet exhaustion planning, maintenance, backups and failure evidence.

Choose EC2 when OS control matters, ECS when running a container service with simpler cluster administration, EKS when Kubernetes compatibility justifies its operational model, and Lambda when event-driven execution and runtime limits fit. An RDS or Aurora design depends on engine choice, HA requirements, read behavior and failover. Estimation must include compute, database, traffic, monitoring, NAT or endpoints, backups and retained resources. Compare on the intended region and current prices before provisioning.

## Interview and revision

Explain why distributing app tasks across AZs does not make a single constrained data dependency highly available.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Docker multi-stage builds](https://raw.githubusercontent.com/docker/docs/main/content/manuals/build/building/multi-stage.md)
- [Kubernetes deployments](https://raw.githubusercontent.com/kubernetes/website/main/content/en/docs/concepts/workloads/controllers/deployment.md)
- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)

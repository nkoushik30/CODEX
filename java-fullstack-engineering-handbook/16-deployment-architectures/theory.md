# Deployment Architectures for Java Services

Deployment architecture places software, data and traffic across processes, hosts, zones, regions and edge locations. Derive it from availability, latency, security, compliance, scale, release and recovery objectives. Name the trust boundaries, failure domains and operational owners.

## Compute and topology choices

A process on a VM gives host/runtime control and patch responsibility. Containers package app dependencies while sharing kernel; orchestrators add scheduling, health, rollout and capacity control. Serverless functions/managed runtimes reduce host management but impose runtime, concurrency, cold-start, quota and state constraints. A modular monolith can deploy simply; microservices add independent release boundaries with network/data complexity. Single AZ, multi-AZ, active-passive and active-active multi-region designs differ in cost, failover time, consistency and write conflict handling. Edge/CDN reduces latency and origin load but caching raises invalidation/privacy concerns.

## Release and migration patterns

Rolling update replaces instances gradually but must keep old/new versions compatible and preserve capacity. Blue/green shifts traffic between separate environments, requiring data/schema compatibility and duplicate background-job control. Canary exposes a small cohort and compares error, latency, saturation and business outcome over an adequate window. Shadow traffic must suppress side effects and protect PII. Feature flags separate deploy from exposure, but require ownership, default policy and removal date. Database expand/contract keeps both versions safe during migration.

## Reliability, security, operations

Define health, startup/readiness, graceful shutdown, drain, autoscaling, resource requests/limits, disruption budgets, AZ topology, backup/restore, secrets, TLS, identities, network policy, logging and monitoring. Specify how stateful dependencies recover and how traffic is routed during partial outage. Capacity and cost models include replicas, idle green capacity, data transfer, logs, NAT/egress, backups and control plane. Rehearse failover and rollback; test application behavior under the topology rather than assuming platform primitives guarantee it.

## References

- [AWS deployment options](https://docs.aws.amazon.com/whitepapers/latest/aws-overview/deployment-options.html)
- [Kubernetes deployments](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/)
- [AWS Well-Architected Reliability Pillar](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html)

# Phase 7 — Container orchestration

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-7--container-orchestration) for Kubernetes ports, Services, EndpointSlices, policies and EKS/ECS troubleshooting.

Kubernetes reconciles declared workload objects toward observed state. The API server validates and stores desired objects in etcd; scheduler places Pods; controllers reconcile; kubelets coordinate containers on nodes. An orchestrator adds availability and scheduling mechanisms, but applications still need sensible probes, resource requests, security controls and recovery behavior.

## Core objects and operations

Deployments manage stateless ReplicaSets; StatefulSets preserve stable identity; DaemonSets place node agents; Jobs/CronJobs run finite tasks. Services provide stable discovery; Ingress or Gateway API routes external HTTP traffic through an implementation. ConfigMaps and Secrets provide configuration references but Kubernetes Secrets are not automatically secret from every cluster reader; enable encryption/access controls and avoid committing values.

Set requests/limits, startup/readiness/liveness probes, RBAC, service accounts, network policies, Pod Security Standards and disruption budgets. PersistentVolumeClaims request storage through a StorageClass/CSI driver. Autoscaling requires metrics and realistic capacity. Upgrade control plane, nodes and add-ons with compatibility and recovery plans.

Helm packages templated resources; Kustomize composes overlays. EKS provides managed Kubernetes control plane with customer responsibilities for identity, add-ons, nodes, workload security and cost. ECS offers AWS-native task/service orchestration; Fargate abstracts server management with pricing and feature trade-offs. Compare EKS/ECS/Fargate against operational requirements.

## Local lab

Use kind or minikube to deploy a sample, inspect events/logs, break a readiness probe, and diagnose scheduling or service routing. Do not create a managed cluster as a beginner prerequisite; it can incur ongoing charges.

## References

Kubernetes: <https://kubernetes.io/docs/> · EKS: <https://docs.aws.amazon.com/eks/latest/userguide/> · ECS: <https://docs.aws.amazon.com/AmazonECS/latest/developerguide/>

## Networking deep dive

[Pod/Service ports, CNI, EndpointSlices and NetworkPolicy](../01-engineering-foundations/networking/chapters/07-cloud-container-network-paths.md) · [Port reference](../01-engineering-foundations/networking/chapters/05-computer-network-ports.md).

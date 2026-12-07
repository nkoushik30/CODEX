# Roadmap and dependency order

The roadmap moves from host and network fundamentals to delivery systems and production ownership. P0 topics are the entry-level foundation; P1 builds breadth; P2 is advanced engineering; P3 is specialized.

## Dependency map

```mermaid
flowchart TD
  F[1 Foundations] --> A[2 Application fundamentals]
  F --> W[3 AWS engineering]
  A --> C[4 Containers]
  W --> C
  A --> D[5 CI/CD]
  F --> I[6 IaC and configuration]
  W --> I
  C --> K[7 Orchestration]
  I --> K
  D --> G[8 GitOps and deployment]
  K --> G
  W --> O[9 Observability]
  K --> O
  D --> S[10 DevSecOps]
  I --> S
  O --> R[11 SRE and production engineering]
  S --> R
  W --> P[12 Advanced cloud/platform]
  R --> P
  G --> X[13 Capstones]
  R --> X
  X --> J[14 Interview and career]
```

## Phase inventory

| Phase | Core modules | Target evidence | Priority |
|---|---|---|---|
| 1 Engineering foundations | Linux, networking, Git/GitHub, Bash, Python, YAML/JSON | Diagnose a Linux service, explain a request path, automate a repeatable task | P0 |
| 2 Application fundamentals | SDLC, APIs, build tools, web servers, databases, distributed systems | Build/test/package a small service and explain configuration and health | P0 |
| 3 AWS engineering | IAM, EC2, VPC, S3, databases, messaging, serverless, operations and cost | Deploy a least-privilege, observable, multi-AZ service and clean it up | P0 |
| 4 Containers | Images, Dockerfiles, Compose, networking, storage, ECR and image security | Build a small non-root image and run it with health/resource constraints | P0 |
| 5 CI/CD | GitHub Actions, Jenkins concepts, testing, artifacts, deployment patterns | Pipeline with tests, immutable artifact, OIDC option, gated rollout and rollback | P0 |
| 6 IaC and configuration | Terraform, CloudFormation/CDK, Ansible, Packer/Image Builder | Review a plan, separate state safely, detect drift, provision and destroy lab | P0 |
| 7 Orchestration | Kubernetes, Helm/Kustomize, EKS, ECS/Fargate | Deploy, observe, scale and troubleshoot workloads in local Kubernetes | P1 |
| 8 GitOps | Argo CD/Flux, promotion, rollout strategies, secrets | Reconcile a Git-managed deployment and recover from drift | P1 |
| 9 Observability | Metrics, logs, traces, CloudWatch, Prometheus/Grafana, OpenTelemetry | Define a useful SLI and alert, then trace a failure to a cause | P0 |
| 10 DevSecOps | IAM, threat modeling, scanning, SBOM, signing, policy, response | Add security checks and prove secrets and vulnerable images are blocked | P0 |
| 11 SRE | SLOs, incidents, capacity, resilience, backup/DR, change | Write an operational runbook and conduct a blameless incident review | P0 |
| 12 Advanced cloud/platform | Multi-account, networking, serverless, governance, platform APIs | Design a secure platform with explicit failure/cost trade-offs | P1/P2 |
| 13 Capstones | AWS service platform, GitOps Kubernetes, secure CI/CD | Reproducible repository, architecture, tests, operations, teardown | P0 |
| 14 Interview/career | System design, troubleshooting, behavioral, portfolio | Explain trade-offs and demonstrate evidence from projects | P0 |

## Priority definitions

- **P0**: Essential for entry-level AWS DevOps employment.
- **P1**: Strong professional capability after the core.
- **P2**: Intermediate or advanced design and operations.
- **P3**: Optional specialization based on role and organization.

### Minimum job-ready scope

Linux processes, files, permissions and logs; TCP/IP, DNS and HTTP basics; Git collaboration; Bash or Python automation; AWS IAM, VPC, EC2, S3, CloudWatch and billing awareness; containers; one CI/CD system; Terraform fundamentals; security hygiene; incident communication and troubleshooting. Demonstrate these in a documented, reproducible project rather than claiming tool familiarity alone.

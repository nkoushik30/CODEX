# Phase 13 — Capstone projects

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-13--capstone-projects) for project scopes, review gates, architecture, security, operations, cost and teardown requirements.

Each capstone should include source, reproducible build, tests, architecture diagram, IaC or local setup, security model, observability, cost assumptions, failure exercise, rollback and cleanup. Never publish credentials, live account identifiers, customer data or unreviewed public endpoints.

## Capstone A — Secure web service delivery

Build a small API and container image. Add unit/integration tests, dependency/secret/image scanning, SBOM generation, versioned artifact publication and a deploy workflow. Prefer OIDC for AWS access. Demonstrate a failed quality gate and rollback to a prior immutable artifact.

## Capstone B — AWS application platform

Design a VPC, private workload tier, managed data service, IAM roles, encryption, logging and backups. Provide Terraform or CloudFormation with separated environments and reviewed plans/change sets. Document the AWS region and current pricing check, permissions, ongoing charges, cleanup order and deletion verification. Keep the default exercise diagram-only until cost and access are reviewed.

## Capstone C — Kubernetes GitOps operations

Run locally on kind/minikube. Use Helm/Kustomize and Argo CD or Flux to manage an application. Add resource controls, probes, RBAC, network policy, metrics and alerts. Simulate drift, rollout failure and dependency outage, then demonstrate recovery and secret handling.

## Evaluation rubric

| Area | Evidence |
|---|---|
| Reproducibility | Fresh setup instructions, pinned tools, automated checks |
| Security | Least privilege, no committed secrets, scan results and threat notes |
| Reliability | SLO/health behavior, backup/recovery and rollback |
| Operations | Useful logs/metrics, runbooks, ownership and failure exercise |
| Cost | Assumptions, pricing verification date, teardown and deletion proof |
| Communication | Diagram, trade-offs, known limits and demo narrative |

## References

AWS Well-Architected: <https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html> · GitHub Actions security: <https://docs.github.com/actions/security-for-github-actions/security-guides/security-hardening-for-github-actions>

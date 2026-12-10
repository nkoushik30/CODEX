# AWS DevOps Engineering Handbook

A practical, staged learning repository for building, operating, securing, and improving AWS-hosted systems. It is designed for a learner with basic programming knowledge and treats demonstrated implementation and troubleshooting as the measure of progress.

## Start here

1. Read [Prerequisites](PREREQUISITES.md) and choose a local lab setup.
2. Follow [Roadmap](ROADMAP.md) in dependency order.
3. Choose a pace in [Study plan](STUDY-PLAN.md).
4. Record evidence in [Progress tracker](PROGRESS-TRACKER.md) and [Skill matrix](SKILL-MATRIX.md).
5. Use the phase guides and labs for hands-on practice. Do not create AWS resources until you understand their cost and cleanup.

## Curriculum

| Phase | Focus | Priority |
|---|---|---|
| 1 | Linux, networking, Git, Bash/Python, data formats | P0 |
| 2 | Application and system fundamentals | P0 |
| 3 | AWS cloud engineering | P0 |
| 4 | Containers and Docker | P0 |
| 5 | CI/CD | P0 |
| 6 | Terraform, CloudFormation, Ansible, image automation | P0 |
| 7 | Kubernetes, Helm, EKS and ECS | P1 |
| 8 | GitOps and progressive delivery | P1 |
| 9 | Observability | P0 |
| 10 | DevSecOps | P0 |
| 11 | SRE and production engineering | P0 |
| 12 | Advanced cloud and platform engineering | P1/P2 |
| 13 | Portfolio capstones | P0 |
| 14 | Interviews and career preparation | P0 |

## Repository status

This is an evolving handbook. Phase 1 has dedicated learning guides for Linux, networking, Git/GitHub, and scripting/configuration. Other phases are represented in the roadmap and generation manifest and need full topic-level guides, labs, solutions, and verified references. See [GENERATION-MANIFEST.md](GENERATION-MANIFEST.md) for exact state; do not infer completeness from the roadmap alone.

## Learning principles

- Prefer local and free labs first; AWS services can incur charges even when idle.
- Use temporary credentials, least privilege, and isolated accounts for cloud exercises.
- Keep secrets out of source control. Never paste credentials into issues, logs, or examples.
- Every lab should include a success check, failure exercise, and cleanup step.
- Pin tool versions for reproducible projects and check official release/support pages before installing.
- Treat examples as learning configurations, not production approvals.

## Contents

- [Detailed topic guides and examples](DETAILED-GUIDES.md)

- [Roadmap](ROADMAP.md) · [Study plans](STUDY-PLAN.md) · [Prerequisites](PREREQUISITES.md)
- [Skill matrix](SKILL-MATRIX.md) · [Progress tracker](PROGRESS-TRACKER.md)
- [Glossary](GLOSSARY.md) · [References](RESOURCES.md) · [Contributing](CONTRIBUTING.md)
- [Phase 1: Engineering foundations](01-engineering-foundations/README.md)
- [Phase 2: Application and system fundamentals](02-application-fundamentals/README.md)
- [Phase 3: AWS cloud engineering](03-aws-cloud-engineering/README.md)
- [Phase 4: Containerization](04-containerization/README.md)
- [Phase 5: CI/CD](05-ci-cd/README.md)
- [Phase 6: Infrastructure as Code](06-infrastructure-as-code/README.md)
- [Phase 7: Container orchestration](07-container-orchestration/README.md)
- [Phase 8: GitOps and deployment](08-gitops-and-deployment/README.md)
- [Phase 9: Monitoring and observability](09-monitoring-observability/README.md)
- [Phase 10: DevSecOps](10-devsecops/README.md)
- [Phase 11: SRE and production engineering](11-sre-production-engineering/README.md)
- [Phase 12: Advanced cloud and platform](12-advanced-cloud-platform/README.md)
- [Phase 13: Capstone projects](13-capstone-projects/README.md)
- [Phase 14: Interview preparation](14-interview-preparation/README.md)

Detailed generation progress: [CONTENT-GENERATION-STATUS.md](CONTENT-GENERATION-STATUS.md).

## Computer networking and ports

The [networking module](01-engineering-foundations/networking/README.md) now includes a dedicated [computer network port reference](01-engineering-foundations/networking/chapters/05-computer-network-ports.md), expanded link/IPv6/transport fundamentals, Docker/Kubernetes/AWS path examples and a local lab with separate answers. The [coverage review](01-engineering-foundations/networking/NETWORKING-COVERAGE.md) distinguishes existing coverage, new additions and advanced topics still taught only at an introductory level. This networking update does not mark other incomplete handbook phases complete.

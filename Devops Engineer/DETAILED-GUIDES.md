# Detailed AWS DevOps engineering guides

This file fills the depth gap identified by reviewing the AWS DevOps master prompt against the repository. Each phase below follows the required learning shape: purpose, prerequisites, theory, internal flow, commands/configuration, a concrete example, AWS integration, alternatives, production practices, mistakes, troubleshooting, practical tasks, scenarios, interview prompts and revision notes. The phase folders remain the navigation home; this companion is linked from every phase README so the explanations are easy to find.

The examples are deliberately safe and use placeholders. Replace account IDs, domains, image tags and credentials with values from an authorized disposable environment. No AWS resources or production systems are changed by reading this guide.

## Phase 2 — Application and system fundamentals

**Purpose and prerequisites.** Understand what a deployable service is before operating it. Know one programming language, HTTP basics, a relational database’s basic tables/keys, and shell navigation.

**Theory and internal flow.** A request travels through DNS, a listener, a reverse proxy, application routing, validation, business logic, a transaction/cache, and a response. Separate configuration from code; make startup failure explicit; expose readiness only after required dependencies are usable. A retry can duplicate work, so operations that may be retried need idempotency keys or naturally idempotent writes. Timeouts must form a deadline budget: a child call cannot be allowed to outlive the request that owns it.

**Example.** A `POST /orders` request carries `Idempotency-Key: 8d...`. The service validates the schema, reserves an order row with a unique key, commits once, and returns the stored result on a retry. A client timeout does not prove the write failed; the client queries the idempotency result before creating another order.

**Commands and configuration.** Use `curl --fail-with-body --connect-timeout 3 --max-time 10 URL`, `ss -lntp`, structured JSON logs, environment variables for non-secret configuration, and a secret manager for credentials. Define `/health/live` for process health and `/health/ready` for traffic eligibility. A reverse proxy should set bounded connect/read/write timeouts and preserve a correlation ID.

**Alternatives and production practice.** A monolith simplifies local transactions; services add independent deployment but introduce network failure and data ownership. Prefer a modular monolith until independent scaling or ownership is real. Use backward-compatible schema migrations: expand, deploy readers/writers, backfill, then contract.

**Mistakes and troubleshooting.** Do not retry every 500 response; classify transient versus permanent failures. A 502 is often proxy-to-upstream failure, while a valid 200 can still contain incorrect business state. Correlate client, proxy, application and database timestamps. Check connection pools, transaction duration, cache keys and migration compatibility.

**Practical tasks.** Build a small service with liveness/readiness endpoints; add an idempotent create operation; write a migration and rollback note; inject a slow dependency and observe deadline behavior. **Scenario:** a deploy passes its health check but returns stale data: distinguish readiness, cache freshness and schema rollout evidence.

**Interview and revision.** Explain idempotency versus deduplication, timeout versus retry, readiness versus liveness, and expand/contract migration. Review the request path and write the failure mode for each hop.

## Phase 3 — AWS cloud engineering

**Purpose and prerequisites.** Learn AWS identity, networking, compute, storage, databases, messaging, observability and cost controls. Prerequisites: the Phase 1 networking/Linux chapters and a disposable AWS account with billing alerts.

**Internal architecture.** An AWS request is governed by identity policy, resource policy, network route, security control, service state and application authorization. IAM evaluates explicit deny before allow; a role is assumed for temporary credentials. A VPC route table chooses a target, security groups filter statefully, NACLs filter statelessly, and the target service still needs a listener. Availability Zones are separate failure domains inside a Region; multi-AZ improves availability but does not remove application or data-layer failure.

**Example architecture.** Route `example.com` to an ALB in two public subnets. The ALB forwards 443 to private application subnets on 8080. The application reads PostgreSQL in private database subnets on 5432 and writes objects to S3 through a VPC endpoint. CloudWatch metrics and logs feed an alarm. The application security group allows 8080 only from the ALB security group; the database allows 5432 only from the application group.

**Commands and configuration.** Start with `aws sts get-caller-identity`, `aws configure list`, `aws ec2 describe-route-tables`, `aws ec2 describe-security-groups`, `aws logs tail LOG_GROUP --since 10m`, and `aws cloudformation validate-template --template-body file://template.yaml`. Use `--dry-run` where a service supports it, tag resources with owner/purpose/expiry, and set a billing alarm before creating resources. Never paste access keys into shell history or a repository; prefer IAM Identity Center, role assumption or short-lived OIDC credentials.

**Alternatives.** EC2 provides host control; ECS/Fargate reduces host operations; Lambda trades server management for event/runtime constraints. S3 is object storage, EBS block storage and EFS shared file storage. RDS manages database operations; DynamoDB changes the data model and access-pattern design. Select from latency, durability, operational burden, scale and cost—not popularity.

**Production practice.** Use Organizations/SCPs, separate accounts, least-privilege roles, private subnets, encryption with managed keys, backups with restore drills, CloudTrail, Config or equivalent governance, budgets, and deletion protection only where justified. Design a teardown path before a lab.

**Troubleshooting and tasks.** Diagnose an EC2 service by identity → subnet route → security group/NACL → listener → process → logs. Deploy a two-AZ sample, force one target unhealthy, inspect ALB health reasons, and tear everything down. **Scenario:** S3 access works from a developer laptop but fails from a private subnet; check endpoint route, endpoint policy, IAM role and DNS—not just the bucket name.

**Interview and revision.** Compare security groups and NACLs, public/private subnet reachability, NAT versus VPC endpoints, role policies versus resource policies, and RDS Multi-AZ versus read replicas. Explain the cost of idle NAT gateways, load balancers, EBS and public IPv4 addresses.

## Phase 4 — Containerization

**Purpose.** Package an application reproducibly while understanding that containers share a kernel and are not automatically a complete security boundary.

**Flow and example.** A Dockerfile creates layers; a build context is sent to the builder; the image is stored by digest; a runtime creates namespaces, cgroups, a writable layer, mounts and network interfaces. Use a multi-stage build and a non-root runtime:

```dockerfile
FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY . .
RUN ./mvnw -q -DskipTests package
FROM eclipse-temurin:21-jre
RUN useradd --system --uid 10001 app
USER 10001
COPY --from=build /src/target/app.jar /app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

`EXPOSE` documents intent; `-p 127.0.0.1:8080:8080 IMAGE` publishes a host mapping. Add `--read-only`, a writable temporary mount, CPU/memory limits, a health check and a digest-pinned base. Do not put secrets in `ARG`, `ENV` or image layers.

**Alternatives and operations.** Compose is useful for local dependency wiring; an orchestrator handles scheduling and recovery. Rootless runtimes, dropped capabilities, image signing/scanning, SBOM generation and a private registry reduce risk. **Tasks:** build a local image, inspect layers/user, break the health check, observe graceful shutdown and remove the image. **Scenario:** the container works locally but fails in a cluster; compare architecture, environment variables, bind address, filesystem permissions, DNS and resource limits.

## Phase 5 — CI/CD

**Theory.** A pipeline should produce a traceable immutable artifact, run proportionate checks, publish evidence, and promote the same artifact through environments. Separate build identity from deployment identity. A deployment strategy is a risk-control choice: rolling, blue/green, canary and feature flags have different rollback and capacity costs.

**Example workflow.** Checkout → dependency lock verification → unit/static/security checks → build image → generate SBOM → sign digest → publish registry artifact → deploy to staging → smoke check → approval/policy gate → production canary → monitor → promote or rollback. GitHub Actions OIDC can exchange a short-lived identity for AWS role credentials; restrict the trust policy to repository, branch and workflow claims.

**Commands/tasks.** Use `git diff --check`, `docker build --pull`, artifact checksums, `aws sts get-caller-identity`, and a deployment manifest that references an immutable digest. Create a pipeline with an intentionally failing test and a rollback job. **Scenario:** a deployment is green but error rate rises only for one region; freeze promotion, compare canary metrics and roll back the digest, then preserve evidence.

**Mistakes/interview.** Do not rebuild separately for production, store long-lived cloud keys in CI, or treat “pipeline green” as user success. Explain artifact immutability, gates, rollback versus roll-forward, and how secrets are protected.

## Phase 6 — Infrastructure as Code and configuration

**Theory.** IaC describes desired resources and dependencies; a plan is a proposed state transition, not a guarantee of runtime health. Terraform state maps configuration addresses to remote objects; remote locking and encryption protect collaboration. CloudFormation tracks stacks and drift. Ansible configures existing hosts and is not a replacement for immutable image strategy.

**Example.** A Terraform module accepts `vpc_cidr`, subnets and tags, outputs subnet IDs, and refuses overlapping CIDRs through validation. State lives in an encrypted, versioned remote backend with locking. A plan is reviewed, applied by a controlled identity, and followed by an independent health check. Secrets are references, not literals in state unless the backend and access controls are explicitly designed for them.

**Commands/tasks.** `terraform fmt -check`, `terraform init`, `terraform validate`, `terraform plan -out=tfplan`, `terraform show tfplan`, `terraform apply tfplan`, and `terraform destroy` in a disposable account. Add drift detection and import documentation. **Scenario:** a console edit causes drift; identify whether to codify or revert it, review blast radius, then apply a controlled change.

**Mistakes/interview.** Never delete state to “fix” a plan; do not share state files casually; understand replacement triggers, dependency edges, provider versions and secret exposure. Compare Terraform, CloudFormation/CDK and Ansible by scope and ownership.

## Phase 7 — Container orchestration

**Theory.** Kubernetes controllers reconcile desired objects to observed state. A Pod is a scheduling unit; a Deployment manages ReplicaSets; a Service gives stable discovery; Ingress/Gateway handles frontend routing. Requests/limits, probes, disruption budgets, RBAC, NetworkPolicy and storage classes are operational contracts.

**Example.** A Deployment serves `/health/ready` on container 8080. A Service exposes port 80 to targetPort 8080. An Ingress terminates TLS and routes `/api`. A mismatched selector, targetPort or readiness probe can produce DNS success with zero ready endpoints. `kubectl get endpointslices`, `kubectl describe pod`, events and logs identify which layer failed.

**AWS integration.** EKS adds managed control-plane responsibility but leaves node/add-on/workload identity, network policy, upgrades and cost to the operator. ECS/Fargate uses a different task/service model and can be simpler when Kubernetes APIs are unnecessary. **Tasks:** deploy on kind, break a probe, inspect scheduling events, scale, and recover from an invalid Service selector. **Scenario:** traffic reaches the load balancer but not Pods; trace listener → Service → EndpointSlice → Pod bind → policy.

## Phase 8 — GitOps and deployment

GitOps makes Git the reviewed desired state and a controller the reconciler. Separate application source from environment configuration when promotion/access requires it. Argo CD and Flux differ in packaging and controller composition but share reconciliation concepts. Use Kustomize/Helm with pinned versions, encrypted/external secrets and namespace/repository allowlists.

**Example flow.** A pull request changes the image digest in staging; CI publishes evidence; the controller syncs; health gates promotion to production. Drift from a manual edit is detected and either reverted or deliberately codified. Progressive delivery uses canaries, metrics and an explicit abort threshold.

**Tasks/scenarios.** Create a local GitOps app, introduce drift, observe reconciliation, and roll back a bad commit. **Scenario:** a controller is healthy but sync is blocked by an admission policy; distinguish controller access, manifest validity, policy rejection and workload health. Interview prompts: pull versus push deployment, secrets in Git, drift, and emergency changes.

## Phase 9 — Monitoring and observability

Metrics are numeric time series; logs are event records; traces connect spans across a request. Instrument business outcomes, not only CPU. Define an SLI and SLO before writing an alert: availability, latency, freshness, correctness or throughput. Error-budget policy connects reliability to release decisions.

**Example.** For checkout, measure successful completed orders / valid attempts and p95 latency. A burn-rate alert combines a short fast window and a longer slow window. A trace links gateway, application and database spans; logs carry trace ID but redact tokens. CloudWatch, Prometheus/Grafana and OpenTelemetry solve overlapping but distinct collection/query concerns.

**Tasks/scenario.** Inject latency, follow a trace, correlate logs/metrics, and write a runbook with trigger/evidence/safe mitigation/rollback/escalation. **Scenario:** CPU is normal but SLO burns; inspect queue depth, dependency latency, saturation and error classification. Interview: RED/USE, cardinality, sampling, alert fatigue and black-box versus white-box checks.

## Phase 10 — DevSecOps

Security is a lifecycle property: threat model, least privilege, dependency/image/IaC scanning, SBOM, signing/provenance, secret detection, runtime policy and incident response. A scanner is evidence, not a risk decision. Classify exploitability, exposure, compensating controls and remediation deadline.

**Example pipeline.** Secret scan → dependency/SCA scan → SAST → build SBOM → image scan → sign digest → admission policy verifies signature and non-root settings → deploy with scoped role. Rotate exposed credentials immediately; deleting a secret from the latest commit does not remove history.

**Tasks/scenarios.** Threat-model a public API, write a least-privilege policy, block a vulnerable image in staging, and rehearse key rotation. **Scenario:** a token appears in logs; revoke, scope exposure, preserve evidence, rotate, audit use and remove future leakage. Interview: authentication versus authorization, IAM role trust, encryption at rest/in transit, supply-chain attacks and false-positive handling.

## Phase 11 — SRE and production engineering

SRE turns reliability goals into measurable operations: SLOs, error budgets, incident command, change management, capacity, resilience, backup/restore and toil reduction. A runbook must state trigger, evidence, safe steps, rollback and escalation. Restore testing is stronger evidence than a backup-success metric.

**Example incident.** Checkout latency burns its budget after a database connection-pool change. Incident commander freezes rollout, operations captures timeline, mitigation restores the prior pool, application owner confirms recovery, and a blameless review assigns prevention: pool saturation alert, load test and staged configuration.

**Tasks/scenarios.** Write an SLO and burn-rate alert, conduct a tabletop, restore a disposable backup, estimate capacity headroom and automate one repetitive check. Interview: RTO/RPO, graceful degradation, load shedding, queue backpressure, postmortems and safe rollback.

## Phase 12 — Advanced cloud and platform engineering

Platform engineering provides paved roads without hiding ownership. Cover multi-account landing zones, centralized identity/logging, network hubs, policy-as-code, service catalogs, internal APIs, serverless/event architecture and cost governance. A platform contract names inputs, outputs, upgrade policy, support boundary and escape hatch.

**Example.** A platform module provisions a private service baseline, role, log sink, dashboard and deployment template. Teams consume versioned interfaces; the platform team owns defaults and security controls but the workload team owns application SLOs. Event-driven workflows need idempotent consumers, retries, dead-letter handling and ordering decisions.

**Tasks/scenarios.** Design account vending, a multi-region recovery path and a cost allocation model. **Scenario:** an organization-wide SCP blocks a deployment; identify policy ownership, exception process and blast radius instead of bypassing controls. Interview: centralized versus delegated networking, event versus synchronous integration, multi-region consistency and platform adoption.

## Phase 13 — Capstone projects

Every capstone must include a problem statement, threat model, architecture diagram, repository layout, IaC, application/container, CI/CD, observability, runbook, test strategy, cost estimate, rollback and teardown. “It deployed once” is not evidence of operability.

**Beginner:** containerized health-checked web service with CI, image scanning and local observability. **Intermediate:** private AWS service with ALB, RDS/S3, Terraform, OIDC deployment and alarms. **Advanced:** GitOps Kubernetes platform with progressive delivery, policy, tracing, disaster-recovery plan and documented failure injection.

**Review gate.** A reviewer should reproduce the safe path from a clean checkout, understand every credential boundary, see a failure exercise and verify teardown steps. Interview practice: explain one trade-off, one incident and one cost decision from the capstone.

## Phase 14 — Interview and career preparation

Use a repeatable answer loop: clarify requirements, draw the request/data path, state assumptions, give a baseline, identify the bottleneck, choose an invariant, explain trade-offs, and close with security/observability/rollback/cost. Prepare troubleshooting drills for DNS, ports, IAM denial, failed health checks, image vulnerabilities, Terraform drift and Kubernetes scheduling.

**Example answer structure.** “The service is reachable at the load balancer but returns 502. I will verify target health, target port, security-group path, application listener and upstream logs. I will preserve the failed revision, apply the smallest reversible fix, and verify both the user request and the dependency path.”

**Tasks.** Run timed incident drills, present a capstone in ten minutes, write STAR stories for an outage and automation improvement, and maintain a portfolio README with evidence rather than tool-name lists. **Revision:** review one foundation, one cloud, one delivery, one security and one SRE scenario each week.

## Cross-phase completion checklist

For every topic, the learner should be able to explain the mechanism, draw the path, run or safely reason through a command, show a normal and failure example, state security/cost/operational trade-offs, complete a practical task with a separate solution, answer interview questions, and record an evidence link. The repository’s existing phase files remain explicit where references were blocked or labs were not executed; this guide supplies the missing explanatory layer without claiming a runtime or AWS validation pass.

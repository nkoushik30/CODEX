# Software development lifecycle and DevOps workflow

**Priority:** P0 · **Prerequisites:** Git and basic application architecture. **Goal:** understand how teams move a change from idea to reliable service and how DevOps reduces feedback and handoff delays.

## Lifecycle and feedback

A common lifecycle includes problem discovery, requirements, design, implementation, review, build, test, release, deploy, operate and learn. Real teams iterate rather than follow a one-way waterfall. Fast feedback catches defects closer to their cause; small changes reduce review and rollback complexity. Traceability links requirement, commit, build artifact, deployment and incident.

Agile methods organize work into iterative increments and feedback loops; they do not prescribe one universal ceremony. DevOps is a collaborative operating model that combines development and operations feedback, automation, shared ownership and continuous improvement. It is not a title or a set of tools. Security, reliability, privacy and cost belong in the definition of done.

## Continuous integration and delivery

Continuous integration merges small changes frequently and validates them automatically. A pipeline should check formatting/static analysis, unit tests, integration/contract tests, security/dependency policy and artifact creation as appropriate. Continuous delivery keeps changes releasable with controlled deployment; continuous deployment automatically releases qualified changes. Both rely on reliable tests, observable rollout and rollback.

Build an artifact once and promote its immutable identity through environments. Rebuilding from a branch for each stage can produce different bytes. Environment differences should be configuration and permission differences, not manual source edits. Feature flags can separate code deployment from user exposure but require lifecycle cleanup and access control.

```mermaid
flowchart LR
  I[Issue and acceptance criteria] --> C[Small reviewed change]
  C --> B[Build and automated checks]
  B --> A[Immutable artifact]
  A --> R[Release/deploy gate]
  R --> O[Operate and observe]
  O --> F[Feedback/incident learning]
  F --> I
```

## Responsibilities and production practice

Product teams own service behavior; platform teams provide paved paths and shared infrastructure; security enables policy and threat review; operations/SRE improve reliability and incident response. Boundaries differ by organization, but handoffs should preserve context and ownership. Use runbooks, SLOs, deployment metadata and clear on-call escalation.

Measure delivery performance in context: lead time, deployment frequency, change failure rate and time to restore are useful DORA-style measures, but optimizing a metric in isolation can harm quality or collaboration. Use trends to find system constraints, not to rank individual engineers.

## Practical tasks

1. Map a sample change from issue to production artifact; identify evidence and owner at each step.
2. Design a CI pipeline that blocks on failed tests and publishes one immutable artifact.
3. Write a deployment definition of done with security, observability, rollback and accessibility considerations.
4. Analyze a hypothetical incident/postmortem and identify process/system changes, not individual blame.

## Assessment

1. What distinguishes continuous delivery from continuous deployment?
2. Why build once and promote the same artifact?
3. How does small-batch work reduce risk?
4. What does DevOps culture mean beyond tools?
5. Why are feature flags not free?
6. What risks come from measuring DORA metrics as individual targets?
7. How should a rollback connect to artifact identity?
8. Why include security in definition of done?
9. What evidence links a source change to a deployment?
10. How should a blameless postmortem be used?

## References

[Accelerate/DORA research](https://dora.dev/), [The Twelve-Factor App](https://12factor.net/), and [AWS Prescriptive Guidance](https://docs.aws.amazon.com/prescriptive-guidance/latest/). Network requests returned HTTP tunnel 403; current external content was not fetched.

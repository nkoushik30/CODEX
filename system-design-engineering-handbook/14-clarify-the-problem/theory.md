# System Design Step 1: Clarify the Problem

Before architecture, turn a broad prompt into a bounded problem statement. Requirements determine data model, scale, consistency, latency, reliability, privacy and cost; unasked assumptions hidden in a design can invalidate every later decision.

## Functional scope

Identify primary users/actors and their goals. List core use cases, input/output, state changes, permissions, lifecycle, failure behavior and integrations. Define entities and ownership; distinguish create/read/update/delete from search, notifications, moderation, billing or analytics. Agree on what is explicitly out of scope. Clarify idempotency, ordering, duplicate requests and deletion semantics.

## Quality attributes

Ask expected average/peak traffic, geography, growth, payload/retention and access pattern. Clarify latency percentiles and freshness, availability SLO, durability, consistency, RTO/RPO, security/authentication, data residency/privacy, audit, accessibility and budget. Distinguish hard constraints from preferences. Identify legal/compliance boundaries without inventing guarantees. For uncertainty, record assumption and how it will be tested.

## Interview communication

Restate problem in one sentence, confirm primary workflows and limits, then summarize requirement table before estimating. Prioritize the top quality attributes and explain tradeoffs. Use questions that change architecture rather than asking everything. Keep a decision log: fact, assumption, open question, risk and validation method. If interview time is short, explicitly state reasonable assumptions and proceed, inviting correction.

## Requirements artifact

Produce concise scope, actors/use cases, data entities, consistency/freshness, target load/latency, availability/recovery/security, constraints, assumptions, risks and non-goals. Ensure every requirement has a measurable interpretation or a named owner to clarify. Avoid premature technology selection.

## References

- [C4 model](https://c4model.com/)
- [Google SRE: SLOs](https://sre.google/sre-book/service-level-objectives/)
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)

# Application lifecycle and architecture

**Priority:** P0 · **Goal:** understand the software artifact and runtime that an infrastructure pipeline delivers.

## Lifecycle

A typical delivery flow is source change → review → build → automated tests → versioned artifact → deployment → runtime observation → feedback. Environments should differ by configuration and access, not by untracked source edits. Keep build provenance and artifact identity so a tested build can be promoted unchanged.

A monolith packages multiple capabilities into one deployable unit. It can simplify local development and transactions, while increasing coupling and scaling unrelated functions together. Microservices split capabilities into independently deployable services, but add network failures, distributed data ownership, service discovery, observability and operational load. Start with clear module boundaries; service count is not a maturity metric.

Client/server systems separate requesters and providers. Stateless application instances can be replaced or scaled more easily when durable state lives in an external database/object store and sessions are handled intentionally. Stateful workloads require explicit storage, backup, placement and recovery design.

## DevOps practice

DevOps is a set of collaborative practices that shorten feedback while maintaining reliability and security. It is not a job title or a tool chain. Shared ownership includes developers, platform/operations, security and product teams. Small changes, automation, observability and blameless learning reduce handoff risk.

## Practical work

1. Draw a request and deployment diagram for a sample service; mark trust boundaries and state stores.
2. Build and test the same artifact locally in two configurations; show config differences without changing source.
3. Compare scaling a monolith and two service boundaries; include operational costs and failure paths.

## References

Twelve-Factor App: <https://12factor.net/> · AWS Prescriptive Guidance: <https://docs.aws.amazon.com/prescriptive-guidance/latest/>

See [SDLC and DevOps workflow](chapters/01-sdlc-and-devops-workflow.md) for change-to-operation flow.

See [service architecture and Twelve-Factor practices](chapters/02-service-architecture-and-twelve-factor.md) for deployability and state boundaries.

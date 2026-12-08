# From a product promise to a system design

## What system design means

System design describes how people, software, data, infrastructure and operational processes work together to satisfy a stated goal under constraints. A design starts with an observable promise. A library can tell a reader that a book is reserved, but it has to preserve the last available copy when many readers act at once. The promise also has an operational meaning. A support agent needs to tell whether a timed out request created a reservation, and the platform needs to recover without creating a second reservation for the same attempt.

A system can be small and still need design. A command line export job needs data boundaries, a failure policy and a way to identify its outputs. A service with many components needs the same decisions plus coordination across processes. Design makes those consequences reviewable before implementation, gives tests meaningful properties to check and helps operators forecast what can go wrong. Treat early diagrams and estimates as hypotheses. Evidence can reject them after a workload, fault or deployment test.

## Software engineering, architecture and design

Software engineering includes discovery, implementation, testing, release, maintenance and the practices that help teams carry out those activities reliably. System design is the work of choosing how a system meets its behavioral and operating goals. Architecture identifies the structures and decisions that shape the system across changes. It includes boundaries of ownership, runtime dependencies, data authority, communication and deployment. These terms overlap in real teams. A design interview might use architecture to refer to boxes and arrows, while an engineering team also needs migration procedures and evidence that a critical dependency can fail safely.

High-level design (HLD) explains the user journey, system boundary, major components, data movement, interfaces, deployment and failure behavior. An HLD can state that a reservation service delegates a durable command to a shared data store and sends a confirmation only after a successful commit. Low-level design (LLD) explains the responsibilities, types, state transitions, API contracts and algorithms that implement that choice. An LLD can specify the key that identifies retries, the comparison rule for changed inputs and the transaction that protects both stock and outcomes. Traceability connects them. If a low-level implementation mutates stock before saving its retry result in a durable system, it undermines the HLD's promise about ambiguous timeouts.

| View | Question to answer | Useful deliverable |
|---|---|---|
| Product and context | Who acts, what promise matters, and where does responsibility end? | Context diagram, goals, constraints and exclusions. |
| Application architecture | Which processes expose the API and which responsibilities can evolve independently? | Request path, interfaces and ownership map. |
| Component design | What one responsibility, input contract and state transition does this part own? | Interface, module boundary, pseudocode and tests. |
| Data architecture | Which representation is authoritative and how do reads, writes, retention and migrations work? | Data model, access patterns, consistency rules and lineage. |
| Infrastructure design | Where does it run, how is it deployed and what is isolated from a failure? | Deployment view, failure domains, ingress, rollout and recovery procedures. |

Use a view because it answers a specific reader's question. For a product discussion, a context boundary may be enough. For deployability, the same component boxes need a host or network view. Architecture is easier to review when each diagram names its scope and arrows carry a meaning such as an authenticated request, local function call, transaction or delivery event.

## Three levels of the inventory case

**Beginner.** Specify a command called “reserve a book.” Give it a SKU and a positive quantity. If enough stock exists, subtract the quantity. Otherwise return `UNAVAILABLE` and preserve inventory. For stock 3, reserve 2 and then reserve 2. The first succeeds and the second leaves stock at 1. The invariant is `remaining >= 0`, and each accepted reservation reduces stock exactly once. Tests can now distinguish a valid behavior from an off by one error.

**Intermediate.** Add potentially concurrent commands and client retries. A request can reach the server, commit and lose its response. Retrying a fresh request ID would be a new business operation. Instead use a stable key scoped to the authenticated client. An equal payload gets the recorded result. A different payload under the same key is a conflict. The [HTTP Working Group source for RFC 9110](references.md) distinguishes intended idempotent effect from identical response bodies and cautions against automatically retrying unsafe methods without a way to determine safety. This example applies a business operation replay contract. It can sit behind HTTP `POST` with a stable key and explicit response semantics.

**Advanced.** Split application replicas from an authoritative durable store. A local monitor can enforce ordering only within one process. With two replicas, both can read stale application state and attempt to reserve the last unit. Use a storage boundary with an atomic state transition or assign exclusive ownership to a single writer with a tested failover protocol. For the PostgreSQL candidate, a unique operation record plus an inventory update in the same transaction creates a useful boundary. Capacity, retention, authentication, backups, recovery, rollout and observability become architectural decisions rather than optional details attached after coding.

## Constraints, requirements and assumptions

A requirement states an externally valuable behavior or a measurable operating expectation. A constraint limits feasible solutions, such as a required data residency boundary, a six week deadline or a maximum operating budget. An assumption is a statement we rely on while evidence is incomplete, such as “peak attempt traffic is roughly ten times the daily average.” Record assumptions with owners and verification plans. A design that works only if an assumption holds needs a response for when evidence changes.

For the library, preventing overselling is a constraint on every accepted state transition. Low p95 confirmation latency is an objective that needs an observation period, request route and population. The storage proposal includes a 24 hour replay window as an illustrative product decision. Confirm it with client retry behavior and data governance before implementing pruning. Investigating that question is cheaper than shipping a permanently growing duplicate ledger or deleting its rows before long replays finish.

Security draws its own boundaries. The public request can contain SKU, quantity and a replay key. Derive client identity from authentication at the gateway or service, verify access to the stock partition and avoid logging request payloads or secrets. Protect retry results from cross client access. Authorizing every attempt and constraining key cardinality help prevent one client from allocating unlimited stored state. The provided local Java adapter takes an already trusted `clientId` as a method argument. There is no network authentication in the exercise.

## Trade-offs and decisions

1. Write the required invariant and the observable failure behavior.
2. Record meaningful alternatives with measurable criteria such as recovery point, latency, throughput, complexity and cost.
3. Choose the simplest option that satisfies today's evidence.
4. Explain its consequences and what would trigger a change.
5. Decide how implementation, tests or operations will confirm the claim.

The method above follows the useful parts of an Architecture Decision Record (ADR): context, decision drivers, options, outcome, consequences and confirmation. Decision records should be short enough that a change is easy to review. One transaction in a shared relational store makes it comparatively straightforward to enforce unique operations and update inventory together. The database can become a hot spot for popular SKUs, and the application must define what it reports when the store is unreachable. A queue can buffer a burst but trades immediate confirmation for an accepted or pending state. Per partition writers can provide more parallelism across SKUs while adding ordering, ownership and failover questions. Each option has a different product effect even when the component diagrams look similar.

## Sample architecture decision record

**Context.** A reservation may take the last item. The customer expects a confirmed result and safe replay after a lost response. The first design has one SKU per command and a small engineering team.

**Options.** One in-memory owner process, stateless replicas with a shared relational store, or asynchronous commands with a keyed worker and status lookup.

**Decision.** Use the in-memory adapter to teach the command semantics locally. Choose the shared transactional store as the production candidate for synchronous confirmation and durability. Keep the API stable so the adapter can change. Reassess after measuring lock waits and failures for hot SKUs.

**Consequences and confirmation.** The data store is on the confirmation path. An outage must return unknown or temporary failure rather than false success. Test crash timing before and after commit, concurrent distinct and duplicate requests, restart and replica routing. For recovery, measure the effect of restoring the store on older operation keys. A single-process passing test confirms the local invariant while distributed and durability claims require tests in their own environment.

# Introduction to System Design

| Field | Value |
|---|---|
| Curriculum | Phase 1 · System Design Fundamentals |
| Difficulty and priority | Beginner through intermediate, P0 |
| Study time | 8–12 hours including labs and assessment |
| Prerequisites | Basic object-oriented Java, Git or file navigation, and arithmetic with units |
| Implementation | Java 21, Bash and a dependency-free test harness |
| Audience | Backend learners, software engineers and system design interview candidates |
| Last verification | 2026-12-08, see [reference notes](references.md) |

System design makes a user's promise concrete. If a library says the last book is reserved, its data authority and interface must preserve that decision under overlapping requests, retries and failures. This topic takes one reservation through product scope, application architecture, Java component behavior and storage and deployment choices. The same approach applies to seat allocations, bookings, limits, payments and other commands where duplicated effects matter.

## Learning objectives and lessons

By the end you can explain the roles of system design and architecture, choose and interpret system views, identify invariants and failure boundaries, make a numerical estimate, and defend a trade-off with verifiable evidence.

| Lesson | Design and evidence |
|---|---|
| [From a product promise to a design](theory.md) | Scope, HLD and LLD, components, data, infrastructure, constraints, and an ADR. |
| [Architecture and internal behavior](architecture.md) | Context, deployment candidate, component and sequence views, pseudocode and the transaction alternative. |
| [Mathematical analysis](mathematical-analysis.md) | Request rates, storage and work in flight, with a runnable Java calculation. |
| [Troubleshooting](troubleshooting.md) | Diagnose overselling, late responses, dependency saturation and data recovery. |

Run `./scripts/verify-foundations.sh` from the repo root with JDK 21. Inspect the [Java store](implementations/java/src/handbook/design/reservation/InMemoryReservationStore.java), [capacity helper](implementations/java/src/handbook/design/reservation/TrafficEnvelope.java) and [test harness](tests/java/handbook/design/reservation/ReservationChecks.java). Read the [practical tasks](practical-tasks/README.md) and try the cases before opening their [solutions](solutions/practical-tasks.md). Use the [interview bank](interview-questions.md) and [assessment](assessment.md) to test independent reasoning.

## KEY NOTES FOR REVISION

### Must remember

- Start with an observable user promise and the boundary that owns it.
- Version request identity, behavior and retention assumptions together.
- Confirm success only after the authority commits the relevant state transition.

### Must understand

- HLD describes major components, responsibility and operational flows. LLD specifies state, interfaces, transitions and implementation.
- The public catalog can tolerate stale data even if reservation confirmation cannot.
- A process can lose a reply after committing an operation. A time limit alone does not tell you the outcome.
- A process-local lock covers a single adapter instance. Multiple replicas need shared transactional authority or a verified exclusive owner.

### Must implement

- Scope replay keys to trusted identities and reject reuse with different input.
- Test two distinct commands racing for limited stock and inspect the final stock.
- Keep optional notification dependencies outside the synchronous confirmation path.

### Must calculate

- Divide daily attempts by 86,400 seconds/day before applying a documented peak factor.
- Multiply expected new rows/day by bytes/row, retention days and total copies for a logical storage envelope.
- Use `L = λW` for average work within a stable observed boundary and keep time units consistent.

### Frequently asked interview concepts

- Why adding API servers can increase database contention.
- What changes when a workflow permits pending instead of immediate confirmation.
- How recovery point and recovery time constrain a production guarantee.

### Common architectural mistakes

- Treating a diagram as evidence of separation or fault tolerance.
- Using a raw key as a tenant authorization mechanism.
- Concluding that two success responses imply two stock decrements.
- Treating estimates, local concurrency checks or test fixtures as production benchmarks.

## Additional engineering scenarios

Try the [five scenarios](scenarios/README.md) across implementation, optimization, incident response, security and regional recovery. The [worked reference designs](solutions/scenarios.md) include calculations, diagrams and verification evidence to seek.

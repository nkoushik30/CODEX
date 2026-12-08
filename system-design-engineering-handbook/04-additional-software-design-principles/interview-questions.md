# Additional software design principles interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What does DRY mean? | Avoid duplicated knowledge that must stay consistent. | Deduplicate all similar syntax. | Same owner? |
| 2 | What is YAGNI? | Defer unsupported speculative capability. | Remove required reliability behavior. | Evidence? |
| 3 | What is KISS? | Prefer simplest design meeting requirements/operations. | Ignore production constraints. | Simplicity for whom? |
| 4 | What is fail-fast? | Detect invalid state near source/boundary. | Crash for every request error. | Config vs input? |
| 5 | What is least astonishment? | Behavior matches reasonable caller expectations/documentation. | Hide surprising semantics. | Test? |
| 6 | What is separation of concerns? | Distinct responsibilities/change owners have clear boundaries. | One class per line. | Transaction boundary? |
| 7 | What is Law of Demeter? | Limit knowledge of collaborator internals. | Ban every chain. | Value object? |
| 8 | Can duplicate code be correct? | Yes, if rules independently evolve. | Force shared helper. | Divergence? |
| 9 | Can DRY increase coupling? | Shared implementation couples change and release. | Treat reuse as free. | Ownership? |
| 10 | What belongs in validated config? | Explicit fields/units and legal constraints. | Packed magic integer. | Immutable? |
| 11 | Where should user input validation happen? | At boundary before effects, with domain semantics. | Fatal global crash. | System invariant? |
| 12 | What is over-abstraction? | Added indirection exceeds change/testing benefit. | Generic framework for one stable rule. | Reversibility? |
| 13 | What does YAGNI not excuse? | Omitting security, observability or known failure handling. | Minimal demo in prod. | Requirement? |
| 14 | How balance KISS with resilience? | Keep mechanism minimal but preserve explicit reliability contract. | Remove backpressure. | Test failure? |
| 15 | Why explicit units matter? | Prevent millis/seconds or bytes/count confusion. | Bare numeric config. | Type? |
| 16 | What is an illegal state? | Representation violating domain invariants. | Accept then fail later. | Constructor validation? |
| 17 | What is an immutable config advantage? | Safe publication and coherent validated settings. | Mutating at runtime. | Reload? |
| 18 | Why document surprising API behavior? | Caller can reason about order/errors/time. | Surprise undocumented. | Contract test? |
| 19 | How evaluate a shared utility? | Same semantic policy, owner and lifecycle. | Similar text only. | Versioning? |
| 20 | What is reversible design? | Change can roll back or migrate safely. | One-way deployment. | Expand-contract? |
| 21 | How apply fail-fast to startup config? | Validate before serving and fail with clear diagnostic. | Partial initialized service. | Health? |
| 22 | Why not catch all errors globally? | Hides broken invariants and loses error meaning. | Broad swallowing. | Boundary mapping? |
| 23 | What does retry config fixture show? | Typed bounded attempts/delay and invalid range rejection. | Production retry policy. | Jitter? |
| 24 | What is cost of forwarding methods? | Boilerplate/indirection and API surface. | Mechanical encapsulation. | Changeability? |
| 25 | How decide if principle applies? | Identify concrete risk/change and testable outcome. | Apply slogan. | Evidence? |

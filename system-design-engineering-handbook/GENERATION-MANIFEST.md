# Generation Manifest

Updated on 2026-12-08. The [phase index](PHASE-STUDY-INDEX.md) links 20 phase chapters, 20 practice guides, and 20 worked-answer files. These are phase-level lessons. Dedicated coverage and original depth criteria remain incomplete as recorded in the [topic depth audit](TOPIC-DEPTH-AUDIT.md). Use the project validation section or repository validation below to see execution scope.

## Current dedicated topic queue

**Exact next dedicated chapter:** `07-database-engineering/transactions-and-concurrency/theory.md`.

Most recent dedicated package: [DNS](02-networking-communication/dns/theory.md). Practice, scenario, interview, assessment and validation records accompany the topic.

HTTP and HTTPS now has a dedicated design chapter and verified policy fixture with separate tasks, scenario responses and assessment key. Wire and TLS integration remains pending; consult the audit.

Communication architectures now has a dedicated messaging and RPC package with a verified process-local deduplication model. It does not establish broker or durable end-to-end delivery behavior.

Operating systems now has an explicit capacity-bound fixture. It does not emulate kernel scheduling or container runtime behavior.

Concurrency now has an in-process idempotent ledger fixture and recovery scenarios. No distributed transaction or process-crash guarantee is claimed.

Java concurrency now includes a semaphore gate with scope-safe permits. The limit is per JVM and is not a cluster-wide quota.

Practical concurrency engineering now has retry-budget lessons and a tested capped backoff calculation. Service-level failure behavior remains unvalidated.

Object-oriented design now includes a validated in-memory reservation lifecycle. Cross-process persistence and transition races remain open.

Structural patterns now has Java Adapter and Decorator examples with compile/run checks. Other patterns and remote/security behavior require further examples and integrations.

See the [phase index](PHASE-STUDY-INDEX.md), [topic depth audit](TOPIC-DEPTH-AUDIT.md) and [validation report](VALIDATION-REPORT.md).

## Opening package snapshot

### Generation manifest

Recorded on 2026-12-08. Current course is System Design Fundamentals, Phase 1. The [introduction](01-system-design-fundamentals/introduction-to-system-design/README.md) contains the first textbook chapter package, architecture diagrams, calculations, runnable Java code, tests, exercises, scenarios, and separate assessment and solutions. The capacity figures are modeled assumptions. The runnable implementation verifies one JVM's behavior. The production database, network, deployment and notification designs remain prospective and require independent validation. Research and access outcomes are recorded in the [topic references](01-system-design-fundamentals/introduction-to-system-design/references.md) and execution details in the [validation report](VALIDATION-REPORT.md).

**Exact next dedicated chapter:** `01-system-design-fundamentals/requirements-engineering/theory.md`.

## Current dedicated topic queue

**Exact next dedicated chapter:** `05-behavioral-design-patterns/theory.md`.

Most recent dedicated batch adds [object-oriented design](04-object-oriented-design/theory.md), [SOLID principles](04-solid-principles/theory.md), concurrency engineering and communication topics. Each has separate practical, scenario, interview and assessment materials. The [topic audit](TOPIC-DEPTH-AUDIT.md) remains the authoritative coverage ledger; all remaining syllabus modules still require review.

Additional design principles now has an immutable validated retry-config fixture. It demonstrates fail-fast bounds and does not rank team design quality.

UML/software modeling now includes Mermaid context, class, state and sequence views. They are proposed examples; local render validation remains pending.

Creational patterns now has a tested enum factory and validated builder fixture. Resource/plugin lifecycle behavior is outside its scope.

Remaining Phase 1 topics and Phases 2–20 are listed in the [content status](CONTENT-GENERATION-STATUS.md) and [syllabus](ROADMAP.md). Topic directories are created as substantive material is written.

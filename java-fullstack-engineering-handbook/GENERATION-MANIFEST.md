# Generation Manifest

Updated on 2026-12-08. The [phase index](PHASE-STUDY-INDEX.md) links 18 phase chapters, 18 practice guides, and 18 worked-answer files. These are phase-level lessons. Dedicated coverage and original depth criteria remain incomplete as recorded in the [topic depth audit](TOPIC-DEPTH-AUDIT.md). Use the project validation section or repository validation below to see execution scope.

## Current dedicated topic queue

**Exact next dedicated chapter:** `13-full-stack-application-integration/theory.md`.

Most recent dedicated package: [Java Collections Framework](03-advanced-java/java-collections-framework/theory.md). Practice, scenario, interview, assessment and validation records accompany the topic.

Generics now has a dedicated package with Java 21 compile/run checks, separate task and assessment answers, and documented erasure limitations. The phase remains incomplete overall; consult the audit.

Functional programming now has a Java 21 stream/collector package and executable behavior checks. Parallel performance claims remain unvalidated.

Multithreading/concurrency now has a Java 21 executor and atomic-counter fixture with bounded completion. This does not prove race freedom beyond the fixture.

Java I/O now has a bounded UTF-8 read fixture and separate lessons and solutions. File-system security and durability claims remain unverified.

JVM performance engineering now includes a percentile helper and evidence-led profiling material. The fixture itself does not measure a JVM.

Data structures and algorithms now has merge-sort, lower-bound and BFS implementations with seeded reference comparisons; broader phase coverage remains pending.

Relational database fundamentals now has a SQLite constraint/rollback fixture. Engine-specific PostgreSQL and MySQL transaction behavior remains pending.

SQL now has parameterized join/aggregate/window examples and NULL semantics checked with SQLite. Production dialect plans remain unverified.

Database internals and optimization now includes conditional updates and an SQLite index-plan fixture. PostgreSQL/MySQL storage and concurrency behavior remain to test.

PostgreSQL/MySQL now has version-sensitive isolation and operations coverage plus dialect examples. Neither server script was executed in this environment.

MongoDB now has a bounded product-document application contract and tests. Server-side validation, query plans and replica behavior remain untested.

Redis now has an implementation-independent lesson and deterministic TTL-cache fixture. Three tests pass; no Redis service behavior is claimed.

See the [phase index](PHASE-STUDY-INDEX.md), [topic depth audit](TOPIC-DEPTH-AUDIT.md) and [validation report](VALIDATION-REPORT.md).

## Opening package snapshot

### Generation manifest

Snapshot on 2026-12-08. Current phase is 1, Core Java. The completed writing batch is [Java ecosystem and architecture](01-core-java/java-ecosystem-and-architecture/README.md). Its three chapters, runnable source files, verifier, practice, interview and assessment files are indexed there. The [validation report](VALIDATION-REPORT.md) records specific execution evidence and unverified areas. Primary research used accessible OpenJDK source and vendor metadata. Direct specification HTML was inaccessible from the environment.

**Exact next file:** `01-core-java/java-programming-fundamentals/chapters/01-program-structure-types-and-operators.md`.

Remaining programming fundamentals and phases 2 through 18 are pending. See the [content ledger](CONTENT-GENERATION-STATUS.md) and [tracker](PROGRESS-TRACKER.md) for details.

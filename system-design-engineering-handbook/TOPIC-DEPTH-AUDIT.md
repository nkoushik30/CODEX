# Topic depth audit

The curriculum below preserves the original module boundaries. Each phase has study material and practice. A module listed here still needs a dedicated textbook package unless its status says a package exists. This is a conservative audit: explanations within a phase chapter count as coverage, but do not count as complete standalone module packages.

Source: [the original syllabus](ROADMAP.md).

| Phase | Syllabus module | Dedicated package status |
|---:|---|---|
| 1 | Introduction to System Design | Existing opening package. See course index for its actual scope. |
| 1 | Requirements engineering | [Requirements engineering](01-system-design-fundamentals/requirements-engineering/theory.md). Dedicated package available with 14 exercises, scenarios, assessment and verified traceability fixtures. |
| 1 | Scalability | [System Design scalability](01-system-design-fundamentals/scalability/theory.md). Dedicated package available for scale-up, scale-out, state, stage limits, partition skew, elasticity and fixed-job speedup. Capacity results are a local model. |
| 1 | Performance | [System Design performance](01-system-design-fundamentals/performance/theory.md). Dedicated package available for response and service timing, network and disk boundaries, tail latency, rates, saturation, queueing and Little’s Law. The trace is modeled. |
| 1 | Reliability and availability | [System Design reliability and availability](01-system-design-fundamentals/reliability-and-availability/theory.md). Covers the distinct service and data properties, failure domains and shared dependencies, availability arithmetic and percentages, objectives and budgets, repair measures, and separate RTO and RPO decisions. The tests verify a local model. |
| 1 | Capacity estimation | [System Design capacity estimation](01-system-design-fundamentals/capacity-estimation/theory.md). Models active users and concurrency, request rates and mix, retention and replicas, bandwidth, cache, process memory, compute, database connection limits, growth and headroom. The local tests verify estimates under the stated assumptions. |
| 2 | Networking foundations | [Networking foundations](02-networking-communication/networking-foundations/theory.md). Dedicated material includes the runnable lab, practical tasks, five scenarios, 25 interviews and separate assessment solutions. The syllabus contains additional subtopics to continue. |
| 2 | Transport protocols | [Transport protocols](02-networking-communication/transport-protocols/theory.md). Dedicated topic package includes code, practical tasks, scenarios, interviews and a separate assessment key. Further syllabus depth and integration remain pending. |
| 2 | DNS | [DNS](02-networking-communication/dns/theory.md). Dedicated package includes a lab, practice, five scenarios, 25 interviews and separate assessment solutions. Further syllabus depth remains pending. |
| 2 | HTTP and HTTPS | [HTTP and HTTPS](02-networking-communication/http-https/theory.md). Dedicated protocol and design lesson, retry/cache policy fixture, 12 tasks with answers, five scenarios, 25 interview questions and 30 assessment items with separate key. Wire-level, TLS and proxy integration remains pending. |
| 2 | Communication architectures | [Communication architectures](02-networking-communication/communication-architectures/theory.md). Dedicated request/response and messaging lesson, idempotent-consumer model, 12 tasks, five scenarios, 25 interview questions and 30 assessment items with separate solutions. Broker, durable outbox and load integration remain pending. |
| 3 | Operating systems | [Operating systems](03-operating-systems/theory.md). Dedicated OS resource lesson and capacity helper, 12 tasks, five scenarios, 25 interviews and 30 assessment items with separate answers. Target-container load validation remains pending. |
| 3 | Concurrency | [Concurrency in system design](03-concurrency/theory.md). Dedicated correctness/capacity lesson and process-local idempotent ledger, 12 tasks, five scenarios, 25 interviews and 30 assessment items with separate solutions. Durable multi-process and partition tests remain pending. |
| 3 | Java concurrency | [Java concurrency](03-java-concurrency/theory.md). Dedicated Java 21 admission/semaphore fixture, 12 tasks, five scenarios, 25 interviews and 30 assessment items with separate solutions. Multi-instance quotas and service-load behavior remain pending. |
| 3 | Practical concurrency engineering | [Practical concurrency engineering](03-practical-concurrency-engineering/theory.md). Dedicated overload and retry lesson, capped-jitter helper, 12 tasks, five scenarios, 25 interviews and 30 assessment items with solutions. Distributed fault/load validation remains pending. |
| 4 | OOP foundations | [Object-oriented design foundations](04-object-oriented-design/theory.md). Dedicated encapsulation, composition, cohesion and boundary lesson; Java lifecycle fixture, 12 tasks, five scenarios, 25 interviews and 30 assessment items plus solutions. Persistence and concurrent transition integration remain pending. |
| 4 | SOLID principles | [SOLID principles](04-solid-principles/theory.md). Dedicated five-principle lesson and composable discount-policy fixture, 12 tasks, five scenarios, 25 interviews and 30 assessment items with solutions. Future maintainability is not inferred from a local test. |
| 4 | Additional software design principles | [Additional software design principles](04-additional-software-design-principles/theory.md). Dedicated DRY/KISS/YAGNI/fail-fast lesson and Java validated retry configuration, 12 tasks, five scenarios, 25 interviews and 30 assessments with solutions. Design quality remains a contextual review, not a unit-test result. |
| 4 | UML and software modeling | [UML and software modeling](04-uml-and-software-modeling/theory.md). Dedicated view selection and modeling lesson with context/container, class, lifecycle and sequence Mermaid examples, 12 tasks, five scenarios, 25 interviews and 30 assessments with solutions. Local rendering was unavailable. |
| 5 | Creational design patterns | [Creational design patterns](05-creational-design-patterns/theory.md). Dedicated Factory/Builder/Prototype/Singleton tradeoff lesson, Java 21 construction fixture, 12 tasks, five scenarios, 25 interviews and 30 assessments with solutions. The fixture is intentionally small. |
| 5 | Structural design patterns | [Structural Design Patterns](05-structural-design-patterns/theory.md). Dedicated theory, local fixture and practice/scenario/interview/assessment package are present; see validation report for tested scope and remaining integration limits. |
| 5 | Behavioral design patterns | [Behavioral Design Patterns](05-behavioral-design-patterns/theory.md). Dedicated theory, lab and practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 5 | Enterprise application patterns | [Enterprise Application Patterns](05-enterprise-application-patterns/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 6 | LLD methodology | [Low-Level Design Methodology](06-low-level-design/methodology/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 6 | Mandatory Low-Level Design case studies | [Low-Level Design Case Studies: Parking Lot](06-low-level-design/case-studies/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 7 | Database fundamentals | [Database Fundamentals](07-database-engineering/fundamentals/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 7 | Database internals | [Database Internals](07-database-engineering/internals/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 7 | Transactions and concurrency | [Database Transactions and Concurrency](07-database-engineering/transactions-and-concurrency/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 7 | Database scaling | [Database Scaling](07-database-engineering/scaling/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 7 | Database selection | [Database Selection](07-database-engineering/selection/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 8 | Caching fundamentals | [Caching Fundamentals](08-caching-fundamentals/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 8 | Caching strategies | [Caching Strategies](08-caching-strategies/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 8 | Cache eviction algorithms | [Cache Eviction Algorithms](08-cache-eviction-algorithms/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 8 | Distributed caching | [Distributed Caching](08-distributed-caching/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 9 | Load balancing | [Load Balancing](09-load-balancing/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 9 | API architecture | [API Architecture](09-api-architecture/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 9 | Rate limiting | [Rate Limiting](09-rate-limiting/theory.md). Dedicated theory, lab and separate practice/scenario/interview/assessment files are present; see validation for tested scope and remaining integration limits. |
| 9 | Content delivery networks | [Content Delivery Networks](09-content-delivery-networks/theory.md). Dedicated CDN lesson, safe cache-key helper and tests, separate practice/scenario/interview/assessment materials and vendor/protocol references are present. No edge provider, origin, purge propagation, cache policy or regional behavior was exercised. |
| 10 | Distributed systems foundations | [Distributed Systems Foundations](10-distributed-systems-foundations/theory.md). Dedicated time/causality, failure, retry, replication, consistency and partitioning lesson; vector-clock fixture and tests; separate practical/scenario/interview/assessment materials and research sources are present. No protocol, network, durability or consensus behavior is simulated. |
| 10 | Consistency and availability | [Consistency and Availability](10-consistency-and-availability/theory.md). Dedicated consistency/SLO lesson, error-budget/series/quorum arithmetic helper and three tests, separate practice/scenario/interview/assessment materials and research references are present. No quorum protocol, correlated failure or production SLO behavior is simulated. |
| 10 | Replication | [Replication](10-replication/theory.md). Dedicated sync/async, leader/follower, RPO/RTO, failover and backup lesson; offset-based freshness router with three tests; separate practice/scenario/interview/assessment materials and database/vendor references are present. No database stream, durability or failover is simulated. |
| 10 | Distributed consensus | [Distributed Consensus](10-distributed-consensus/theory.md). Dedicated safety/liveness, Raft, quorum, term and membership lesson; single-term vote ledger with three tests; separate tasks/scenarios/interview/assessment materials and primary references are present. It is not a consensus protocol or network simulation. |
| 10 | Distributed coordination | [Distributed Coordination](10-distributed-coordination/theory.md). Dedicated locks, leases, fencing, watches and operational failure lesson; process-local token issuer with three tests; separate tasks/scenarios/interview/assessment materials and sources are present. It is not a lock service or durable distributed token source. |
| 10 | Distributed time and ordering | [Distributed Time and Ordering](10-distributed-time-and-ordering/theory.md). Dedicated wall/monotonic/logical/HLC lesson; Lamport tick/receive/tie-break lab with three tests; separate tasks/scenarios/interview/assessment materials and sources are present. No physical clock synchronization or sequencing service is implemented. |
| 10 | Data distribution | [Data Distribution](10-data-distribution/theory.md). Dedicated partition/hash/range/skew/rebalance lesson; deterministic rendezvous-hash fixture with membership tests; separate practice/scenario/interview/assessment package and database references are present. No data movement, storage or real traffic balancing is performed. |
| 10 | Distributed identifiers | [Distributed Identifiers](10-distributed-identifiers/theory.md). Dedicated UUID/ULID/Snowflake uniqueness, ordering and rollback lesson; injected-time local generator with three tests; separate tasks/scenarios/interview/assessment package and sources are present. Worker allocation and durable distributed uniqueness are not implemented. |
| 10 | Distributed transactions | [Distributed Transactions](10-distributed-transactions/theory.md). Dedicated 2PC/saga/outbox/inbox lesson; in-memory saga with reverse compensation and three tests; separate practice/scenario/interview/assessment materials and references are present. Durable journal, crash recovery and distributed atomicity are not implemented. |
| 11 | Messaging fundamentals | [Messaging Fundamentals](11-messaging-fundamentals/theory.md). Dedicated delivery/ack, ordering, retention, retry and schema lesson; in-memory redelivery/ack fixture with three tests; separate practice/scenario/interview/assessment package and broker references are present. No broker durability, replication or distributed behavior is tested. |
| 11 | Messaging patterns | [Messaging Patterns](11-messaging-patterns/theory.md). Dedicated outbox/inbox, request-reply, retry/DLQ and operations lesson; bounded exponential retry-delay helper with three tests; separate practical/scenario/interview/assessment package and sources are present. No broker scheduler, redrive or DLQ persistence is implemented. |
| 11 | Apache Kafka | [Apache Kafka](11-apache-kafka/theory.md). Dedicated topics/partitions, producer durability, consumer groups/offsets and retention lesson; local partition/offset helper with three tests; separate practical/scenario/interview/assessment materials and Kafka references are present. No broker or client is used. |
| 11 | RabbitMQ | [RabbitMQ](11-rabbitmq/theory.md). Dedicated exchanges, confirms/acks, prefetch, quorum queues and dead-letter lesson; local delivery-window fixture with three tests; separate task/scenario/interview/assessment package and broker references are present. No AMQP broker or persistence is exercised. |
| 11 | AWS messaging | [AWS Messaging](11-aws-messaging/theory.md). Dedicated service-selection lesson, Spring Boot SNS/SQS outbox/inbox example, CloudFormation template, local workflow simulation, separate tasks/scenarios/interviews/assessment and AWS references. Three simulation tests passed; Maven/AWS deployment was not run and no AWS resources were created. |
| 12 | Architecture styles | [Architecture Styles](12-architecture-styles/theory.md). Dedicated layered, modular monolith, hexagonal, microservices, event-driven, CQRS and event-sourcing comparison; weighted decision fixture has two passing tests and separate practice/scenario/interview/assessment materials. Score arithmetic does not select architecture without evidence. |
| 12 | Domain-driven design | [Domain-Driven Design](12-domain-driven-design/theory.md). Dedicated strategic/tactical design, context maps, aggregates and integration boundaries; context ownership fixture has three passing tests and separate practice/scenario/interview/assessment materials. Sample catalog is illustrative, not domain discovery. |
| 12 | Microservices architecture | [Microservices Architecture](12-microservices-architecture/theory.md). Dedicated service boundaries, data ownership, runtime, deployment and organizational operations; dependency-path/owner fixture has two passing tests and separate practice, scenarios, interviews and assessment solutions. |
| 12 | Microservices resilience patterns | [Microservices Resilience Patterns](12-microservices-resilience-patterns/theory.md). Dedicated deadlines/retries/bulkheads/circuit breakers/degradation/recovery lesson and references; three retry/deadline budget tests pass, with separate tasks, scenarios, interview bank and assessment key. |
| 12 | Advanced architectural patterns | [Advanced Architectural Patterns](12-advanced-architectural-patterns/theory.md). Dedicated CQRS/event sourcing, cells, sharding, cache, multi-region and control patterns; shard/cache helper has three passing tests and separate practice/scenario/interview/assessment material. |
| 12 | Spring Cloud implementation | [Spring Cloud Implementation](12-spring-cloud-implementation/theory.md). Dedicated config, discovery, gateway, client, resilience, security and testing lesson; three timeout-budget policy tests pass. Spring/registry/network dependencies were not run. |
| 13 | Storage systems | [Storage Systems](13-storage-systems/theory.md). Dedicated block/file/object/database, capacity, durability, operations and recovery tradeoffs; three capacity/restore tests pass, with separate practice, scenario, interview and assessment solutions. |
| 13 | Search systems | [Search Systems](13-search-systems/theory.md). Dedicated analyzers, inverted/vector/hybrid retrieval, indexing, consistency, authorization and operations; three freshness helper tests pass, with separate practice/scenarios/interviews/assessment. No search engine or relevance benchmark was run. |
| 13 | Probabilistic data structures | [Probabilistic Data Structures](13-probabilistic-data-structures/theory.md). Dedicated Bloom/HLL/Count-Min/Cuckoo design and error tradeoffs; three Bloom membership/parameter tests pass, with separate practice, scenarios, interviews and assessment solutions. No statistical FPR benchmark was run. |
| 13 | Data processing | Phase coverage. Dedicated package pending. |
| 14 | Step 1 — Clarify the problem | Phase coverage. Dedicated package pending. |
| 14 | Step 2 — Estimate scale | Phase coverage. Dedicated package pending. |
| 14 | Step 3 — Design APIs | Phase coverage. Dedicated package pending. |
| 14 | Step 4 — Design data models | Phase coverage. Dedicated package pending. |
| 14 | Step 5 — Create the baseline architecture | Phase coverage. Dedicated package pending. |
| 14 | Step 6 — Identify bottlenecks | Phase coverage. Dedicated package pending. |
| 14 | Step 7 — Scale the design | Phase coverage. Dedicated package pending. |
| 14 | Step 8 — Address reliability | Phase coverage. Dedicated package pending. |
| 14 | Step 9 — Address security | Phase coverage. Dedicated package pending. |
| 14 | Step 10 — Explain trade-offs | Phase coverage. Dedicated package pending. |
| 14 | Step 11 — Design monitoring and operations | Phase coverage. Dedicated package pending. |
| 15 | Security foundations | Phase coverage. Dedicated package pending. |
| 15 | Identity systems | Phase coverage. Dedicated package pending. |
| 15 | Cryptography fundamentals | Phase coverage. Dedicated package pending. |
| 15 | Application and infrastructure security | Phase coverage. Dedicated package pending. |
| 15 | Security architecture case studies | Phase coverage. Dedicated package pending. |
| 16 | Reliability fundamentals | Phase coverage. Dedicated package pending. |
| 16 | Failure handling | Phase coverage. Dedicated package pending. |
| 16 | Disaster recovery | Phase coverage. Dedicated package pending. |
| 16 | Deployment reliability | Phase coverage. Dedicated package pending. |
| 16 | Chaos engineering | Phase coverage. Dedicated package pending. |
| 17 | AWS cloud foundations | Phase coverage. Dedicated package pending. |
| 17 | Compute architecture | Phase coverage. Dedicated package pending. |
| 17 | Storage and database architecture | Phase coverage. Dedicated package pending. |
| 17 | Networking and edge delivery | Phase coverage. Dedicated package pending. |
| 17 | AWS observability and security | Phase coverage. Dedicated package pending. |
| 17 | AWS architecture case studies | Phase coverage. Dedicated package pending. |
| 18 | Observability | Phase coverage. Dedicated package pending. |
| 18 | Metrics and monitoring | Phase coverage. Dedicated package pending. |
| 18 | Performance engineering | Phase coverage. Dedicated package pending. |
| 18 | Load testing | Phase coverage. Dedicated package pending. |
| 18 | Site Reliability Engineering | Phase coverage. Dedicated package pending. |
| 19 | Beginner-level systems | Phase coverage. Dedicated package pending. |
| 19 | Intermediate-level systems | Phase coverage. Dedicated package pending. |
| 19 | Advanced-level systems | Phase coverage. Dedicated package pending. |
| 19 | Mandatory structure for every HLD case study | Phase coverage. Dedicated package pending. |
| 19 | Real-world architecture accuracy | Phase coverage. Dedicated package pending. |
| 20 | Interview methodology | Phase coverage. Dedicated package pending. |
| 20 | Low-Level Design interview preparation | Phase coverage. Dedicated package pending. |
| 20 | High-Level Design interview preparation | Phase coverage. Dedicated package pending. |
| 20 | Distributed systems interview preparation | Phase coverage. Dedicated package pending. |
| 20 | Mock interviews | Phase coverage. Dedicated package pending. |

## Dedicated package acceptance

Mark a module complete only after its substantive topics have researched explanations, working examples with appropriate outputs, separately solved practice, requested case scenarios, interview preparation, assessments and versioned validation. Architecture, mathematical reasoning, comparisons and troubleshooting must match the topic. Provider or language constraints must be disclosed with verified scope. Do not count reused phase exercises or sketches as new runnable capstones.

Within Distributed Systems, a [dedicated consistent-hashing chapter and verified Java fixture](10-distributed-systems/consistent-hashing.md) cover part of Data distribution. The rest of that module retains pending status.

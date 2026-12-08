# System Design Engineering curriculum

The full syllabus is below. Start with [the handbook](README.md) for written lessons and check [content status](CONTENT-GENERATION-STATUS.md) for current coverage.

## PHASE 1 — System Design Fundamentals

### Introduction to System Design

Cover:

- What System Design means.
- Why System Design is required.
- Software engineering versus System Design.
- Software architecture versus System Design.
- Low-Level Design.
- High-Level Design.
- Component design.
- Infrastructure design.
- Data architecture.
- Application architecture.
- Design constraints.
- Architectural trade-offs.
- Engineering decision-making.

### Requirements engineering

Cover:

- Functional requirements.
- Non-functional requirements.
- Business requirements.
- Technical requirements.
- User requirements.
- System constraints.
- Scope definition.
- Assumptions.
- User stories.
- Acceptance criteria.
- Requirements prioritization.
- Capacity requirements.
- Security requirements.
- Performance requirements.

### Scalability

Cover:

- Scalability fundamentals.
- Vertical scaling.
- Horizontal scaling.
- Elasticity.
- Stateless services.
- Stateful services.
- Distributed applications.
- Scaling application servers.
- Scaling databases.
- Scaling storage.
- Scaling message queues.
- Scaling caches.
- Scaling bottlenecks.
- Amdahl's Law.
- Diminishing returns.
- Scale-up versus scale-out.

### Performance

Cover:

- Latency.
- Throughput.
- Bandwidth.
- Requests per second.
- Queries per second.
- Transactions per second.
- Response time.
- Processing time.
- Network latency.
- Disk latency.
- Tail latency.
- P50 latency.
- P95 latency.
- P99 latency.
- Saturation.
- Resource utilization.
- Queueing delay.
- Little's Law and its assumptions.

### Reliability and availability

Cover:

- Reliability.
- Availability.
- Durability.
- Maintainability.
- Fault tolerance.
- Resilience.
- Redundancy.
- Recoverability.
- Single points of failure.
- Service dependencies.
- Failure domains.
- Availability calculations.
- High availability.
- Availability percentages.
- Error budgets.
- Service Level Indicators.
- Service Level Objectives.
- Service Level Agreements.
- Mean Time Between Failures.
- Mean Time To Recovery.

### Capacity estimation

Cover:

- Daily active users.
- Monthly active users.
- Concurrent users.
- Peak traffic.
- Average traffic.
- Read requests.
- Write requests.
- Read-to-write ratio.
- Requests per second estimation.
- Storage estimation.
- Bandwidth estimation.
- Memory estimation.
- Cache sizing.
- Compute sizing.
- Database connection estimation.
- Data retention estimation.
- Replication overhead.
- Growth forecasting.
- Capacity headroom.

For every calculation, explain the formula, assumptions, units, numerical example and limitations.

Do not present estimated capacity as a measured benchmark.

---

## PHASE 2 — Networking and Communication

### Networking foundations

Cover:

- OSI model.
- TCP/IP model.
- IP addressing.
- IPv4.
- IPv6.
- Subnetting.
- CIDR.
- Public IP addresses.
- Private IP addresses.
- Routing.
- Switching.
- Ports.
- Sockets.
- NAT.
- Firewalls.
- Network gateways.
- Network interfaces.
- Packet transmission.

### Transport protocols

Cover:

- TCP.
- UDP.
- TCP three-way handshake.
- Connection termination.
- Flow control.
- Congestion control.
- Packet retransmission.
- Packet loss.
- Network congestion.
- Connection-oriented communication.
- Connectionless communication.
- QUIC fundamentals.

### DNS

Cover:

- DNS architecture.
- Recursive resolvers.
- Root nameservers.
- Top-level domain nameservers.
- Authoritative nameservers.
- DNS records.
- A records.
- AAAA records.
- CNAME records.
- MX records.
- TXT records.
- DNS caching.
- Time to live.
- DNS propagation.
- DNS-based routing.
- DNS failover.
- DNS load balancing.

### HTTP and HTTPS

Cover:

- HTTP request structure.
- HTTP response structure.
- HTTP headers.
- HTTP methods.
- HTTP status codes.
- HTTP cookies.
- HTTP sessions.
- Persistent connections.
- Keep-alive.
- HTTP/1.1.
- HTTP/2.
- HTTP/3.
- Multiplexing.
- Head-of-line blocking.
- TLS.
- TLS certificates.
- TLS handshake.
- Certificate authorities.
- HTTPS termination.
- Mutual TLS.

### Communication architectures

Cover:

- REST.
- RESTful APIs.
- RPC.
- gRPC.
- Protocol Buffers.
- GraphQL.
- SOAP fundamentals.
- WebSockets.
- Server-Sent Events.
- Long polling.
- Short polling.
- Webhooks.
- Streaming APIs.
- Synchronous communication.
- Asynchronous communication.
- Request-response communication.
- Publish-subscribe communication.
- Bidirectional streaming.

For every communication mechanism, explain protocol behavior, latency, scalability, resource consumption, failure handling, security and appropriate use cases.

Generate Java and Spring Boot examples where relevant.

---

## PHASE 3 — Operating Systems, Concurrency and Parallelism

### Operating systems

Cover:

- Operating system responsibilities.
- Kernel.
- User space.
- System calls.
- Processes.
- Process lifecycle.
- Process scheduling.
- Threads.
- Thread lifecycle.
- Context switching.
- CPU scheduling.
- Virtual memory.
- Physical memory.
- Paging.
- Segmentation.
- Memory allocation.
- Stack memory.
- Heap memory.
- Filesystems.
- Disk I/O.
- File descriptors.
- Buffers.
- Memory-mapped files.
- Blocking I/O.
- Non-blocking I/O.
- Asynchronous I/O.

### Concurrency

Cover:

- Concurrency versus parallelism.
- Multithreading.
- Multiprocessing.
- Shared state.
- Race conditions.
- Critical sections.
- Mutual exclusion.
- Mutex.
- Semaphore.
- Monitors.
- Synchronization.
- Atomic operations.
- Compare-and-swap.
- Deadlocks.
- Starvation.
- Livelocks.
- Lock contention.
- Thread safety.
- Memory visibility.
- Happens-before relationships.
- Lock-free data structures.
- Concurrent data structures.
- Producer-consumer problem.
- Readers-writers problem.
- Bounded queues.

### Java concurrency

Cover:

- Thread.
- Runnable.
- Callable.
- ExecutorService.
- Thread pools.
- Future.
- CompletableFuture.
- Synchronized keyword.
- Volatile keyword.
- Atomic classes.
- ReentrantLock.
- ReadWriteLock.
- ConcurrentHashMap.
- BlockingQueue.
- CountDownLatch.
- CyclicBarrier.
- Semaphore.
- ForkJoinPool.
- Virtual threads.
- Structured concurrency concepts where supported.

### Practical concurrency engineering

Implement:

- Thread-safe counters.
- Thread-safe caches.
- Producer-consumer queues.
- Bounded blocking queues.
- Concurrent task execution.
- Parallel request processing.
- Thread pool-based servers.
- Safe resource pools.
- Deadlock detection demonstrations.
- Concurrent inventory updates.
- Atomic ticket booking operations.

Explain CPU-bound and I/O-bound workloads.

Explain why adding more threads does not always improve performance.

---

## PHASE 4 — Object-Oriented Design and Software Design Principles

### OOP foundations

Cover:

- Classes.
- Objects.
- Constructors.
- Encapsulation.
- Abstraction.
- Inheritance.
- Polymorphism.
- Interfaces.
- Abstract classes.
- Association.
- Aggregation.
- Composition.
- Dependency.
- Object collaboration.
- Object lifecycle.
- Immutability.
- Value objects.
- Entities.
- Identity.
- Object responsibility.

### SOLID principles

Cover individually:

- Single Responsibility Principle.
- Open-Closed Principle.
- Liskov Substitution Principle.
- Interface Segregation Principle.
- Dependency Inversion Principle.

For every principle, provide:

- Definition.
- Motivation.
- Incorrect implementation.
- Correct implementation.
- Complete Java code.
- UML diagram.
- Real-world application.
- Consequences of violation.
- Trade-offs.
- Situations where excessive abstraction is harmful.

### Additional software design principles

Cover:

- DRY.
- KISS.
- YAGNI.
- Separation of concerns.
- High cohesion.
- Low coupling.
- Composition over inheritance.
- Encapsulation of variation.
- Information hiding.
- Law of Demeter.
- Tell, Don't Ask.
- Principle of least knowledge.
- Dependency injection.
- Inversion of control.
- Favoring explicit dependencies.
- Designing for testability.
- Defensive programming.

### UML and software modeling

Cover:

- Class diagrams.
- Object diagrams.
- Sequence diagrams.
- Activity diagrams.
- State machine diagrams.
- Use case diagrams.
- Component diagrams.
- Deployment diagrams.
- Package diagrams.
- Relationship notation.
- Multiplicity.
- Inheritance notation.
- Interface realization.
- Aggregation.
- Composition.
- Dependency relationships.

Generate GitHub-compatible Mermaid or PlantUML source files.

Explain how to convert business requirements into object models.

---

## PHASE 5 — Design Patterns

Treat every design pattern as an individual chapter.

### Creational design patterns

Cover:

1. Singleton.
2. Factory Method.
3. Abstract Factory.
4. Builder.
5. Prototype.

### Structural design patterns

Cover:

1. Adapter.
2. Bridge.
3. Composite.
4. Decorator.
5. Facade.
6. Flyweight.
7. Proxy.

### Behavioral design patterns

Cover:

1. Chain of Responsibility.
2. Command.
3. Interpreter.
4. Iterator.
5. Mediator.
6. Memento.
7. Observer.
8. State.
9. Strategy.
10. Template Method.
11. Visitor.

### Enterprise application patterns

Cover:

- Repository pattern.
- Data Access Object pattern.
- Service Layer pattern.
- Data Transfer Object pattern.
- Unit of Work.
- Identity Map.
- Specification pattern.
- MVC.
- Front Controller.
- Dependency Injection.
- Object Pool.
- Null Object.
- Dependency Injection Container.
- Active Record.
- Data Mapper.
- Domain Model.
- Transaction Script.

For every design pattern, provide:

- Problem statement.
- Design motivation.
- Situations where the pattern is appropriate.
- Situations where it is unnecessary.
- UML class diagram.
- Sequence diagram where applicable.
- Pattern participants.
- Responsibilities of each participant.
- Complete Java implementation.
- Explanation of important code lines.
- Beginner example.
- Enterprise example.
- Spring Framework usage where applicable.
- Advantages.
- Disadvantages.
- Complexity.
- Testing strategy.
- Alternative patterns.
- Common misuses.
- Refactoring example.
- Two practical tasks per substantive subtopic.
- Interview questions.
- Key revision notes.
- Five additional real-world scenarios.

Do not recommend patterns simply because they exist.

Explain how to recognize a problem that justifies using a particular pattern.

---

## PHASE 6 — Complete Low-Level Design

### LLD methodology

Explain the complete design process:

1. Understand the problem.
2. Clarify functional requirements.
3. Identify actors and use cases.
4. Identify domain entities.
5. Identify relationships.
6. Define class responsibilities.
7. Define interfaces.
8. Select appropriate data structures.
9. Apply relevant design principles.
10. Select design patterns only when justified.
11. Create UML class diagrams.
12. Create sequence diagrams.
13. Model object state transitions.
14. Define exceptions.
15. Handle concurrency.
16. Write complete Java implementations.
17. Write unit tests.
18. Evaluate extensibility.
19. Analyze trade-offs.
20. Improve the design.

### Mandatory Low-Level Design case studies

Generate complete designs and executable Java implementations for at least the following:

1. Parking Lot System.
2. Elevator System.
3. Vending Machine.
4. Library Management System.
5. ATM.
6. Tic-Tac-Toe.
7. Snake and Ladder.
8. Chess Game.
9. Movie Ticket Booking System.
10. Train Reservation System.
11. Hotel Booking System.
12. Car Rental System.
13. Food Delivery System.
14. Ride Booking System.
15. Splitwise-style Expense Sharing System.
16. Inventory Management System.
17. Shopping Cart.
18. E-commerce Order Management System.
19. Payment Processing System.
20. Notification System.
21. Logging Framework.
22. Task Scheduler.
23. Job Scheduler.
24. Rate Limiter.
25. LRU Cache.
26. LFU Cache.
27. Key-Value Store.
28. File System.
29. Pub-Sub System.
30. Message Queue.
31. Online Examination System.
32. Restaurant Reservation System.
33. Meeting Scheduler.
34. Sports Scheduling System.
35. Digital Wallet.
36. Traffic Signal Control System.
37. Resource Pool.
38. Thread Pool.
39. In-Memory Database.
40. Workflow Engine.

For EVERY LLD problem, include:

- Problem statement.
- Functional requirements.
- Non-functional requirements.
- Scope.
- Assumptions.
- Actors.
- Use cases.
- Domain model.
- Entities.
- Value objects.
- Enumerations.
- Interfaces.
- Abstract classes where justified.
- Class responsibilities.
- Object relationships.
- Design patterns.
- UML class diagram.
- Sequence diagrams.
- State diagrams where applicable.
- Package structure.
- Complete Java implementation.
- Complete imports.
- Maven or Gradle configuration when necessary.
- Exception handling.
- Validation.
- Concurrency considerations.
- Thread-safety requirements.
- Automated unit tests.
- Test cases.
- Representative output.
- Time complexity.
- Space complexity.
- Design trade-offs.
- Extensibility discussion.
- Common mistakes.
- Alternative solutions.
- Interview explanation.
- Two practical extensions.
- Five additional design challenges.

Do not provide UML diagrams without implementation.

Do not place all responsibilities in a single class.

Do not introduce unnecessary design patterns or excessive abstraction.

---

## PHASE 7 — Database Design and Database Internals

### Database fundamentals

Cover:

- Relational databases.
- Non-relational databases.
- Database schemas.
- Tables.
- Documents.
- Key-value data.
- Wide-column databases.
- Graph databases.
- Time series databases.
- Primary keys.
- Foreign keys.
- Composite keys.
- Unique constraints.
- Referential integrity.
- Entity-relationship modeling.
- One-to-one relationships.
- One-to-many relationships.
- Many-to-many relationships.
- Normalization.
- First Normal Form.
- Second Normal Form.
- Third Normal Form.
- BCNF.
- Denormalization.

### Database internals

Cover:

- Storage engines.
- Database pages.
- Disk blocks.
- Buffer pools.
- Page cache.
- Write-ahead logging.
- Redo logs.
- Undo logs.
- Checkpoints.
- Sequential I/O.
- Random I/O.
- Row-oriented storage.
- Column-oriented storage.
- B-tree.
- B+ tree.
- Hash indexes.
- Bitmap index concepts.
- Composite indexes.
- Covering indexes.
- Inverted indexes.
- Bloom filters.
- Log-structured merge trees.
- Memtables.
- SSTables.
- Compaction.
- Tombstones.
- Query planners.
- Query optimizers.
- Query execution plans.
- Cost-based optimization.

Explain the internal working of relational and distributed NoSQL databases.

### Transactions and concurrency

Cover:

- ACID.
- Atomicity.
- Consistency.
- Isolation.
- Durability.
- Transactions.
- Commit.
- Rollback.
- Savepoints.
- Dirty reads.
- Non-repeatable reads.
- Phantom reads.
- Lost updates.
- Write skew.
- Read uncommitted.
- Read committed.
- Repeatable read.
- Serializable isolation.
- Snapshot isolation.
- MVCC.
- Row-level locks.
- Table-level locks.
- Optimistic concurrency control.
- Pessimistic concurrency control.
- Deadlocks.
- Transaction retries.

Explain differences between database implementations rather than assuming that every database implements isolation identically.

### Database scaling

Cover:

- Read replicas.
- Leader-follower replication.
- Multi-leader replication.
- Leaderless replication.
- Synchronous replication.
- Asynchronous replication.
- Replication lag.
- Failover.
- Database clustering.
- Vertical partitioning.
- Horizontal partitioning.
- Range partitioning.
- Hash partitioning.
- Directory-based partitioning.
- Database sharding.
- Shard keys.
- Hot partitions.
- Cross-shard queries.
- Cross-shard transactions.
- Resharding.
- Rebalancing.
- Distributed query execution.
- Database connection pooling.

### Database selection

Compare:

- PostgreSQL.
- MySQL.
- MongoDB.
- Cassandra.
- DynamoDB.
- Redis.
- Elasticsearch.
- OpenSearch.
- Graph database systems.
- Time series databases.

For each technology, explain:

- Data model.
- Storage architecture.
- Read behavior.
- Write behavior.
- Consistency guarantees.
- Transaction support.
- Replication.
- Scalability.
- Query capabilities.
- Operational complexity.
- Appropriate use cases.
- Inappropriate use cases.

Generate practical SQL and Java demonstrations.

---

## PHASE 8 — Caching Systems

### Caching fundamentals

Cover:

- What caching means.
- Cache hits.
- Cache misses.
- Cache hit ratio.
- Cache miss ratio.
- Cache latency.
- Cache capacity.
- Cache locality.
- Temporal locality.
- Spatial locality.
- Cache expiration.
- Time to live.
- Cache invalidation.
- Stale data.
- Cache consistency.

### Caching strategies

Cover:

- Cache-aside.
- Read-through.
- Write-through.
- Write-behind.
- Write-around.
- Refresh-ahead.
- Negative caching.
- Client-side caching.
- Server-side caching.
- Database caching.
- Distributed caching.
- CDN caching.

### Cache eviction algorithms

Cover:

- FIFO.
- LIFO where relevant.
- LRU.
- LFU.
- Random replacement.
- TTL-based expiration.
- Adaptive replacement concepts.
- Frequency-based admission policies.

For every eviction algorithm, provide:

- Internal data structures.
- Algorithm pseudocode.
- Complete Java implementation.
- Dry run.
- Time complexity.
- Space complexity.
- Test cases.
- Workload-specific trade-offs.

### Distributed caching

Cover:

- Redis architecture.
- Redis data structures.
- Redis expiration.
- Redis eviction policies.
- Redis persistence.
- Redis replication.
- Redis Sentinel.
- Redis Cluster.
- Cache sharding.
- Cache replication.
- Consistent hashing.
- Distributed cache consistency.
- Cache warmup.
- Cache penetration.
- Cache breakdown.
- Cache stampede.
- Cache avalanche.
- Hot keys.
- Big keys.
- Request coalescing.
- Probabilistic early expiration.
- Distributed locking limitations.

Implement:

- Thread-safe LRU cache.
- LFU cache.
- TTL-based cache.
- Spring Boot Redis caching.
- Product catalog caching.
- Session storage.
- Distributed rate limiting.
- Cache invalidation workflows.
- Cache stampede prevention.

Include experiments measuring cache hit ratio and latency only when execution is possible.

---

## PHASE 9 — Load Balancing, API Architecture and Rate Limiting

### Load balancing

Cover:

- Load balancer architecture.
- Layer 4 load balancing.
- Layer 7 load balancing.
- Forward proxies.
- Reverse proxies.
- Round-robin.
- Weighted round-robin.
- Least connections.
- Weighted least connections.
- Least response time.
- IP hash.
- Consistent hashing.
- Random selection.
- Power of two choices.
- Health checks.
- Session persistence.
- Sticky sessions.
- Connection draining.
- Failover.
- TLS termination.
- Global load balancing.
- Regional load balancing.

Implement representative load balancing algorithms in Java.

Configure local reverse proxies using Nginx where appropriate.

### API architecture

Cover:

- API design principles.
- REST resource modeling.
- HTTP status code selection.
- API versioning.
- Pagination.
- Offset pagination.
- Cursor pagination.
- Keyset pagination.
- Filtering.
- Sorting.
- API contracts.
- OpenAPI.
- API gateways.
- Backend for frontend.
- API composition.
- Authentication.
- Authorization.
- Request validation.
- Response validation.
- Request routing.
- Service discovery.
- API transformations.
- API caching.
- API observability.

### Rate limiting

Cover:

- Rate limiting fundamentals.
- Throttling.
- Quotas.
- Fixed-window counters.
- Sliding-window logs.
- Sliding-window counters.
- Token bucket.
- Leaky bucket.
- Burst traffic.
- Per-user limits.
- Per-IP limits.
- Per-API-key limits.
- Distributed rate limiting.
- Redis-based rate limiting.
- Atomic operations.
- Rate limiter consistency.
- HTTP 429.
- Retry-After.
- Load shedding.
- Backpressure.
- Adaptive throttling.

For every major rate-limiting algorithm, provide mathematical explanations, Java implementation, sample timelines, concurrent tests and distributed implementation considerations.

### Content delivery networks

Cover:

- CDN architecture.
- Edge locations.
- Points of presence.
- Origin servers.
- Push CDNs.
- Pull CDNs.
- Cache-control headers.
- Cache keys.
- Cache invalidation.
- Geographic routing.
- Edge caching.
- Static content delivery.
- Dynamic content acceleration.
- Signed URLs.
- Signed cookies.
- Origin protection.
- Amazon CloudFront.

---

## PHASE 10 — Distributed Systems

Treat distributed systems as a complete engineering course.

### Distributed systems foundations

Cover:

- Distributed systems definitions.
- Independent nodes.
- Network communication.
- Distributed state.
- Partial failures.
- Network partitions.
- Unreliable networks.
- Unreliable clocks.
- Asynchronous systems.
- Synchronous system assumptions.
- Failure detection.
- Heartbeats.
- Timeouts.
- Distributed coordination.
- Fallacies of distributed computing.
- Distributed system transparency.
- Scalability trade-offs.

### Consistency and availability

Cover:

- CAP theorem.
- Consistency in CAP.
- Availability in CAP.
- Partition tolerance.
- Behavior during network partitions.
- PACELC theorem.
- Strong consistency.
- Eventual consistency.
- Causal consistency.
- Sequential consistency.
- Linearizability.
- Serializability.
- Strict serializability.
- Read-your-writes consistency.
- Monotonic reads.
- Monotonic writes.
- Session guarantees.
- Tunable consistency.
- Consistency versus latency.

Explain CAP correctly.

Do not reduce CAP to a misleading statement that systems can permanently choose any two of three properties.

Explain the trade-off between consistency and availability under network partition conditions.

### Replication

Cover:

- Leader-follower replication.
- Multi-leader replication.
- Leaderless replication.
- Synchronous replication.
- Asynchronous replication.
- Replication logs.
- Replication lag.
- Read repair.
- Anti-entropy.
- Hinted handoff.
- Conflict resolution.
- Last-write-wins.
- Version vectors.
- Vector clocks.
- CRDT fundamentals.
- Quorum reads.
- Quorum writes.
- Quorum intersection.
- Sloppy quorums.
- Replication factor.
- Consistency limitations of quorum-based systems.

### Distributed consensus

Cover:

- Consensus problem.
- Safety.
- Liveness.
- Fault models.
- Crash failures.
- Byzantine failures.
- Leader election.
- Consensus quorums.
- Paxos.
- Multi-Paxos.
- Raft.
- Raft terms.
- Raft leader election.
- Raft log replication.
- Raft commit rules.
- Log consistency.
- State machine replication.
- Split-brain scenarios.
- Network partition handling.
- FLP impossibility result.
- Byzantine fault tolerance fundamentals.

Read and explain the relevant original research papers.

Do not claim that educational consensus implementations are production-ready.

### Distributed coordination

Cover:

- Distributed locks.
- Lock leases.
- Fencing tokens.
- Lock expiration.
- Clock skew.
- ZooKeeper.
- etcd.
- Distributed configuration.
- Service registration.
- Membership.
- Gossip protocols.
- Leader election.
- Coordination failure modes.

Explain why a distributed lock is not automatically equivalent to a local mutex.

### Distributed time and ordering

Cover:

- Physical clocks.
- Clock synchronization.
- Clock drift.
- Clock skew.
- Lamport logical clocks.
- Vector clocks.
- Happens-before relation.
- Causal ordering.
- Total ordering.
- Hybrid logical clocks.
- Event ordering.
- Timestamp-based conflict resolution.

### Data distribution

Cover:

- Hash functions.
- Consistent hashing.
- Hash rings.
- Virtual nodes.
- Rendezvous hashing.
- Range partitioning.
- Hash partitioning.
- Shard assignment.
- Data migration.
- Rebalancing.
- Hotspot prevention.
- Replication placement.
- Failure-domain-aware data placement.

### Distributed identifiers

Cover:

- Auto-increment identifiers.
- UUID.
- ULID concepts.
- Snowflake-style identifiers.
- Timestamp-based identifiers.
- Worker identifiers.
- Sequence counters.
- Collision probability.
- Clock rollback.
- Distributed ID generation.
- Ordering guarantees.
- Coordination requirements.

### Distributed transactions

Cover:

- Transaction coordinators.
- Two-phase commit.
- Prepare phase.
- Commit phase.
- Blocking failure scenarios.
- Three-phase commit concepts.
- Saga pattern.
- Compensating transactions.
- Transactional outbox.
- Inbox pattern.
- Idempotency keys.
- Deduplication.
- Exactly-once processing guarantees and limitations.

Provide diagrams for normal execution, node failure, network partition and recovery.

Generate deterministic local simulations where appropriate.

---

## PHASE 11 — Messaging and Event-Driven Architecture

### Messaging fundamentals

Cover:

- Messages.
- Events.
- Commands.
- Queues.
- Topics.
- Producers.
- Consumers.
- Brokers.
- Message acknowledgments.
- Message persistence.
- Message ordering.
- Message retention.
- Delivery guarantees.
- Consumer offsets.
- Consumer lag.
- Backpressure.
- Poison messages.
- Dead-letter queues.
- Retry policies.
- Exponential backoff.
- Jitter.
- Idempotent consumers.
- Duplicate message handling.

### Messaging patterns

Cover:

- Point-to-point communication.
- Publish-subscribe.
- Competing consumers.
- Request-reply.
- Fanout.
- Work queues.
- Event notification.
- Event-carried state transfer.
- Event streaming.
- Batch processing.
- Stream processing.
- Event sourcing.
- Asynchronous workflows.

### Apache Kafka

Cover:

- Kafka architecture.
- Brokers.
- Topics.
- Partitions.
- Producers.
- Consumers.
- Consumer groups.
- Offsets.
- Replication.
- Partition leaders.
- In-sync replicas.
- Producer acknowledgments.
- KRaft.
- Log segments.
- Retention policies.
- Log compaction.
- Partition assignment.
- Consumer rebalancing.
- Message ordering.
- Idempotent producers.
- Kafka transactions.
- At-least-once delivery.
- At-most-once delivery.
- Exactly-once processing semantics.
- Kafka Streams.
- Schema Registry concepts.
- Schema evolution.
- Kafka Connect.
- Consumer lag monitoring.
- Kafka failure recovery.

Explain the boundaries of Kafka's exactly-once guarantees.

### RabbitMQ

Cover:

- RabbitMQ architecture.
- Exchanges.
- Queues.
- Bindings.
- Routing keys.
- Direct exchanges.
- Topic exchanges.
- Fanout exchanges.
- Headers exchanges.
- Consumer acknowledgments.
- Publisher confirms.
- Prefetch.
- Dead-letter exchanges.
- Retry handling.
- Queue durability.
- Quorum queues.
- Message persistence.

### AWS messaging

Cover:

- Amazon SQS.
- Standard queues.
- FIFO queues.
- Visibility timeout.
- Dead-letter queues.
- Message deduplication.
- Amazon SNS.
- Amazon EventBridge.
- AWS Step Functions.
- Amazon Kinesis fundamentals.
- Amazon MSK fundamentals.

Generate complete Java and Spring Boot implementations demonstrating realistic event-driven workflows.

Include failure simulations, duplicate events, ordering issues and consumer recovery.

---

## PHASE 12 — Microservices and Software Architecture

### Architecture styles

Cover:

- Monolithic architecture.
- Modular monolith.
- Layered architecture.
- MVC.
- Clean Architecture.
- Hexagonal architecture.
- Onion architecture.
- Microservices.
- Service-oriented architecture.
- Event-driven architecture.
- Serverless architecture.
- Microkernel architecture.
- Pipe-and-filter architecture.

For every architecture, explain its components, communication flow, responsibilities, advantages, disadvantages and suitable use cases.

### Domain-driven design

Cover:

- Domains.
- Subdomains.
- Core domains.
- Supporting domains.
- Generic domains.
- Ubiquitous language.
- Bounded contexts.
- Context maps.
- Entities.
- Value objects.
- Aggregates.
- Aggregate roots.
- Domain events.
- Domain services.
- Repositories.
- Application services.
- Anti-corruption layers.

### Microservices architecture

Cover:

- Service boundaries.
- Independent deployment.
- Database per service.
- Shared database anti-patterns.
- API gateways.
- Service discovery.
- Service registration.
- Centralized configuration.
- Client-side load balancing.
- Server-side load balancing.
- Service-to-service communication.
- Distributed tracing.
- Service authentication.
- API versioning.
- Backward compatibility.
- Consumer-driven contracts.

### Microservices resilience patterns

Cover:

- Circuit breaker.
- Retry.
- Timeout.
- Bulkhead.
- Fallback.
- Rate limiter.
- Load shedding.
- Backpressure.
- Exponential backoff.
- Jitter.
- Graceful degradation.
- Retry budgets.
- Failure isolation.
- Cascading failure prevention.

### Advanced architectural patterns

Cover:

- Saga.
- Choreography.
- Orchestration.
- CQRS.
- Event sourcing.
- Transactional outbox.
- Inbox pattern.
- Change data capture.
- API composition.
- Backend for frontend.
- Strangler Fig.
- Sidecar.
- Ambassador.
- Anti-corruption layer.
- Service mesh.
- Distributed configuration.
- Cell-based architecture.
- Multi-tenant architecture.

### Spring Cloud implementation

Cover:

- Spring Cloud Gateway.
- Service discovery.
- Eureka where appropriate.
- Spring Cloud Config.
- Spring Cloud LoadBalancer.
- RestClient.
- WebClient.
- HTTP service interfaces.
- Resilience4j.
- Spring Kafka.
- Spring AMQP.
- OpenTelemetry integration.

Explain when a modular monolith is more appropriate than microservices.

Do not recommend distributed services for every application.

Generate complete practical systems demonstrating interactions between order, payment, inventory and notification services using safe simulated payment implementations.

---

## PHASE 13 — Storage, Search and Data Processing Systems

### Storage systems

Cover:

- Block storage.
- File storage.
- Object storage.
- Distributed storage.
- Distributed filesystems.
- Metadata management.
- Storage durability.
- Data replication.
- Erasure coding.
- Checksums.
- Data corruption.
- Storage consistency.
- Read-after-write consistency.
- Storage partitioning.
- Multipart uploads.
- Chunked file uploads.
- Resumable uploads.
- Presigned URLs.
- Storage lifecycle policies.
- Data deduplication.
- Content-addressable storage.

### Search systems

Cover:

- Search engine architecture.
- Document indexing.
- Tokenization.
- Normalization.
- Inverted indexes.
- Posting lists.
- Full-text search.
- Boolean queries.
- Term frequency.
- Inverse document frequency.
- TF-IDF.
- BM25.
- Search relevance.
- Ranking.
- Query processing.
- Autocomplete.
- Prefix trees.
- Fuzzy search.
- Typo tolerance.
- Search suggestions.
- Search filters.
- Faceted search.
- Search pagination.
- Elasticsearch.
- OpenSearch.
- Index shards.
- Index replicas.
- Index refresh.
- Search consistency.
- Distributed search.

### Probabilistic data structures

Cover:

- Bloom filters.
- Counting Bloom filters.
- Cuckoo filters.
- HyperLogLog.
- Count-Min Sketch.
- False positives.
- False negatives.
- Cardinality estimation.
- Approximate counting.
- Memory-accuracy trade-offs.

Provide mathematical explanations, Java implementations and workload comparisons.

### Data processing

Cover:

- Batch processing.
- Stream processing.
- MapReduce.
- Data ingestion.
- ETL.
- ELT.
- Data pipelines.
- Windowing.
- Tumbling windows.
- Sliding windows.
- Session windows.
- Event time.
- Processing time.
- Watermarks.
- Late-arriving events.
- Stateful processing.
- Checkpointing.
- Exactly-once processing boundaries.
- Apache Spark fundamentals.
- Apache Flink fundamentals.
- Real-time analytics.

---

## PHASE 14 — Complete High-Level Design Methodology

Teach a repeatable architecture design framework.

### Step 1 — Clarify the problem

Identify:

- Business objective.
- User groups.
- Main use cases.
- Functional requirements.
- Non-functional requirements.
- System boundaries.
- Explicit assumptions.
- Out-of-scope features.

### Step 2 — Estimate scale

Calculate:

- Daily active users.
- Monthly active users.
- Average requests per second.
- Peak requests per second.
- Read-to-write ratio.
- Storage requirements.
- Bandwidth requirements.
- Cache requirements.
- Concurrent connections.
- Compute capacity.
- Database connection requirements.
- Data growth.
- Replication overhead.

Explain assumptions and use consistent units.

### Step 3 — Design APIs

Provide:

- API endpoints.
- HTTP methods.
- Request schemas.
- Response schemas.
- Authentication.
- Authorization.
- Error responses.
- Idempotency.
- Pagination.
- Rate limits.
- API versioning.

### Step 4 — Design data models

Provide:

- Entity relationships.
- Database tables.
- Primary keys.
- Foreign keys.
- Indexes.
- Constraints.
- Example queries.
- Access patterns.
- Partition keys.
- Sharding strategy.
- Data retention policies.

Explain why the chosen database suits the access patterns.

### Step 5 — Create the baseline architecture

Start with the simplest architecture that satisfies the requirements.

Include:

- Clients.
- Application servers.
- Load balancers.
- Databases.
- Caches.
- Storage.
- Message queues where justified.
- Authentication components.
- Observability components.

### Step 6 — Identify bottlenecks

Analyze:

- CPU limitations.
- Memory limitations.
- Database bottlenecks.
- Network limitations.
- Storage bottlenecks.
- Lock contention.
- Hot partitions.
- Cache misses.
- Queue backlogs.
- Slow downstream dependencies.

### Step 7 — Scale the design

Introduce components only when justified.

Consider:

- Horizontal scaling.
- Read replicas.
- Sharding.
- Caching.
- Asynchronous processing.
- Load balancing.
- CDN.
- Search indexing.
- Batch processing.
- Distributed architecture.

### Step 8 — Address reliability

Explain:

- Single points of failure.
- Redundancy.
- Replication.
- Failover.
- Retry strategy.
- Timeouts.
- Circuit breakers.
- Degraded operation.
- Backup.
- Disaster recovery.
- Data recovery.

### Step 9 — Address security

Explain:

- Authentication.
- Authorization.
- Data protection.
- Encryption.
- Network isolation.
- Secret management.
- Abuse prevention.
- Rate limiting.
- Audit logging.

### Step 10 — Explain trade-offs

Compare realistic alternative architectures.

Explain:

- Simplicity versus scalability.
- Consistency versus availability.
- Latency versus durability.
- Cost versus reliability.
- Synchronous versus asynchronous processing.
- SQL versus NoSQL.
- Monolith versus microservices.
- Managed versus self-managed infrastructure.

### Step 11 — Design monitoring and operations

Include:

- Application metrics.
- Infrastructure metrics.
- Business metrics.
- Logs.
- Distributed traces.
- Alerts.
- Dashboards.
- Incident runbooks.
- Deployment strategies.
- Rollback strategies.

For every HLD case study, follow this framework completely.

---

## PHASE 15 — Security and Identity Architecture

### Security foundations

Cover:

- Confidentiality.
- Integrity.
- Availability.
- Authentication.
- Authorization.
- Identification.
- Accountability.
- Least privilege.
- Defense in depth.
- Zero-trust architecture.
- Threat modeling.
- Trust boundaries.
- Attack surface.
- STRIDE fundamentals.
- Security risk assessment.

### Identity systems

Cover:

- Session-based authentication.
- Cookie-based authentication.
- Token-based authentication.
- JWT.
- Access tokens.
- Refresh tokens.
- Token expiration.
- Token rotation.
- Token revocation.
- OAuth 2.0.
- OpenID Connect.
- Authorization code flow.
- PKCE.
- Client credentials flow.
- Single sign-on.
- Multi-factor authentication.
- Role-based access control.
- Attribute-based access control.
- Permission-based authorization.
- Identity federation.
- Service-to-service authentication.

### Cryptography fundamentals

Cover:

- Hashing.
- Checksums.
- Password hashing.
- Salting.
- Key derivation.
- Symmetric encryption.
- Asymmetric encryption.
- Digital signatures.
- Message authentication codes.
- TLS.
- Certificates.
- Key management.
- Key rotation.
- Encryption at rest.
- Encryption in transit.

### Application and infrastructure security

Cover:

- SQL injection prevention.
- Cross-site scripting prevention.
- CSRF protection.
- CORS.
- Broken access control.
- Server-side request forgery prevention.
- Input validation.
- Output encoding.
- Secure cookie configuration.
- API security.
- Secret management.
- Network isolation.
- Security groups.
- Firewalls.
- Web application firewalls.
- DDoS mitigation architecture.
- Abuse prevention.
- Security monitoring.
- Audit logs.
- Software dependency security.

Use only authorized, isolated laboratory environments for security demonstrations.

### Security architecture case studies

Design:

- Centralized authentication service.
- OAuth-based authorization platform.
- Multi-tenant identity system.
- Secure file-sharing system.
- API key management system.
- Secure payment application.
- Role-based enterprise application.
- Secure microservices communication.

---

## PHASE 16 — Reliability, Fault Tolerance and Disaster Recovery

### Reliability fundamentals

Cover:

- Availability.
- Reliability.
- Durability.
- Fault tolerance.
- Resilience.
- Failure domains.
- Single points of failure.
- Redundancy.
- Active-active architecture.
- Active-passive architecture.
- Warm standby.
- Cold standby.
- Hot standby.
- Failover.
- Health checks.
- Heartbeats.
- Failure detection.
- Graceful degradation.

### Failure handling

Cover:

- Retry strategies.
- Retry storms.
- Timeouts.
- Exponential backoff.
- Jitter.
- Circuit breakers.
- Bulkheads.
- Fallback mechanisms.
- Backpressure.
- Load shedding.
- Queue overflow.
- Cascading failures.
- Resource exhaustion.
- Thundering herd.
- Cache failure.
- Database failure.
- Network partitions.
- Dependency failure.
- Clock synchronization failures.

### Disaster recovery

Cover:

- Recovery Time Objective.
- Recovery Point Objective.
- Backup strategies.
- Full backups.
- Incremental backups.
- Differential backups.
- Snapshot-based recovery.
- Point-in-time recovery.
- Backup verification.
- Restore testing.
- Cross-region replication.
- Backup-and-restore architecture.
- Pilot light architecture.
- Warm standby architecture.
- Multi-site active-active architecture.
- Disaster recovery testing.

### Deployment reliability

Cover:

- Rolling deployments.
- Blue-green deployments.
- Canary deployments.
- Feature flags.
- Progressive delivery.
- Database migration safety.
- Backward-compatible migrations.
- Expand-contract migration pattern.
- Rollback.
- Roll-forward.
- Zero-downtime deployment constraints.

### Chaos engineering

Cover:

- Failure simulation.
- Steady-state hypotheses.
- Controlled experiments.
- Blast radius.
- Resource failure simulations.
- Network delay simulations.
- Dependency failure simulations.
- Recovery verification.

Perform experiments only in local or explicitly authorized environments.

Generate practical failure simulations using Java services and Docker Compose.

---

## PHASE 17 — Cloud Architecture and AWS System Design

### AWS cloud foundations

Cover:

- Regions.
- Availability Zones.
- Edge locations.
- Shared responsibility model.
- IAM.
- IAM roles.
- IAM policies.
- AWS Organizations fundamentals.
- Amazon VPC.
- Public subnets.
- Private subnets.
- Route tables.
- Internet Gateway.
- NAT Gateway.
- Security groups.
- Network ACLs.
- VPC endpoints.
- VPC peering.
- Transit Gateway fundamentals.

### Compute architecture

Cover:

- Amazon EC2.
- Instance types.
- Launch templates.
- Auto Scaling.
- Application Load Balancer.
- Network Load Balancer.
- Amazon ECS.
- AWS Fargate.
- Amazon EKS.
- AWS Lambda.
- Serverless computing.
- Containerized application architecture.

### Storage and database architecture

Cover:

- Amazon S3.
- Amazon EBS.
- Amazon EFS.
- Amazon RDS.
- Amazon Aurora.
- Read replicas.
- Multi-AZ deployments.
- DynamoDB.
- DynamoDB partition keys.
- DynamoDB sort keys.
- Global secondary indexes.
- DynamoDB global tables.
- Amazon ElastiCache.
- Amazon OpenSearch Service.

### Networking and edge delivery

Cover:

- Amazon Route 53.
- DNS routing policies.
- Amazon CloudFront.
- AWS Certificate Manager.
- API Gateway.
- AWS WAF.
- AWS Shield.
- PrivateLink fundamentals.

### AWS observability and security

Cover:

- Amazon CloudWatch.
- AWS CloudTrail.
- AWS Config.
- AWS KMS.
- AWS Secrets Manager.
- Systems Manager Parameter Store.
- AWS Backup.
- AWS Budgets.
- Cost Explorer.

### AWS architecture case studies

Generate complete designs for:

1. Highly available three-tier web application.
2. Horizontally scalable REST API.
3. E-commerce backend.
4. Serverless application.
5. Event-driven order processing.
6. Secure document storage platform.
7. Multi-region web application.
8. Microservices architecture on ECS.
9. Containerized application architecture on EKS.
10. Real-time notification system.
11. Distributed caching architecture.
12. Data processing pipeline.
13. Disaster recovery architecture.
14. Scalable file upload platform.
15. Multi-tenant SaaS application.

Use the AWS Well-Architected Framework pillars where relevant:

- Operational excellence.
- Security.
- Reliability.
- Performance efficiency.
- Cost optimization.
- Sustainability.

Explain cloud architecture alternatives and trade-offs.

Do not claim that adding more managed services automatically improves a design.

---

## PHASE 18 — Observability, Performance Engineering and SRE

### Observability

Cover:

- Monitoring.
- Observability.
- Metrics.
- Logs.
- Traces.
- Structured logging.
- Correlation IDs.
- Distributed tracing.
- Context propagation.
- Golden signals.
- RED method.
- USE method.
- Application performance monitoring.
- Infrastructure monitoring.
- Business metrics.
- Service dashboards.

### Metrics and monitoring

Cover:

- Counters.
- Gauges.
- Histograms.
- Summaries.
- Percentiles.
- Metric cardinality.
- Metric aggregation.
- Prometheus.
- PromQL.
- Exporters.
- Grafana.
- Alertmanager.
- OpenTelemetry.
- CloudWatch.
- Alerting strategies.
- Alert fatigue.

### Performance engineering

Cover:

- CPU profiling.
- Memory profiling.
- JVM monitoring.
- Heap dumps.
- Thread dumps.
- Garbage collection analysis.
- Database profiling.
- Query execution plans.
- Network profiling.
- I/O bottlenecks.
- Connection pools.
- Thread pools.
- Resource saturation.
- Tail latency.
- Coordinated omission in load testing.
- Performance regression testing.

### Load testing

Cover:

- Load testing.
- Stress testing.
- Spike testing.
- Soak testing.
- Capacity testing.
- Benchmarking.
- Open workload models.
- Closed workload models.
- Throughput measurement.
- Latency measurement.
- Error rate measurement.
- JMeter.
- k6.

Explain how to design reproducible performance experiments.

Never fabricate benchmark numbers.

Record hardware, software versions, workload characteristics and experimental limitations.

### Site Reliability Engineering

Cover:

- SLI.
- SLO.
- SLA.
- Error budgets.
- Availability targets.
- Incident response.
- Incident severity.
- On-call responsibilities.
- Runbooks.
- Playbooks.
- Root cause analysis.
- Blameless postmortems.
- Mean Time To Recovery.
- Mean Time To Detect.
- Operational readiness reviews.
- Capacity planning.
- Reliability improvement.

---

## PHASE 19 — Real-World System Design Case Studies

Generate complete High-Level Design documentation for at least 50 systems.

### Beginner-level systems

1. URL shortener.
2. Pastebin-style application.
3. To-do list application.
4. Employee management system.
5. File upload service.
6. Image sharing service.
7. Basic notification service.
8. Online polling system.
9. Library management platform.
10. Appointment booking system.

### Intermediate-level systems

11. Distributed rate limiter.
12. Distributed cache.
13. API gateway.
14. Distributed key-value store.
15. Distributed ID generator.
16. Message queue.
17. Publish-subscribe system.
18. Distributed job scheduler.
19. Logging platform.
20. Monitoring platform.
21. Search autocomplete.
22. Full-text search engine.
23. Distributed file storage.
24. Real-time analytics dashboard.
25. Online examination platform.
26. Online ticket booking platform.
27. E-commerce product catalog.
28. Shopping cart system.
29. Inventory management platform.
30. Payment processing platform.

### Advanced-level systems

31. WhatsApp-style messaging system.
32. Instagram-style photo-sharing system.
33. Twitter/X-style social media feed.
34. YouTube-style video platform.
35. Netflix-style video streaming platform.
36. Spotify-style music streaming platform.
37. Uber-style ride-booking platform.
38. Food delivery platform.
39. Google Drive-style file storage platform.
40. Google Docs-style collaborative editing platform.
41. Dropbox-style file synchronization system.
42. Distributed web crawler.
43. Ad serving system.
44. Recommendation system.
45. Fraud detection platform.
46. Distributed payment ledger.
47. Multi-region e-commerce platform.
48. Real-time location tracking system.
49. Multi-tenant SaaS platform.
50. Large-scale event processing platform.

Add additional systems when justified by research.

### Mandatory structure for every HLD case study

For EVERY system, provide:

1. Problem statement.
2. Business objectives.
3. Functional requirements.
4. Non-functional requirements.
5. Explicit assumptions.
6. Scope and exclusions.
7. User types.
8. Traffic estimates.
9. Requests per second calculations.
10. Peak traffic estimation.
11. Storage estimation.
12. Bandwidth estimation.
13. Cache estimation.
14. Capacity assumptions.
15. API design.
16. Request and response examples.
17. Database selection.
18. Database schema.
19. Entity-relationship diagrams.
20. Index design.
21. Partitioning strategy.
22. Baseline architecture.
23. Scaled architecture.
24. Detailed component explanations.
25. Request flow diagrams.
26. Read-path explanation.
27. Write-path explanation.
28. Caching strategy.
29. Load balancing strategy.
30. Asynchronous processing strategy.
31. Message queue design.
32. Consistency requirements.
33. Transaction handling.
34. Failure scenarios.
35. Fault tolerance.
36. Disaster recovery.
37. Security architecture.
38. Observability.
39. Performance considerations.
40. Infrastructure cost considerations.
41. Alternative architectures.
42. Architectural trade-offs.
43. Bottleneck analysis.
44. Future scaling strategy.
45. Representative implementation.
46. Testing strategy.
47. Interview explanation.
48. Possible interviewer follow-up questions.
49. Two practical implementation extensions.
50. Five additional design scenarios.

Do not force every component into every system.

For example, do not include Kafka, Redis, Kubernetes or microservices merely to make a small design appear sophisticated.

Explain why every selected component is necessary.

### Real-world architecture accuracy

When using company names:

- Explain publicly documented engineering decisions using verified sources.
- Clearly label historical architecture descriptions.
- Do not imply that an old engineering blog reflects current architecture.
- Clearly identify hypothetical architecture designs.
- Do not invent company traffic, user counts, infrastructure capacity or operating costs.
- Use explicitly stated hypothetical scale assumptions for educational calculations.

---

## PHASE 20 — System Design Interview Preparation

### Interview methodology

Teach:

- How to clarify ambiguous requirements.
- How to manage interview time.
- How to state assumptions.
- How to identify core use cases.
- How to estimate capacity.
- How to select databases.
- How to define APIs.
- How to draw architecture diagrams.
- How to identify bottlenecks.
- How to explain trade-offs.
- How to respond to changing requirements.
- How to discuss failures.
- How to defend design decisions.
- How to acknowledge uncertainty.

### Low-Level Design interview preparation

Include:

- OOP questions.
- SOLID questions.
- UML questions.
- Design pattern questions.
- Class modeling.
- Data structure selection.
- Interface design.
- Concurrency questions.
- Code extensibility.
- Unit testing.
- Complete LLD exercises.

### High-Level Design interview preparation

Include:

- Capacity estimation questions.
- Scalability questions.
- Database selection.
- Caching questions.
- Load balancing.
- Replication.
- Sharding.
- Consistency.
- Distributed transactions.
- Message queues.
- API design.
- Security.
- Reliability.
- Cloud architecture.
- Observability.
- System bottlenecks.

### Distributed systems interview preparation

Include:

- CAP theorem.
- PACELC.
- Consistency models.
- Consensus.
- Raft.
- Quorum reads and writes.
- Logical clocks.
- Distributed locking.
- Consistent hashing.
- Distributed identifiers.
- Two-phase commit.
- Saga pattern.
- Event ordering.
- Idempotency.
- Exactly-once processing limitations.

### Mock interviews

Generate at least:

- 20 beginner LLD mock interviews.
- 20 intermediate LLD mock interviews.
- 20 beginner HLD mock interviews.
- 20 intermediate HLD mock interviews.
- 20 advanced HLD mock interviews.
- 20 distributed systems scenario interviews.

For every mock interview, provide:

- Initial problem.
- Clarification questions.
- Expected reasoning.
- Time allocation.
- Expected architecture.
- Important trade-offs.
- Common mistakes.
- Follow-up questions.
- Evaluation rubric.
- Complete reference solution.

Separate beginner, fresher, intermediate and senior-level expectations.

# Java Full Stack Engineering curriculum

This is the full syllabus requested for the handbook. Follow [the handbook index](README.md) to the material already written and [the content status](CONTENT-GENERATION-STATUS.md) for current coverage.

## PHASE 1 — Core Java Fundamentals

### Java ecosystem and architecture

Cover:

- Introduction to Java.
- History and evolution of Java.
- Java platform independence.
- JDK, JRE and JVM.
- Java compilation process.
- Java bytecode.
- Java execution process.
- Class files.
- Class loaders.
- JVM runtime memory areas.
- Heap and stack memory.
- Interpreter.
- Just-In-Time compilation.
- Java garbage collection fundamentals.
- Java development environments.
- Java installation and configuration.
- Java compiler and runtime commands.
- JShell.
- Java release lifecycle.
- Long-term support versions.

### Java programming fundamentals

Cover:

- Java program structure.
- Main method.
- Keywords.
- Identifiers.
- Variables.
- Constants.
- Literals.
- Primitive data types.
- Reference data types.
- Type conversion.
- Type casting.
- Wrapper classes.
- Autoboxing and unboxing.
- Operators.
- Operator precedence.
- Arithmetic operations.
- Logical operations.
- Bitwise operations.
- Conditional statements.
- Switch statements and expressions.
- Loops.
- Nested loops.
- Break and continue.
- Methods.
- Method parameters.
- Return values.
- Method overloading.
- Variable scope.
- Static variables and methods.
- Arrays.
- Multidimensional arrays.
- Strings.
- StringBuilder.
- StringBuffer.
- Command-line arguments.
- Input and output.
- Scanner and BufferedReader.
- Packages and imports.

Explain memory behavior, execution flow and internal implementation wherever relevant.

---

## PHASE 2 — Object-Oriented Programming

Cover:

- Procedural versus object-oriented programming.
- Classes.
- Objects.
- Fields.
- Methods.
- Constructors.
- Constructor overloading.
- Constructor chaining.
- The this keyword.
- The super keyword.
- Instance initialization.
- Static initialization.
- Access modifiers.
- Encapsulation.
- Inheritance.
- Types of inheritance.
- Method overriding.
- Method overloading.
- Compile-time polymorphism.
- Runtime polymorphism.
- Dynamic method dispatch.
- Abstraction.
- Abstract classes.
- Interfaces.
- Default interface methods.
- Static interface methods.
- Functional interfaces.
- Multiple inheritance through interfaces.
- Association.
- Aggregation.
- Composition.
- Dependency relationships.
- Immutability.
- Object cloning.
- Object class methods.
- equals() and hashCode().
- toString().
- Nested classes.
- Inner classes.
- Anonymous classes.
- Enumerations.
- Records.
- Sealed classes.
- Pattern matching.
- SOLID principles.
- DRY principle.
- KISS principle.
- YAGNI principle.
- Coupling and cohesion.
- Composition over inheritance.

For every OOP concept, provide real-world examples, memory representations and Java implementations.

Include enterprise-oriented examples rather than relying exclusively on animal and vehicle examples.

---

## PHASE 3 — Advanced Java

### Exception handling

Cover:

- Exception hierarchy.
- Checked exceptions.
- Unchecked exceptions.
- Errors versus exceptions.
- Try-catch.
- Finally.
- Throw and throws.
- Custom exceptions.
- Exception propagation.
- Try-with-resources.
- Exception chaining.
- Exception handling best practices.

### Java Collections Framework

Cover:

- Collection hierarchy.
- Iterable.
- Iterator.
- ListIterator.
- List.
- ArrayList.
- LinkedList.
- Vector.
- Stack.
- Set.
- HashSet.
- LinkedHashSet.
- TreeSet.
- Queue.
- PriorityQueue.
- Deque.
- ArrayDeque.
- Map.
- HashMap.
- LinkedHashMap.
- TreeMap.
- Hashtable.
- WeakHashMap.
- IdentityHashMap.
- EnumMap.
- ConcurrentHashMap.
- Comparable.
- Comparator.
- Collections utility methods.
- Immutable collections.
- Unmodifiable collections.
- Fail-fast iterator behavior.
- Concurrent collection iteration.

Explain internal implementation of major collections, including:

- ArrayList capacity and resizing.
- LinkedList node organization.
- HashMap hashing and collision handling.
- HashMap buckets and resizing.
- TreeMap tree organization.
- PriorityQueue heap implementation.
- ConcurrentHashMap concurrency mechanisms.

Explain time and space complexity for important operations.

### Generics

Cover:

- Generic classes.
- Generic methods.
- Generic interfaces.
- Type parameters.
- Bounded types.
- Wildcards.
- Upper bounds.
- Lower bounds.
- PECS principle.
- Type erasure.
- Generic limitations.

### Functional programming

Cover:

- Lambda expressions.
- Functional interfaces.
- Predicate.
- Function.
- Consumer.
- Supplier.
- UnaryOperator.
- BinaryOperator.
- Method references.
- Optional.
- Stream API.
- Intermediate operations.
- Terminal operations.
- Map.
- Filter.
- FlatMap.
- Reduce.
- Collect.
- Grouping.
- Partitioning.
- Sorting.
- Parallel streams.
- Lazy evaluation.
- Stream optimization.

### Multithreading and concurrency

Cover:

- Processes versus threads.
- Thread lifecycle.
- Thread class.
- Runnable.
- Callable.
- Synchronization.
- Intrinsic locks.
- Race conditions.
- Critical sections.
- Deadlocks.
- Livelocks.
- Starvation.
- Volatile keyword.
- Java Memory Model.
- Happens-before relationships.
- Atomic variables.
- Lock interfaces.
- ReentrantLock.
- ReadWriteLock.
- Semaphore.
- CountDownLatch.
- CyclicBarrier.
- ThreadLocal.
- ExecutorService.
- Thread pools.
- Future.
- CompletableFuture.
- ForkJoinPool.
- Concurrent collections.
- Virtual threads.
- Structured concurrency concepts and availability.
- Concurrency debugging.

### Java I/O and additional APIs

Cover:

- File handling.
- Input streams.
- Output streams.
- Buffered streams.
- Readers and writers.
- Java NIO.
- Paths and Files.
- Channels and buffers.
- Serialization.
- Deserialization security.
- Java Date and Time API.
- Regular expressions.
- Reflection.
- Annotations.
- Annotation processing.
- Java modules.
- Networking APIs.
- HTTP Client.
- Internationalization.
- Logging.

### JVM and performance engineering

Cover:

- Class loading lifecycle.
- Bytecode verification.
- JVM memory management.
- Object allocation.
- Garbage collection algorithms.
- Supported garbage collectors.
- JIT compilation.
- Memory leaks.
- StackOverflowError.
- OutOfMemoryError.
- Heap dumps.
- Thread dumps.
- Java Flight Recorder.
- Java Mission Control.
- JVM monitoring tools.
- JVM tuning fundamentals.
- Java benchmarking using JMH.

---

## PHASE 4 — Data Structures and Algorithms Using Java

Cover:

- Time complexity.
- Space complexity.
- Big-O notation.
- Big-Theta notation.
- Big-Omega notation.
- Best, average and worst-case analysis.
- Amortized analysis.
- Arrays.
- Strings.
- Hashing.
- Frequency maps.
- Prefix sums.
- Difference arrays.
- Two pointers.
- Sliding window.
- Sorting algorithms.
- Binary search.
- Binary search on answer.
- Recursion.
- Backtracking.
- Linked lists.
- Slow and fast pointers.
- Stacks.
- Queues.
- Monotonic stacks.
- Monotonic queues.
- Heaps.
- Priority queues.
- Binary trees.
- Binary search trees.
- Tree traversals.
- Tries.
- Graph representation.
- Breadth-first search.
- Depth-first search.
- Topological sorting.
- Shortest path algorithms.
- Dijkstra's algorithm.
- Bellman-Ford algorithm.
- Floyd-Warshall algorithm.
- Disjoint Set Union.
- Minimum spanning trees.
- Greedy algorithms.
- Dynamic programming.
- Memoization.
- Tabulation.
- One-dimensional DP.
- Two-dimensional DP.
- Knapsack patterns.
- Longest common subsequence.
- Longest increasing subsequence.
- House Robber patterns.
- Take and skip approach.
- Bit manipulation.
- Interval problems.
- Segment trees and Fenwick trees as advanced topics.

For every algorithm:

- Explain the intuition.
- Explain the brute-force solution.
- Explain the optimized solution.
- Provide complete Java code.
- Explain important code lines.
- Provide a detailed dry run.
- Visualize data structure changes.
- Derive time complexity.
- Derive space complexity.
- Explain edge cases.
- Explain common interview mistakes.

Provide at least five relevant coding problems per major problem-solving pattern.

Include verified LeetCode problem links wherever applicable.

Do not invent problem numbers, titles or links.

Prioritize patterns useful for Java Full Stack technical interviews.

---

## PHASE 5 — Database Engineering

### Relational database fundamentals

Cover:

- DBMS.
- RDBMS.
- Database architecture.
- Tables.
- Rows and columns.
- Schemas.
- Data types.
- Primary keys.
- Foreign keys.
- Candidate keys.
- Composite keys.
- Unique constraints.
- Check constraints.
- Entity-relationship modeling.
- Cardinality.
- Database normalization.
- First Normal Form.
- Second Normal Form.
- Third Normal Form.
- BCNF.
- Denormalization.
- Referential integrity.

### SQL

Cover:

- DDL.
- DML.
- DQL.
- DCL.
- TCL.
- CREATE.
- ALTER.
- DROP.
- INSERT.
- UPDATE.
- DELETE.
- SELECT.
- WHERE.
- ORDER BY.
- GROUP BY.
- HAVING.
- DISTINCT.
- Aggregate functions.
- String functions.
- Date functions.
- Conditional expressions.
- CASE expressions.
- INNER JOIN.
- LEFT JOIN.
- RIGHT JOIN.
- FULL OUTER JOIN.
- CROSS JOIN.
- SELF JOIN.
- Subqueries.
- Correlated subqueries.
- Common Table Expressions.
- Recursive CTEs.
- Window functions.
- Ranking functions.
- UNION.
- UNION ALL.
- INTERSECT.
- EXCEPT.
- Views.
- Materialized views.
- Stored procedures.
- Database functions.
- Triggers.

Explain database-specific syntax differences.

### Database internals and optimization

Cover:

- ACID properties.
- Transactions.
- Commit and rollback.
- Savepoints.
- Isolation levels.
- Dirty reads.
- Non-repeatable reads.
- Phantom reads.
- Lost updates.
- MVCC.
- Database locking.
- Optimistic locking.
- Pessimistic locking.
- Deadlocks.
- Indexes.
- B-tree indexes.
- Hash indexes.
- Composite indexes.
- Covering indexes.
- Query execution plans.
- EXPLAIN.
- EXPLAIN ANALYZE.
- Query optimization.
- Connection pooling.
- Database replication.
- Partitioning.
- Sharding.
- Backups and recovery.

### PostgreSQL and MySQL

Provide complete installation, configuration and application integration guides.

Use PostgreSQL as the primary database while explaining significant MySQL differences.

### MongoDB

Cover:

- Document databases.
- Collections.
- BSON.
- CRUD operations.
- Schema design.
- Embedded documents.
- References.
- Aggregation pipeline.
- Indexing.
- Transactions.
- Replication.
- Sharding.
- Spring Boot integration.

### Redis

Cover:

- In-memory data stores.
- Redis data structures.
- Caching.
- Cache expiration.
- TTL.
- Eviction policies.
- Cache-aside.
- Write-through.
- Cache invalidation.
- Session storage.
- Distributed locking considerations.
- Rate limiting.
- Redis integration with Spring Boot.

Provide realistic sample datasets, SQL queries, representative results and database exercises.

---

## PHASE 6 — Java Backend Development Foundations

Cover:

- Client-server architecture.
- Request-response model.
- HTTP and HTTPS.
- HTTP methods.
- HTTP status codes.
- HTTP headers.
- Cookies.
- Sessions.
- Content negotiation.
- JSON.
- XML.
- REST architecture.
- RESTful API design.
- Idempotency.
- Statelessness.
- API versioning.
- Pagination.
- Filtering.
- Sorting.
- API documentation.
- OpenAPI.
- Swagger UI.
- Postman.
- cURL.
- Web servers.
- Application servers.
- Apache Tomcat.
- Embedded servers.

### JDBC

Cover:

- JDBC architecture.
- JDBC drivers.
- Database connections.
- DriverManager.
- Statement.
- PreparedStatement.
- CallableStatement.
- ResultSet.
- Parameterized queries.
- Batch operations.
- Transactions.
- Connection pooling.
- HikariCP.
- DAO pattern.
- Repository pattern.
- Resource management.
- SQL injection prevention.

### Maven

Cover:

- Maven architecture.
- Project structure.
- POM.
- Dependencies.
- Transitive dependencies.
- Dependency scopes.
- Build lifecycle.
- Build phases.
- Plugins.
- Dependency management.
- BOM.
- Maven profiles.
- Multi-module projects.
- Artifact repositories.
- Maven Wrapper.
- Dependency conflict resolution.

### Gradle

Cover:

- Gradle architecture.
- Build scripts.
- Tasks.
- Plugins.
- Dependency management.
- Gradle Wrapper.
- Multi-project builds.
- Maven versus Gradle.

### Servlet and JSP

Cover:

- Servlet architecture.
- Servlet lifecycle.
- Servlet container.
- Request and response objects.
- Filters.
- Listeners.
- Session management.
- ServletContext.
- Request dispatching.
- JSP lifecycle.
- Expression Language.
- JSTL.
- MVC architecture.
- Jakarta EE namespace migration.

Clearly explain that Servlet and JSP knowledge helps understand Java web architecture and legacy applications, but modern Spring Boot development is the primary focus.

---

## PHASE 7 — Spring Framework

Cover:

- Problems solved by Spring.
- Spring architecture.
- Spring ecosystem.
- Inversion of Control.
- Dependency Injection.
- Constructor injection.
- Setter injection.
- Field injection and its disadvantages.
- Spring IoC container.
- BeanFactory.
- ApplicationContext.
- Spring beans.
- Bean lifecycle.
- Bean scopes.
- Singleton scope.
- Prototype scope.
- Web application scopes.
- Component scanning.
- Configuration classes.
- Java-based configuration.
- XML configuration fundamentals.
- @Component.
- @Service.
- @Repository.
- @Controller.
- @Configuration.
- @Bean.
- @Autowired.
- @Qualifier.
- @Primary.
- @Value.
- Profiles.
- Property management.
- Circular dependencies.
- Dependency resolution.
- Spring Expression Language.
- Spring events.
- Application listeners.
- BeanPostProcessor.
- FactoryBean.
- Spring proxies.

### Aspect-Oriented Programming

Cover:

- Cross-cutting concerns.
- Aspects.
- Advice.
- Pointcuts.
- Join points.
- Before advice.
- After advice.
- Around advice.
- Proxy-based AOP.
- JDK dynamic proxies.
- Class-based proxies.
- Self-invocation limitations.
- Logging.
- Auditing.
- Transaction management.

### Spring MVC

Cover:

- MVC architecture.
- DispatcherServlet.
- HandlerMapping.
- HandlerAdapter.
- Controller execution.
- ViewResolver.
- Model.
- RequestMapping.
- PathVariable.
- RequestParam.
- RequestBody.
- ResponseBody.
- HTTP message converters.
- Jackson serialization.
- Request lifecycle.
- Filters versus interceptors.
- Exception handling.
- Validation.

Explain the complete internal flow of a request through Spring MVC.

---

## PHASE 8 — Spring Boot Development

Cover:

- Spring Boot architecture.
- Spring versus Spring Boot.
- Convention over configuration.
- Spring Initializr.
- Starter dependencies.
- Auto-configuration.
- Conditional annotations.
- Component scanning.
- Embedded servers.
- Spring Boot application lifecycle.
- @SpringBootApplication.
- Application properties.
- YAML configuration.
- Externalized configuration.
- Configuration precedence.
- @ConfigurationProperties.
- Environment profiles.
- Development, testing and production environments.

### REST API development

Cover:

- REST controllers.
- Request mappings.
- GET, POST, PUT, PATCH and DELETE.
- Request DTOs.
- Response DTOs.
- Entity versus DTO.
- DTO mapping.
- MapStruct.
- ResponseEntity.
- API response design.
- HTTP status code selection.
- Request validation.
- Jakarta Bean Validation.
- Custom validators.
- Global exception handling.
- @ControllerAdvice.
- @ExceptionHandler.
- Standardized error responses.
- Pagination.
- Sorting.
- Filtering.
- Search APIs.
- API versioning.
- File uploads.
- File downloads.
- Multipart requests.
- Content negotiation.
- OpenAPI integration.

### Enterprise application development

Cover:

- Layered architecture.
- Controller layer.
- Service layer.
- Repository layer.
- Domain layer.
- DTO layer.
- Mapper layer.
- Configuration layer.
- Exception layer.
- Package-by-layer architecture.
- Package-by-feature architecture.
- Transaction management.
- Database migrations.
- Flyway.
- Liquibase.
- Email integration.
- Scheduled jobs.
- Asynchronous execution.
- Event-driven application logic.
- Caching.
- Redis integration.
- WebSockets.
- Server-Sent Events.
- Spring WebFlux fundamentals.
- Blocking versus non-blocking applications.

### Production Spring Boot

Cover:

- Spring Boot Actuator.
- Health endpoints.
- Readiness and liveness.
- Micrometer.
- Application metrics.
- Structured logging.
- Logback.
- Request correlation IDs.
- Graceful shutdown.
- Environment configuration.
- Secret management.
- Production debugging.
- JVM optimization.
- Application performance.
- Native image fundamentals.

Generate complete runnable Spring Boot applications throughout this phase.

---

## PHASE 9 — Hibernate and Spring Data JPA

Cover:

- Object-relational mapping.
- ORM architecture.
- JPA versus Hibernate.
- Jakarta Persistence.
- EntityManager.
- Persistence context.
- Session.
- SessionFactory.
- Entity lifecycle.
- Transient state.
- Managed state.
- Detached state.
- Removed state.
- Dirty checking.
- Flushing.
- Entity annotations.
- @Entity.
- @Table.
- @Id.
- @GeneratedValue.
- @Column.
- Identifier generation strategies.
- Embedded objects.
- Enum mapping.
- Auditing.
- Inheritance mapping strategies.

### Entity relationships

Cover:

- One-to-one.
- One-to-many.
- Many-to-one.
- Many-to-many.
- Owning side.
- Inverse side.
- mappedBy.
- Join columns.
- Join tables.
- Cascading.
- Orphan removal.
- Unidirectional relationships.
- Bidirectional relationships.
- Lazy fetching.
- Eager fetching.

### Spring Data JPA

Cover:

- Repository interfaces.
- CrudRepository.
- JpaRepository.
- Derived query methods.
- Custom queries.
- JPQL.
- Native SQL.
- Query parameters.
- Projections.
- Specifications.
- Criteria API.
- Pagination.
- Sorting.
- Auditing.
- Transaction management.

### Performance and internal behavior

Cover:

- First-level cache.
- Second-level cache.
- Query cache.
- N+1 query problem.
- Fetch joins.
- Entity graphs.
- Batch fetching.
- Batch inserts.
- Batch updates.
- LazyInitializationException.
- Open Session in View.
- Optimistic locking.
- Pessimistic locking.
- Transaction propagation.
- Transaction isolation.
- Read-only transactions.
- Query optimization.
- Database connection management.
- Hibernate-generated SQL inspection.

For every entity mapping, provide Java entities, database schema, SQL statements and practical examples.

---

## PHASE 10 — Spring Security and Application Security

Cover:

- Authentication.
- Authorization.
- Identity management.
- Principal.
- Security context.
- SecurityContextHolder.
- AuthenticationManager.
- AuthenticationProvider.
- UserDetails.
- UserDetailsService.
- PasswordEncoder.
- BCrypt.
- Argon2 concepts.
- Spring Security architecture.
- Security filter chain.
- Security filters.
- Request authorization.
- Method-level authorization.
- Role-based access control.
- Permission-based access control.
- Form login.
- HTTP Basic authentication.
- Session-based authentication.
- Stateless authentication.
- Session management.
- Session fixation prevention.
- Logout.
- Remember-me authentication.

### JWT and token security

Cover:

- JWT structure.
- Header.
- Payload.
- Signature.
- Claims.
- Token verification.
- Access tokens.
- Refresh tokens.
- Token expiration.
- Token rotation.
- Token revocation.
- Signing algorithms.
- Symmetric and asymmetric signing.
- Token storage trade-offs.
- JWT versus sessions.
- Common JWT vulnerabilities.

### OAuth and OpenID Connect

Cover:

- OAuth 2.0.
- OpenID Connect.
- Authorization server.
- Resource server.
- OAuth client.
- Authorization code flow.
- PKCE.
- Client credentials flow.
- ID tokens.
- Access tokens.
- Social login.
- Spring Security OAuth client.
- Spring Security resource server.
- Spring Authorization Server concepts.
- Keycloak integration.
- AWS Cognito integration.

### Web application security

Cover:

- OWASP Top 10.
- SQL injection.
- Cross-site scripting.
- Cross-site request forgery.
- CORS.
- Broken access control.
- Insecure direct object references.
- Mass assignment.
- Input validation.
- Output encoding.
- Security headers.
- Content Security Policy.
- HTTPS.
- Secure cookies.
- Secret management.
- Rate limiting.
- Dependency scanning.
- File upload security.
- Audit logging.
- Secure error handling.
- Sensitive data protection.

All security demonstrations must use isolated, authorized practice environments.

Do not teach outdated Spring Security configurations as the recommended modern approach.

---

## PHASE 11 — Frontend Fundamentals

### HTML5

Cover:

- HTML document structure.
- Semantic elements.
- Headings.
- Paragraphs.
- Links.
- Images.
- Lists.
- Tables.
- Forms.
- Input types.
- Form validation.
- Audio and video.
- Accessibility.
- ARIA fundamentals.
- SEO fundamentals.
- HTML metadata.

### CSS3

Cover:

- Selectors.
- Specificity.
- Cascade.
- Inheritance.
- Box model.
- Display properties.
- Positioning.
- Flexbox.
- CSS Grid.
- Responsive design.
- Media queries.
- Units.
- Typography.
- Colors.
- CSS variables.
- Pseudo-classes.
- Pseudo-elements.
- Transitions.
- Animations.
- Responsive layouts.
- Mobile-first development.
- Tailwind CSS.
- Bootstrap fundamentals.

### JavaScript

Cover:

- JavaScript execution model.
- Variables.
- var, let and const.
- Data types.
- Type coercion.
- Equality operators.
- Operators.
- Conditional statements.
- Loops.
- Functions.
- Arrow functions.
- Scope.
- Lexical scope.
- Hoisting.
- Temporal dead zone.
- Closures.
- Objects.
- Arrays.
- Destructuring.
- Spread operator.
- Rest parameters.
- Template literals.
- Array methods.
- Map.
- Set.
- Prototypes.
- Classes.
- The this keyword.
- Call, apply and bind.
- Modules.
- Import and export.
- Error handling.
- DOM.
- Event handling.
- Event bubbling.
- Event capturing.
- Event delegation.
- Browser storage.
- Cookies.
- LocalStorage.
- SessionStorage.
- Fetch API.
- Promises.
- Async and await.
- Event loop.
- Call stack.
- Microtask queue.
- Task queue.
- Debouncing.
- Throttling.
- Browser rendering.
- Memory management.
- Web performance.

### TypeScript

Cover:

- TypeScript fundamentals.
- Static typing.
- Primitive types.
- Arrays.
- Tuples.
- Interfaces.
- Type aliases.
- Union types.
- Intersection types.
- Literal types.
- Generics.
- Enums and alternatives.
- Type narrowing.
- Type guards.
- Type assertions.
- Utility types.
- Optional properties.
- Mapped types.
- Conditional types.
- Type inference.
- Unknown versus any.
- Strict mode.
- TypeScript configuration.
- React integration.
- API response typing.

---

## PHASE 12 — React.js Development

Cover:

- React architecture.
- Declarative programming.
- Component-based development.
- JSX.
- Function components.
- Props.
- State.
- Conditional rendering.
- List rendering.
- Keys.
- Event handling.
- Component composition.
- Controlled components.
- Uncontrolled components.
- State lifting.
- One-way data flow.
- React rendering lifecycle.
- Reconciliation.
- React Fiber concepts.
- State batching.
- Rendering and commit phases.

### React hooks

Cover:

- useState.
- useEffect.
- useContext.
- useRef.
- useReducer.
- useMemo.
- useCallback.
- useLayoutEffect.
- useId.
- useTransition.
- useDeferredValue.
- Custom hooks.
- Rules of Hooks.
- Effect dependencies.
- Effect cleanup.
- Stale closures.
- Common hook mistakes.

### Application development

Cover:

- Vite setup.
- React project organization.
- React Router.
- Nested routes.
- Route parameters.
- Protected routes.
- Navigation.
- Forms.
- React Hook Form.
- Schema validation.
- Zod.
- API integration.
- Fetch API.
- Axios.
- Loading states.
- Error states.
- Empty states.
- Pagination.
- Filtering.
- Searching.
- Optimistic updates.
- File uploads.
- Error boundaries.
- Suspense.
- Lazy loading.
- Code splitting.
- Accessibility.
- Responsive design.

### State management

Cover:

- Local state.
- Shared state.
- Context API.
- Reducer-based state management.
- Redux.
- Redux Toolkit.
- Redux middleware.
- Async thunks.
- RTK Query.
- Zustand fundamentals.
- TanStack Query.
- Server state versus client state.
- Query caching.
- Query invalidation.
- Mutation handling.

### Production frontend development

Cover:

- Environment variables.
- Frontend security.
- Authentication integration.
- Authorization-aware user interfaces.
- Performance profiling.
- Preventing unnecessary re-renders.
- Memoization trade-offs.
- Bundle optimization.
- Accessibility testing.
- Build optimization.
- Frontend deployment.
- CDN integration.
- Error monitoring.

Generate complete React applications with TypeScript and realistic backend API integration.

Explain Angular fundamentals as an optional alternative, including components, services, dependency injection, routing, forms and RxJS.

---

## PHASE 13 — Full Stack Application Integration

Cover:

- Spring Boot and React architecture.
- Frontend-backend communication.
- REST API integration.
- API contract design.
- Request and response schemas.
- Authentication flows.
- Registration.
- Login.
- Logout.
- Password reset.
- Email verification.
- Access token management.
- Refresh token management.
- Role-based access control.
- Protected routes.
- CORS configuration.
- Cookie-based authentication.
- CSRF protection.
- Error handling.
- Form validation.
- Server-side validation.
- Client-side validation.
- CRUD operations.
- Search.
- Pagination.
- Filtering.
- Sorting.
- File upload and download.
- Amazon S3 integration.
- Email notifications.
- WebSockets.
- Real-time notifications.
- Payment integration using sandbox environments.
- Background jobs.
- Database migrations.
- Audit trails.
- Logging.
- Environment management.
- API testing.
- End-to-end testing.
- Full stack application deployment.

Use realistic enterprise architecture.

Demonstrate the complete flow from browser interaction through React, Spring Security, Spring MVC, service layer, repository layer and database.

Provide complete frontend and backend code.

---

## PHASE 14 — Software Testing and Quality Engineering

### Testing fundamentals

Cover:

- Unit testing.
- Integration testing.
- System testing.
- End-to-end testing.
- Acceptance testing.
- Regression testing.
- Smoke testing.
- Test pyramid.
- Test-driven development.
- Behavior-driven development.
- Test isolation.
- Test fixtures.
- Test data management.

### Java and Spring Boot testing

Cover:

- JUnit.
- Assertions.
- Test lifecycle.
- Parameterized tests.
- Exception testing.
- Mockito.
- Mocking.
- Stubbing.
- Spies.
- Argument captors.
- Verification.
- @SpringBootTest.
- @WebMvcTest.
- @DataJpaTest.
- MockMvc.
- WebTestClient.
- REST Assured.
- Testcontainers.
- Database integration tests.
- Security tests.
- Transaction testing.
- Contract testing.
- WireMock.
- Test coverage.
- JaCoCo.
- Mutation testing fundamentals.

### Frontend testing

Cover:

- Vitest.
- Jest fundamentals.
- React Testing Library.
- Component testing.
- Hook testing.
- Form testing.
- Mock Service Worker.
- API mocking.
- Playwright.
- Cypress fundamentals.
- Accessibility testing.

### Quality and performance

Cover:

- SonarQube.
- Static code analysis.
- Code smells.
- Technical debt.
- Refactoring.
- Checkstyle.
- SpotBugs.
- Dependency vulnerability scanning.
- Load testing.
- JMeter.
- k6.
- Benchmarking.
- Performance regression testing.

Explain how to integrate automated testing into CI/CD pipelines.

---

## PHASE 15 — Microservices and Distributed Systems

### Distributed systems foundations

Cover:

- Monolithic architecture.
- Modular monolith.
- Microservices architecture.
- Distributed systems.
- Service boundaries.
- Domain-driven design.
- Bounded contexts.
- Database per service.
- Network failures.
- Partial failures.
- Distributed consistency.
- CAP theorem.
- Eventual consistency.
- Strong consistency.
- Availability.
- Idempotency.
- Distributed transactions.
- Scalability.
- Horizontal scaling.
- Vertical scaling.

### Spring Cloud

Cover:

- Spring Cloud ecosystem.
- Configuration management.
- Spring Cloud Config.
- Service discovery.
- Eureka.
- API Gateway.
- Spring Cloud Gateway.
- Client-side load balancing.
- Spring Cloud LoadBalancer.
- RestClient.
- WebClient.
- HTTP service interfaces.
- OpenFeign and its current role.
- Service-to-service authentication.
- Centralized configuration.
- Distributed tracing.
- Correlation IDs.

### Resilience patterns

Cover:

- Circuit breaker.
- Retry.
- Timeout.
- Bulkhead.
- Rate limiting.
- Fallback.
- Resilience4j.
- Exponential backoff.
- Jitter.
- Retry storms.
- Graceful degradation.

### Apache Kafka

Cover:

- Event-driven architecture.
- Kafka architecture.
- Brokers.
- Topics.
- Partitions.
- Producers.
- Consumers.
- Consumer groups.
- Offsets.
- Replication.
- Leader election.
- KRaft architecture.
- Message ordering.
- Delivery semantics.
- At-most-once.
- At-least-once.
- Exactly-once guarantees and limitations.
- Kafka transactions.
- Consumer rebalancing.
- Dead-letter topics.
- Retry handling.
- Schema evolution.
- Schema Registry concepts.
- Spring Kafka.
- Kafka Streams fundamentals.

### RabbitMQ

Cover:

- Message queues.
- Exchanges.
- Queues.
- Bindings.
- Routing keys.
- Direct exchanges.
- Topic exchanges.
- Fanout exchanges.
- Headers exchanges.
- Message acknowledgments.
- Publisher confirms.
- Dead-letter exchanges.
- Retry mechanisms.
- Spring AMQP.

### Advanced microservices patterns

Cover:

- Saga pattern.
- Choreography.
- Orchestration.
- Transactional outbox.
- Change data capture.
- CQRS.
- Event sourcing.
- API composition.
- Backend for frontend.
- Strangler Fig pattern.
- Distributed caching.
- Distributed locking.
- API versioning.
- Consumer-driven contracts.
- Service mesh fundamentals.
- gRPC.
- GraphQL fundamentals.

Explain when a modular monolith is preferable to microservices.

Do not recommend microservices for every application.

Generate realistic multi-service applications with working communication and failure-handling examples.

---

## PHASE 16 — DevOps and AWS Deployment for Java Developers

### Linux and Git

Cover:

- Linux command-line fundamentals.
- File permissions.
- Processes.
- Environment variables.
- Systemd.
- SSH.
- Server administration.
- Bash fundamentals.
- Git repositories.
- Branching.
- Merging.
- Rebasing.
- Pull requests.
- Code reviews.
- Conflict resolution.
- Tags and releases.
- Branch protection.
- Git workflows.

### Docker

Cover:

- Containers versus virtual machines.
- Docker architecture.
- Images.
- Containers.
- Dockerfiles.
- Multi-stage builds.
- Docker networking.
- Volumes.
- Bind mounts.
- Docker Compose.
- Containerizing Spring Boot.
- Containerizing React.
- Database containers.
- Health checks.
- Container security.
- Docker image optimization.
- Container registries.
- Amazon ECR.

### CI/CD

Cover:

- Continuous integration.
- Continuous delivery.
- Continuous deployment.
- Jenkins.
- Jenkinsfile.
- GitHub Actions.
- Maven build pipelines.
- Frontend build pipelines.
- Automated testing.
- Code quality gates.
- Dependency scanning.
- Docker image publishing.
- Artifact management.
- Environment promotion.
- Deployment approval.
- Rollback strategies.
- AWS OIDC authentication.

### AWS fundamentals

Cover:

- AWS global infrastructure.
- IAM.
- EC2.
- VPC.
- Public and private subnets.
- Security groups.
- Internet Gateway.
- NAT Gateway.
- Route tables.
- Application Load Balancer.
- Auto Scaling.
- Route 53.
- AWS Certificate Manager.
- Amazon S3.
- CloudFront.
- Amazon RDS.
- Amazon Aurora.
- ElastiCache.
- Amazon ECS.
- AWS Fargate.
- Amazon ECR.
- Amazon EKS fundamentals.
- AWS Lambda.
- API Gateway.
- AWS Secrets Manager.
- Systems Manager Parameter Store.
- CloudWatch.
- CloudTrail.
- AWS Budgets.

### Deployment architectures

Generate complete tutorials for:

- Deploying Spring Boot on EC2.
- Deploying React using S3 and CloudFront.
- Deploying PostgreSQL using RDS.
- Deploying containerized Spring Boot using ECS.
- Deploying full stack applications with Docker Compose.
- Deploying containerized applications using Kubernetes.
- Configuring HTTPS.
- Managing domain names.
- Connecting frontend and backend securely.
- Configuring application monitoring.
- Automating deployments.

### Infrastructure and observability

Cover:

- Terraform fundamentals.
- Infrastructure as Code.
- Kubernetes fundamentals.
- Pods.
- Deployments.
- Services.
- ConfigMaps.
- Secrets.
- Ingress.
- Helm fundamentals.
- Prometheus.
- Grafana.
- OpenTelemetry.
- Distributed tracing.
- Centralized logging.
- Application monitoring.
- Alerting.
- Production troubleshooting.

Prioritize application deployment skills relevant to a Java Full Stack Developer rather than requiring complete DevOps specialization.

---

## PHASE 17 — System Design and Software Architecture

### Low-level design

Cover:

- Object-oriented design.
- UML class diagrams.
- Sequence diagrams.
- Activity diagrams.
- Use case diagrams.
- SOLID principles.
- Design principles.
- Interface segregation.
- Dependency inversion.
- Separation of concerns.
- Domain modeling.
- Entity design.
- Value objects.
- Service design.
- Repository design.

### Design patterns

Cover:

#### Creational patterns

- Singleton.
- Factory Method.
- Abstract Factory.
- Builder.
- Prototype.

#### Structural patterns

- Adapter.
- Bridge.
- Composite.
- Decorator.
- Facade.
- Flyweight.
- Proxy.

#### Behavioral patterns

- Strategy.
- Observer.
- Command.
- State.
- Template Method.
- Chain of Responsibility.
- Iterator.
- Mediator.
- Memento.
- Visitor.
- Interpreter.

For every pattern, explain:

- Problem being solved.
- Design motivation.
- UML diagram.
- Complete Java implementation.
- Real-world use case.
- Spring Framework usage where applicable.
- Advantages.
- Disadvantages.
- When not to use it.
- Alternatives.

### Software architecture

Cover:

- Layered architecture.
- MVC.
- Clean Architecture.
- Hexagonal architecture.
- Onion architecture.
- Domain-driven design.
- Modular monolith.
- Microservices.
- Event-driven architecture.
- Architectural decision records.
- Dependency management.
- API contracts.
- Domain boundaries.

### High-level system design

Cover:

- Functional requirements.
- Non-functional requirements.
- Capacity estimation.
- Throughput.
- Latency.
- Availability.
- Reliability.
- Scalability.
- Load balancing.
- Reverse proxies.
- API gateways.
- CDN.
- Caching.
- Cache invalidation.
- Database replication.
- Database sharding.
- Read replicas.
- Message queues.
- Event streaming.
- Rate limiting.
- Distributed identifiers.
- Consistent hashing.
- Search systems.
- File storage.
- Object storage.
- Monitoring.
- Disaster recovery.
- RTO and RPO.
- Security.
- Performance optimization.

### System design case studies

Generate complete design explanations for:

1. URL shortener.
2. E-commerce platform.
3. Online food delivery platform.
4. Notification system.
5. Real-time chat application.
6. Online ticket booking system.
7. Payment processing system.
8. File storage platform.
9. Job portal.
10. Social media feed.
11. Logging and monitoring system.
12. Distributed rate limiter.
13. Inventory management system.
14. Online learning platform.
15. Ride-booking platform.

For every design, include architecture diagrams, APIs, database schema, component selection, bottlenecks, trade-offs and failure handling.

---

## PHASE 18 — Capstone Projects and Interview Preparation

Generate at least 15 complete Java Full Stack projects.

Include:

1. Employee Management System.
2. Student Management System.
3. Personal Expense Tracker.
4. Library Management System.
5. Task Management Application.
6. Online Examination Platform.
7. Role-Based Authentication and Authorization System.
8. Job Portal.
9. E-commerce Application.
10. Inventory Management System.
11. Hospital Appointment Management System.
12. Real-Time Chat Application.
13. Online Learning Management System.
14. Event and Sports Scheduling Platform.
15. Event-Driven Microservices-Based E-commerce Platform.

Progress from beginner CRUD applications to advanced enterprise applications.

Every project must include:

- Business problem.
- Functional requirements.
- Non-functional requirements.
- User roles.
- User stories.
- Acceptance criteria.
- Architecture diagram.
- Entity-relationship diagram.
- Database schema.
- API documentation.
- Backend architecture.
- Frontend architecture.
- Complete Spring Boot implementation.
- Complete React implementation.
- Authentication and authorization.
- Database migrations.
- Validation.
- Global exception handling.
- Logging.
- Automated tests.
- Docker configuration.
- CI/CD pipeline.
- Deployment instructions.
- Security considerations.
- Performance considerations.
- Monitoring.
- Troubleshooting guide.
- AWS deployment where appropriate.
- Cost considerations.
- Resource cleanup.
- GitHub README.
- Representative screenshots only when actually produced.
- Resume-ready project description.
- Project-specific interview questions.

Do not fabricate project performance metrics or claim production readiness without adequate validation.

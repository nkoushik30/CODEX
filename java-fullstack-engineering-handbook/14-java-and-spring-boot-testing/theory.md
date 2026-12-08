# Java and Spring Boot Testing

Java tests should verify contracts at the narrowest useful boundary, then add integration coverage where framework wiring, serialization, persistence or security behavior matters. A fast unit test does not prove Spring configuration works; a full application context for every case makes feedback slow and brittle.

## JUnit 5 and unit tests

Use clear test names and arrange/act/assert. Parameterized tests cover multiple cases without hiding intent. Inject `Clock`, repositories and external clients through constructors so time and side effects can be controlled. Test public outcomes and invariants rather than private methods. Avoid static mutable fixtures and arbitrary sleeps. Verify negative paths and boundary values, not only the happy path.

## Spring test slices

`@WebMvcTest` loads MVC components for request mapping, validation, serialization and security filters while mocking service collaborators. `@DataJpaTest` focuses on JPA mappings/repository behavior, often with an embedded database; production database dialect behavior may still differ. `@JsonTest` targets serialization. `@SpringBootTest` loads broader application context and is appropriate for selected integration scenarios, not every unit test. Testcontainers can provide a real service where embedded substitutes diverge; isolate startup and cleanup.

## Transactions, security and asynchronous code

A test-managed transaction may roll back after the test, which can hide commit hooks or async visibility. Assert the actual transaction boundary when relevant. Security tests should verify authentication and authorization outcomes, CSRF behavior for cookie flows and object-level access. Async tests should await bounded signals rather than sleep. Use deterministic clocks, unique test data and explicit teardown. References: [JUnit 5 guide](https://junit.org/junit5/docs/current/user-guide/), [Spring Boot testing](https://docs.spring.io/spring-boot/reference/testing/index.html), [Spring MVC test](https://docs.spring.io/spring-framework/reference/testing/mockmvc.html), [Testcontainers](https://java.testcontainers.org/).

The lab is a plain JUnit 5 service test with a fake repository. It does not start a Spring context or prove MVC/JPA integration.

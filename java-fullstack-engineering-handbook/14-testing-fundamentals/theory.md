# Software Testing Fundamentals

Testing provides evidence about behavior under selected conditions; no test suite proves absence of defects. Choose test boundaries from risk and feedback speed, and make failures reproducible.

## Test levels and design

Unit tests isolate a small function/class and should be fast and deterministic. Component/integration tests verify boundaries such as persistence, HTTP contracts or framework wiring. End-to-end tests validate user journeys across a deployed-like stack but cost more and fail for more environmental reasons. A practical suite uses many focused tests, fewer boundary tests and a small set of high-value end-to-end flows; exact ratios depend on architecture.

Use arrange/act/assert, descriptive names and one behavioral reason per test. Prefer observable outcomes over private implementation details. Test equivalence classes, boundaries, invalid inputs, state transitions and failure recovery. Property-based tests generate inputs against invariants; mutation testing checks whether assertions detect deliberate faults. Mocks are useful at external boundaries but excessive mocking can reproduce implementation assumptions instead of reality.

## Reliability and isolation

Tests should not depend on execution order, wall-clock speed, shared mutable state or external services without control. Inject clocks/randomness, use temporary resources and clean up. Avoid arbitrary sleeps; synchronize on a condition with a bounded timeout. Capture seeds and environment for nondeterministic failures. A flaky test is a reliability defect in feedback and needs diagnosis, not repeated retries hiding the signal.

## Coverage and CI

Line coverage indicates execution, not assertion quality or requirement coverage. Add regression tests for confirmed defects. Separate static checks, unit tests, integration tests and packaging/build checks in CI, with clear failure ownership. Run security/performance/accessibility testing at appropriate boundaries. References: [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/), [Google Testing Blog](https://testing.googleblog.com/), [Martin Fowler: Test Pyramid](https://martinfowler.com/articles/practical-test-pyramid.html), [JaCoCo](https://www.jacoco.org/jacoco/trunk/doc/).

The lab uses dependency-free Java assertions for a deterministic policy function. It shows compile/run verification only; it does not replace JUnit or test application integration.

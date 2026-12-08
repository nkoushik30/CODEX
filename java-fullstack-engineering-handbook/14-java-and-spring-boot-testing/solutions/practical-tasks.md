# Java and Spring Boot Testing practical task solutions

1. **Expected approach:** Use JUnit with a fake/strict repository port and assert invalid input throws without interaction.
2. **Expected approach:** Use WebMvcTest for MVC/security serialization boundary; DataJpaTest for repository mappings; full context for selected integrations.
3. **Expected approach:** Avoid relying only on test-managed rollback; assert after explicit commit/new transaction when required.
4. **Expected approach:** Inject Clock and fixed clock instead of sleeping or reading system time.
5. **Expected approach:** Exercise MVC binding/validation and assert status, stable error schema and field details.
6. **Expected approach:** Test authenticated cookie request with and without CSRF token.
7. **Expected approach:** Run targeted real service contract tests with deterministic startup and cleanup.
8. **Expected approach:** Await a bounded completion signal or latch rather than arbitrary delay.
9. **Expected approach:** Use unit/slice tests for local behavior; reserve full context for wiring needs.
10. **Expected approach:** Use production-compatible DB container where embedded database semantics differ.
11. **Expected approach:** Assert allowed owner and denied cross-user/resource cases.
12. **Expected approach:** Plain service JUnit test covers port-level behavior, not Spring MVC/JPA/security integration.

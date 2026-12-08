# Aspect-Oriented Programming practical task solutions

1. **Expected approach:** Match a stable service boundary, inspect the effective proxy and test that intended methods are intercepted exactly once.
2. **Expected approach:** Call an advised method through the bean proxy and compare with an internal self-call; refactor the boundary if advice must apply.
3. **Expected approach:** Document framework rollback rules and test commit/rollback outcomes for each exception class.
4. **Expected approach:** Preserve return values/exceptions, use low-cardinality labels and avoid recording sensitive arguments.
5. **Expected approach:** Use advice for coarse policy but enforce resource ownership in the use case/data access boundary.
6. **Expected approach:** Specify order and test nested transaction/security/metrics behavior, including failure paths.
7. **Expected approach:** Evaluate runtime flexibility, build complexity, proxy limitations, debugging and deployment constraints.
8. **Expected approach:** Use an interceptable public boundary or explicit composition; verify framework/proxy mechanism.
9. **Expected approach:** Compare explicit implementation, call graph clarity, defect rate and testing overhead on representative code.
10. **Expected approach:** Do not accidentally mask the target outcome; define suppression/propagation policy and test it.
11. **Expected approach:** Sample or aggregate, keep labels bounded and measure overhead against latency SLO.
12. **Expected approach:** It verifies explicit timing wrapper output and exception propagation only; it is not Spring proxy/AOP behavior.

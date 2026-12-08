# SOLID practical answers

1. Pricing policy, persistence, payment side effect, messaging and HTTP mapping change for different reasons.
2. Introduce a stable policy contract only if rules vary; inject one strategy and keep checkout flow stable.
3. Contract cases include bounds, zero/negative subtotal and deterministic result; reject invalid policy output.
4. Subclass rejects an input base contract accepts, violating substitution expectations.
5. Define read/write/query capabilities needed by each consumer; avoid unused methods.
6. Domain policy depends on repository port; infrastructure adapter implements it.
7. Direct dependency is simpler unless alternative behavior/test boundary/change axis warrants interface.
8. Make operations explicit or supply composable policy; avoid invalid flag combinations.
9. Measure coupling/change cost; narrow or remove abstraction if not stable/useful.
10. Keep old adapter contract, add new implementation, run contract/integration tests, switch via injection/config and retire safely.
11. Group behavior by invariant/reason to change, not method count.
12. Name expected future changes, abstraction cost, extension test and reversibility.

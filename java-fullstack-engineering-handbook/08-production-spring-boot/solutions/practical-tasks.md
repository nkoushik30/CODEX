# Production Spring Boot practical task solutions

1. **Expected approach:** Bind properties, validate required values/bounds and obtain secrets from managed deployment bindings.
2. **Expected approach:** Liveness reflects process health; readiness reflects serving capacity and essential dependencies with bounded checks.
3. **Expected approach:** Stop admission, drain in-flight requests and close owned resources within a tested deadline.
4. **Expected approach:** Expose only required endpoints behind network and security controls; never expose env/config indiscriminately.
5. **Expected approach:** Derive pool/thread/client limits from DB and request concurrency budgets; monitor saturation and waits.
6. **Expected approach:** Expand schema, backfill, roll compatible app versions, verify, then contract in a later deployment.
7. **Expected approach:** Use structured events, correlation and bounded metric labels; redact identifiers/secrets.
8. **Expected approach:** Make environment activation explicit and keep business behavior consistent across profiles.
9. **Expected approach:** Degrade gracefully for nonessential dependency; keep readiness tied to actual ability to serve required operations.
10. **Expected approach:** Build once, scan/sign/attest as policy requires, and promote same artifact bytes through environments.
11. **Expected approach:** Exercise deployment config, probe semantics, dependency outage and bounded shutdown in container/deployment tests.
12. **Expected approach:** Static text checks only; no Boot auto-configuration, endpoint security or server health semantics were run.

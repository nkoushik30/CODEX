# Design Patterns in Java practical task solutions

1. **Solution:** Apply when many optional fields/invariants need readable immutable construction; validate at build.
2. **Solution:** Strategy selects algorithm; State ties behavior to lifecycle transitions.
3. **Solution:** Use Adapter and preserve error/resource/identity semantics.
4. **Solution:** Wrap contract consistently, avoid duplicate registration and preserve exceptions.
5. **Solution:** Use injected scoped dependency or immutable shared instance; state lifecycle/thread safety.
6. **Solution:** Use Composite only when leaves/groups share safe contract and access checks remain correct.
7. **Solution:** Capture immutable parameters, idempotency, deadline and failure behavior.
8. **Solution:** Define sync/async, order, exceptions, backpressure and subscriber lifecycle.
9. **Solution:** Do so when variations are stable and behavior belongs to type; retain simple switch for small closed cases.
10. **Solution:** Centralize varying construction and reject invalid/unknown requests explicitly.
11. **Solution:** Assert behavior and edge conditions without testing class names.
12. **Solution:** Record design force, simpler alternative, complexity and reversal path.

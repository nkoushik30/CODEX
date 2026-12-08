# Architecture styles assessment answer key

1. **Expected answer:** Constraints and conventions for component structure and interaction.
2. **Expected answer:** Horizontal separation such as presentation, application/domain and infrastructure.
3. **Expected answer:** Single deployable with explicit internal module boundaries.
4. **Expected answer:** Independent ownership/deployment at cost of network and operational complexity.
5. **Expected answer:** Domain core isolated from external adapters through ports.
6. **Expected answer:** Stable interface describing a domain-facing capability.
7. **Expected answer:** Implementation translating external technology to/from a port.
8. **Expected answer:** Asynchronous decoupling and fanout with eventual consistency and delivery concerns.
9. **Expected answer:** Separate command and query models/paths when justified.
10. **Expected answer:** Persist domain events as canonical state history.
11. **Expected answer:** No; events form the authoritative state transition history.
12. **Expected answer:** Delay before derived read model reflects committed events.
13. **Expected answer:** Context, decision, alternatives, consequences, assumptions and revisit triggers.
14. **Expected answer:** Enforceable module boundaries with simpler deployment and local transactions.
15. **Expected answer:** When independent change, scale, security or ownership outweighs distributed costs.
16. **Expected answer:** Domain boundary with a consistent model and language.
17. **Expected answer:** Reveals runtime units, networks, placement and operational boundaries.
18. **Expected answer:** Replicas/projections converge after asynchronous propagation, not immediately.
19. **Expected answer:** Automated/measured check of an architectural property over time.
20. **Expected answer:** Creates hidden coupling and ambiguous ownership across modules/services.
21. **Expected answer:** Test risky quality attribute in measurable vertical slice/experiment.
22. **Expected answer:** Managed scaling/execution for supported workload shapes.
23. **Expected answer:** Cold starts, state, quotas, observability and vendor-specific constraints.
24. **Expected answer:** Improvement in one property with cost or degradation in another.
25. **Expected answer:** Only transparent weighted comparison arithmetic, not actual architecture quality.
26. **Expected answer:** Begin with a modular monolith; name module boundaries and migration triggers.
27. **Expected answer:** Keep policy inward with ports; adapters implement database and HTTP concerns.
28. **Expected answer:** Layered emphasizes horizontal separation; hexagonal centers domain and adapters. State complexity/context.
29. **Expected answer:** Require independent release/scale/security/team need and validate operational readiness.
30. **Expected answer:** Specify event identity, schema, duplicate, ordering, replay and projection-lag contracts.

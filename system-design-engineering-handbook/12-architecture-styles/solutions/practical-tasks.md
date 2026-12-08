# Architecture styles practical task solutions

1. **Solution:** Begin with a modular monolith; name module boundaries and migration triggers.
2. **Solution:** Keep policy inward with ports; adapters implement database and HTTP concerns.
3. **Solution:** Layered emphasizes horizontal separation; hexagonal centers domain and adapters. State complexity/context.
4. **Solution:** Require independent release/scale/security/team need and validate operational readiness.
5. **Solution:** Specify event identity, schema, duplicate, ordering, replay and projection-lag contracts.
6. **Solution:** Separate models only for divergent write/read needs; define projection ownership and freshness SLO.
7. **Solution:** Require audit/history/domain replay need and budget for schema evolution, snapshots, correction.
8. **Solution:** Show components, boundaries, data stores, sync/async edges, trust zones and deployment units.
9. **Solution:** Include context, decision, alternatives, consequences, assumptions and revisit condition.
10. **Solution:** Enforce API ownership, no cross-module table writes and dependency checks.
11. **Solution:** Map timeouts, partial failures, retries, queues and degraded behavior per boundary.
12. **Solution:** Test highest-risk attribute with measurable thresholds in a vertical slice or load/fault exercise.

# Phase 17 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Begin with a DB-backed design and characterize lookup plans, pooling and concurrency. Add cache to eligible display reads if measured demand justifies it, with key scope and invalidation. Keep reserve at the authoritative atomic update. Test catalog restore and use a stable operation key if retry can cause repeated effects. A projection improves read isolation but introduces replay, materialization and lag workloads.

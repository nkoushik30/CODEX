# Phase 8 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use an origin-specific admission limit at or below validated residual capacity, prioritize critical traffic and reject or degrade lower value reads. If a safe stale copy is available, serve it only within declared freshness; access control and revocation decisions may require current authority. Add a protected rebuild ramp, compare p99 and origin rejects and avoid releasing all pending callers together.

# Phase 9 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use per-tenant buckets with refill `100/60 ≈ 1.667/s` and capacity 10. Add a global database concurrency/admission limit sized against observed service time and safe pool occupancy. Authenticate tenancy before selecting a bucket. Decide whether an unreachable central limiter fails closed or uses conservative local fallback depending on cost and availability. Test recovery as well as the steady-state rate.

# Rate Limiting scenario solutions

## Scenario 1

Use sliding/token-bucket algorithm or accept/document boundary semantics and size capacity.
## Scenario 2

Coordinate shared atomic state or allocate per-node budget that respects total target.
## Scenario 3

Classify endpoints and fail-open/closed intentionally; keep control-plane access available while protecting costly operations.
## Scenario 4

Return Retry-After and use exponential backoff/jitter; monitor retry amplification.
## Scenario 5

Prefer authenticated tenant/user identity or combine keys/quotas; IP is coarse fallback.

# HTTP and HTTPS scenarios

For each case, draw request paths, failure boundaries and telemetry. Consult [reference responses](solutions/scenarios.md).

## HTTP-01 · Duplicate payment after timeout
A client times out after submitting a payment and retries. Design a safe recovery contract, including concurrent duplicate requests and ambiguous outcomes.

## HTTP-02 · Retry storm
An upstream returns 503 during a partial outage. Many callers retry independently. Bound amplification and restore service while meeting a caller deadline.

## HTTP-03 · Cross-user cache leak
A CDN serves one user's response to another. Inspect Cache-Control, Authorization, cookies, Vary and cache key; produce a test matrix and containment plan.

## HTTP-04 · TLS rotation outage
Some older clients reject a newly deployed certificate chain. Plan a diagnosis and staged rotation with measurable rollback criteria.

## HTTP-05 · Slow response budget
A request fans out to three dependencies and misses the end-user deadline. Divide the deadline, propagate cancellation, and decide whether partial responses are valid.

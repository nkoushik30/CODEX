# Additional design principles scenario responses

## DESIGN-01
If policies have independent owners/change schedules, separate implementations and tests. Share only stable common semantics and avoid forcing coordinated deployment.

## DESIGN-02
Treat retries as an explicit requirement with safe method/idempotency, deadline, budget, jitter and observability. Remove only unnecessary retry behavior, not resilience contract.

## DESIGN-03
Reject malformed request with bounded client error before side effects; reserve process fail-fast for invalid startup/system invariants.

## DESIGN-04
Encapsulate unstable internals, but retain simple read-only value composition where it is clear. Measure change coupling rather than mechanically forwarding every access.

## DESIGN-05
Replace packed integer with validated immutable fields and units; test bounds and overflow-safe calculation. Clarity reduces configuration error.

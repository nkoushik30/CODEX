# Java concurrency scenario responses

## JCONC-01
Use a DB-specific semaphore/connection pool cap, bounded queue/rejection, propagated deadline and load shedding. Virtual threads do not increase DB service capacity; observe wait/active connections.

## JCONC-02
Acquire an AutoCloseable permit and use try-with-resources, releasing exactly once on all return/failure paths. Test exceptions and saturation recovery.

## JCONC-03
Avoid blocking a worker on child work submitted to same bounded pool. Compose asynchronously on explicit executor, increase structured capacity only if justified, and test saturation/deadlines.

## JCONC-04
Local future cancellation cannot roll back a remote commit. Use idempotency keys, operation status lookup and compensating workflow if business semantics require it.

## JCONC-05
Stop new requests, drain within deadline, persist accepted async work before acknowledging, cancel or recover remaining tasks and expose shutdown metrics.

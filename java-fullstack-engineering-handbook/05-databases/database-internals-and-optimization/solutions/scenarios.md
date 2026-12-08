# Database internals and optimization scenario answers

## DBI-01
Inspect actual plan/rows, predicate/index expression match, selectivity, statistics and table size. A sequential scan can be cheapest for broad queries; test on realistic data.

## DBI-02
Limit report snapshot duration, page work, use replica/snapshot strategy where appropriate and monitor oldest transaction/vacuum lag. Preserve report consistency requirements.

## DBI-03
Pool growth increases simultaneous DB work, locks, cache contention and queueing. Measure active/waiting connections, DB CPU/locks and request tails; cap at useful concurrency.

## DBI-04
Compare plans for representative binds; refresh stats or use engine-specific plan controls only after evidence. Consider separate query shape for materially different selectivity.

## DBI-05
Do not call remote payment inside retryable database transaction without idempotency. Use durable payment operation key/outbox/saga and reconcile external outcome.

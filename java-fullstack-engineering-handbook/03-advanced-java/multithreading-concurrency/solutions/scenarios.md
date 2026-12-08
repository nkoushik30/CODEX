# Java concurrency scenario responses

## CONC-01
Protect the account-pair invariant with a transaction or coordinated lock protocol. Lock accounts in stable ID order to prevent cycles; validate sufficient balance and commit both changes atomically. Test opposing transfers concurrently and reconcile ledger totals.

## CONC-02
Publish immutable configuration through a volatile/atomic reference or lock; readers must use the same publication contract. Avoid mutating a shared object in place without coordination.

## CONC-03
Bound queue and inflight work; reject or apply backpressure before deadlines expire. Propagate remaining time and monitor queue age, rejection and saturation. Avoid retries that add load.

## CONC-04
Use finite I/O deadlines and cooperative interrupt handling, stop intake, cancel tasks, await a bounded grace period and report incomplete cleanup. Do not block shutdown indefinitely.

## CONC-05
Virtual threads reduce the cost of blocking thread representation but not database connections or query capacity. Add semaphore/connection-pool limits and test saturation, cancellation and per-request budgets.

# Object-oriented design scenario responses

## OOD-01
Encapsulate status and expose confirm/cancel operations with legal transition checks; persistence layer enforces durable concurrency with version/transaction.

## OOD-02
Depend on a narrow storage port with explicit idempotency/error/consistency contract; implement each adapter independently and run shared contract tests.

## OOD-03
Separate domain policy from payment, persistence, notification and HTTP mapping. Define transaction/outbox boundaries so remote effects are not falsely atomic with DB commit.

## OOD-04
Keep direct concrete classes absent meaningful substitution. Add abstraction where behavior varies, tests need a stable seam, or module boundaries warrant it.

## OOD-05
Prefer immutable snapshots or single-owner confinement; otherwise coordinate compound updates and publication. Test concurrency and avoid sharing mutable transaction-scoped instances.

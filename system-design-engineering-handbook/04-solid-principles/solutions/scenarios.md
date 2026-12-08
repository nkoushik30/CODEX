# SOLID principles scenario responses

## SOLID-01
Place pricing policy with a cohesive domain owner and expose a meaningful strategy only if rules vary. Route callers through the same invariant-bearing operation; test contract and migration.

## SOLID-02
Do not hide retries in a subtype if base contract promises one attempt or idempotent behavior. Make retry explicit in a policy/decorator with bounded semantics and shared contract tests.

## SOLID-03
Separate read/query and mutation capabilities based on consumer needs. Adapters implement only contracts they support; preserve failure and consistency semantics.

## SOLID-04
Replace framework with direct policy injection or concrete function. Keep extension seam only when likely variation pays for its maintenance cost.

## SOLID-05
Extract a repository port that states transaction and consistency behavior; inject SQL adapter. Keep business rule independent while avoiding abstraction that hides important query guarantees.

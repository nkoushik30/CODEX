# Phase 9 practice

Read the [phase chapter](README.md).

## Guided exercise

Inspect the catalog's table migration and JPA entity. Map the primary key, unique SKU and numeric type constraints. In an integration test check that duplicates fail at persistence and no extra record is committed. Observe SQL locally with safe fixture data if diagnosing query count.

## Independent exercise

Design `Order` and `OrderLine` with page lists and detail reads. Keep public payload independent of associations and test N+1 under 50 orders. Specify rollback behavior on a stale version.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

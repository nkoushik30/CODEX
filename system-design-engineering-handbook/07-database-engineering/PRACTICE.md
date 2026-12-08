# Phase 7 practice

Read the [phase chapter](README.md).

## Guided exercise

Create orders with realistic customer skew in a test database. Inspect `EXPLAIN (ANALYZE, BUFFERS)` before and after indexing customer plus time. Compare actual row counts with estimates, sort use and write maintenance costs. A tiny fixture can legitimately prefer sequential scan.

## Independent exercise

Two requests see `balance=100` and try to reserve 80 each. Show a correct single statement update and a multi-row transfer plan. Define failure codes without silently swallowing a serialization failure.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

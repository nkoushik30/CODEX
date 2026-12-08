# Database internals and optimization scenarios

## DBI-01 · Index ignored
An index exists but planner scans the table. Compare selectivity, stats, expression shape and actual cost.

## DBI-02 · Long transaction storage growth
Vacuum/cleanup cannot reclaim old row versions while a report transaction runs for hours. Bound snapshot lifetime.

## DBI-03 · Connection pool escalation
Increasing pool size raises latency and deadlocks. Find contention and useful concurrency.

## DBI-04 · Read-only plan regression
Parameter distribution shifts and one prepared query becomes slow. Diagnose selectivity-sensitive plan behavior.

## DBI-05 · Retry deadlock duplicates payment
Whole transaction retries after deadlock but invokes payment API twice. Separate atomic boundary.

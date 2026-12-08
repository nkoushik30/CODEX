# ML Data Engineering scenario solutions

## Scenario 1

Deduplicate by a stable event key and reconcile before aggregation; measure duplicate rate and verify retries do not alter totals.
## Scenario 2

Isolate the backfill, bound its resources, use a stable source watermark and compare output before atomically publishing it.
## Scenario 3

Detect semantic schema drift with timezone/unit checks; version and normalize timestamps explicitly, then rebuild affected partitions.
## Scenario 4

Gate on cohort/label coverage as well as volume; investigate source filters and split construction before training.
## Scenario 5

Preserve event availability/effective timestamps and define whether historical dataset replay uses original knowledge time or corrected truth; keep evaluation policy consistent.

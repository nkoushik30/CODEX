# Polars practical answers

1. Eager executes each operation; lazy builds a plan until collect/sink.
2. Use scan source, select columns and filter before expensive aggregation when semantics allow.
3. Compare predicate/projection pushdown and plan operators; optimization is engine/version-dependent.
4. Inspect schema and use strict cast/reject policy for invalid values.
5. Configure group behavior and document whether null users are a group or rejected.
6. Use supported validation/unique-key checks, compare counts and carry IDs.
7. Distinguish floating NaN from Polars null; test explicit is_nan/is_null policy.
8. Use sink/streaming-compatible ops and confirm execution mode; measure actual process RSS.
9. Assert schema, missing values, row order/key and whether conversion materializes.
10. Create leakage-safe split first and fit learned transforms only on training subset.
11. Inspect plan and materialize once at needed boundary; avoid collect inside loops.
12. Lock dependency and compare outputs, schema and plans under supported versions.

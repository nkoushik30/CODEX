# SQL scenario responses

## SQL-01
Move right-side predicate into ON when it constrains matches but must preserve left rows; test customers with zero and filtered-out orders.

## SQL-02
Aggregate line items per order before joining customer/order totals, or query directly at line-item grain; assert known totals with multiple lines.

## SQL-03
Values use prepared parameters; identifiers/order directions must map through fixed allowlist to known SQL fragments. Never accept arbitrary syntax.

## SQL-04
Use total order `(timestamp, unique_id)` and keyset cursor carrying both; define snapshot/consistency behavior as concurrent inserts occur.

## SQL-05
Inspect actual plan, row estimates, statistics, buffers, sort/hash spill, parameter selectivity and lock/I/O. Reproduce representative volume and measure; don't infer from toy SQLite.

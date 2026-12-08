# SQL practical task answers

1. Logical processing filters rows, groups/aggregates, filters groups, projects, orders and limits; optimizer may physically reorder.
2. `customer LEFT JOIN orders`; put right-side filters in ON if unmatched left rows must remain.
3. COUNT(*) counts rows; COUNT(column) excludes NULLs.
4. Two one-to-many joins multiply combinations; aggregate each side first or change query shape.
5. `GROUP BY customer_id HAVING SUM(amount)>...`.
6. Partition by customer, order amount descending then order ID unique.
7. NOT IN can become UNKNOWN if subquery contains NULL; NOT EXISTS correlated predicate has different/null-safe semantics.
8. Use placeholders for values; allowlist identifiers/directions because placeholders generally cannot bind syntax.
9. Begin transaction, write both, verify row counts, commit or roll back; no remote effect in transaction.
10. Seek tuple `(created_at,id)` after last seen with deterministic unique ID tie-break.
11. Compare EXPLAIN ANALYZE/buffer details on representative data; estimates alone are not execution.
12. Batch/join or prefetch related rows; measure round trips and preserve authorization/filter semantics.

# Phase 5 practice

Read the [phase chapter](README.md).

## Guided exercise

Use the catalog migration or a local SQL fixture. Add customers and orders, including one with no order. Use a `LEFT JOIN` and `COUNT(order.id)` to return zero for the missing association. Compare `COUNT(*)`. Add a time range and decide whether the range condition belongs in `ON` or `WHERE`.

## Independent exercise

Return the top 2 distinct salaries per department, including ties. Explain differences among `ROW_NUMBER`, `RANK`, `DENSE_RANK` and null behavior in sorting.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

# SQL scenarios

## SQL-01 · LEFT JOIN becomes INNER JOIN
A filter on the right table in WHERE removes customers with no orders. Preserve intended outer semantics.

## SQL-02 · Aggregate doubled
Joining orders to line items doubles order totals. Correct cardinality and validate.

## SQL-03 · SQL injection in sort field
Values are bound but a user-controlled ORDER BY identifier is concatenated. Constrain syntax.

## SQL-04 · Unstable pagination
Rows repeat or disappear between pages with equal timestamps. Define ordering and cursor.

## SQL-05 · Fast plan on toy data, slow production query
Index is ignored or rows spill under production scale. Diagnose statistics and runtime evidence.

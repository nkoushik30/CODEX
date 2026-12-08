# SQL for application engineers

SQL is a declarative language: describe the result, and the database optimizer chooses an execution plan. Correct queries require precise row semantics, NULL handling, deterministic ordering and transaction boundaries. This chapter covers SELECT, filtering, joins, aggregation, subqueries/CTEs, window functions, DML, parameterization and query plans. The fixture runs example queries on SQLite; syntax and optimizer behavior can differ across engines.

## Query semantics

Logical processing conceptually filters rows with WHERE, groups with GROUP BY, filters groups with HAVING, projects SELECT expressions, removes duplicates when requested, orders and limits. Physical execution can differ. SQL uses three-valued logic: comparisons involving NULL can be UNKNOWN; use IS NULL and explicit COALESCE only when semantics call for a fallback. `NOT IN` with NULL can yield surprising results. Ordering is not guaranteed without ORDER BY; include a unique tie-breaker for pagination.

INNER JOIN keeps matching rows; LEFT JOIN preserves unmatched left rows with NULL right columns. Join cardinality depends on keys and duplicates. Aggregates ignore NULL for many functions; `COUNT(*)` counts rows while `COUNT(column)` excludes NULL. Avoid accidental fanout by understanding one-to-many joins. Group by business keys intentionally and specify units.

## CTEs, windows and mutation

CTEs name intermediate relations and improve query structure; they are not universally materialized. Window functions compute over a partition/order without collapsing rows. Define deterministic tie behavior and frame boundaries. UPDATE/DELETE should include selective predicates and can use RETURNING where supported. Use transactions for multi-statement invariants and check affected-row counts.

## Safety and performance

Bind data parameters rather than interpolating user values into SQL text. Parameterization prevents data from becoming executable syntax, though identifiers/order directions generally need allowlists. Least-privilege database accounts limit impact. Inspect EXPLAIN with representative data; a syntactically efficient query may scan, spill or return huge results. Paginate boundedly and avoid N+1 patterns. Measure network round trips and result size, not only server execution.

The SQLite fixture demonstrates parameterized filters, joins, aggregates, window ranking and a NULL edge case. It does not claim all dialect portability or production plans. [PostgreSQL SELECT](https://www.postgresql.org/docs/current/sql-select.html), [SQLite SELECT](https://www.sqlite.org/lang_select.html), [OWASP SQL injection prevention](https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html).

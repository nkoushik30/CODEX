# Phase 5 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Compute `DENSE_RANK() OVER (PARTITION BY department_id ORDER BY salary DESC)` in a subquery over non-null salaries and keep ranks ≤2. `ROW_NUMBER` assigns each row a different index, and `RANK` can skip rank 2 after ties at rank 1. Explain ordering of final output and assess a composite index against a genuine plan.

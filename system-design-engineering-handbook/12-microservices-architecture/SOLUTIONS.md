# Phase 12 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Nested attempts can generate `2×2×2=8` bottom-level attempts. Propagate the 1 s overall deadline, reserve time for response and state updates and select one owner for retry. Where useful retry a transient known-safe error only within remaining budget and keep a stable operation identity. Allow reconciled unknown outcomes for committed-and-lost responses. Separate optional notification capacity from inventory so failure cannot use every worker.

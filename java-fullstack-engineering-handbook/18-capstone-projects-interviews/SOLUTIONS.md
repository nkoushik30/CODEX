# Phase 18 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use separate member and copy identifiers and immutable loan records with an explicit active-state predicate enforced in the database. Persist caller-scoped keys and loan outcomes in the same transaction. Require member or librarian authorization. Verify overlapping attempts and lost-response replay in a target-dialect integration fixture. Add a bounded rollout with compatible schema and read views. Report that reminder delivery and regional recovery remain separate concerns.

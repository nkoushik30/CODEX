# Probabilistic Data Structures scenario solutions

## Scenario 1

Expected false positive; treat as hint and continue exact lookup.

## Scenario 2

Investigate stale/rebuild race, hash/version mismatch or implementation bug; false negatives violate expectation.

## Scenario 3

Collision overestimate; adjust width/hash, use exact per-critical-key state or safer policy.

## Scenario 4

Expected stochastic estimate; test range/implementation and report uncertainty.

## Scenario 5

Check precision, hash function/seed, serialization and implementation compatibility.

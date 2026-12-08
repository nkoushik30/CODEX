# Phase 10 practice

Read the [phase chapter](README.md).

## Guided exercise

Draw a three-node partition with two nodes on one side, then simulate one committed write followed by elections. Record which side can serve an authoritative write and why stale reads may violate a user guarantee. Use a local majority-only simulation for arithmetic and a separate sequence to explain protocol behavior.

## Independent exercise

Select `N=5`, `W=3`, `R=3`. Calculate minimum overlap and whether that alone makes all reads linearizable. Plan safe rejection when only 2 nodes are reachable. Propose an idempotent compensation for a cancelled reservation.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

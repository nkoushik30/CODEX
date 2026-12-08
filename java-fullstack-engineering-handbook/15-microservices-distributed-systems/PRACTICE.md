# Phase 15 practice

Read the [phase chapter](README.md).

## Guided exercise

Write a `stock.changed` event from stock update with ID, SKU, revision and timestamp. Simulate a writer crash after commit and message delivery twice. Build a local deterministic consumer fixture that updates by revision and rejects stale events. Observe state and duplicate counts.

## Independent exercise

Design checkout when inventory succeeds and payment times out. Compare returning synchronous failure with pending reconciliation. Define durable state, identity and recovery rules.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

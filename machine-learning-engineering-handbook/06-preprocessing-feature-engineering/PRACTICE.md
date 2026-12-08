# Phase 6 practice

Read the [phase chapter](README.md).

## Guided exercise

Fit a preprocessing pipeline on synthetic training data with missing numeric values and one categorical feature. Pass a held-out unfamiliar category and verify deterministic behavior. Compare fitting the scaler before versus after splitting and inspect fitted means.

## Independent exercise

A dataset predicts cancellations. `completed_ticket_count` is populated two days after cancellation. There are multiple rows per customer. Create a leakage-safe split, feature policy and acceptance checks.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

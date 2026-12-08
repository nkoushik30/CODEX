# Preprocessing and Feature Engineering scenario solutions

## Scenario 1

Move the split first and fit scaler only inside the training pipeline/fold; the old score is contaminated.
## Scenario 2

Use explicit unknown handling, log its rate and decide whether to retrain/update taxonomy based on impact.
## Scenario 3

Check availability time; future-derived values are leakage and must be excluded or reconstructed as-of prediction.
## Scenario 4

Unify/version transform implementation and add golden parity examples before rollout.
## Scenario 5

Use group-aware or temporal split consistent with deployment and rerun evaluation.

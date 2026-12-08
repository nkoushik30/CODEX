# Optimization scenario responses

## OPT-01
Inspect one deterministic batch, compare analytic/autodiff gradient with finite differences, verify subtraction sign and log actual parameter deltas. Reduce step only after checking units, nonfinite values and scaling.

## OPT-02
Optimization is fitting the training objective; validation worsening can indicate overfitting or distribution mismatch. Select using predeclared validation protocol and preserve final test; inspect multiple seeds/data leakage.

## OPT-03
Restore parameters, optimizer moments, step counter, LR scheduler, RNG states, sampler position and mixed-precision scaler; compare exact next-batch update.

## OPT-04
Decoupled weight decay is not generally identical to L2 gradient penalty under adaptive scaling. Pin framework version, inspect update equations and compare controlled one-step outputs.

## OPT-05
Check label mapping/imbalance and whether the optimized loss matches operational metric/cost. Evaluate threshold selection on validation, calibration and subgroup metrics; do not tune final test.

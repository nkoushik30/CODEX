# Optimization practical answers

1. For L=½(w−t)², gradient w−t; update w−η(w−t).
2. Full batch has lower sampling noise but higher per-step compute; mini-batch trades variance/cost.
3. Stable rate contracts error on unit quadratic below 2; at/above boundary no convergence, subject to exact update.
4. Velocity accumulates recent gradients, introducing state and smoothing directions.
5. Adam applies moments; AdamW applies decoupled decay. Match exact framework/version semantics.
6. Compare convergence and held-out behavior under same split/budget; scaling alone isn't proof.
7. L_total=L_data+λ||w||²/2 adds λw to gradient under that convention.
8. Record step-index-to-rate mapping and checkpoint schedule state when resuming.
9. Compute norms each logged step/batch and flag outliers/nonfinite values.
10. Predefine monitored validation metric/patience, restore best checkpoint, preserve test set.
11. Stop/skip update, capture batch IDs/optimizer state safely and mark run invalid; don't silently replace NaNs.
12. Control seeds/data/split, compare time/compute and multiple runs, report uncertainty and operational cost.

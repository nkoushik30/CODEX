# Ensemble Learning practical task solutions

1. **Expected approach:** Bagging trains parallel resampled learners to reduce variance; boosting trains sequentially against residual/loss behavior.
2. **Expected approach:** Use validation to choose tree count/depth/leaf and check latency/memory as well as metric.
3. **Expected approach:** Generate out-of-fold base predictions for meta-model training using group/time-aware folds.
4. **Expected approach:** Use identical splits, metric and tuning effort; retain complexity only for robust held-out gains.
5. **Expected approach:** Use permutation/ablation and grouped analysis; impurity importance may favor high-cardinality features.
6. **Expected approach:** Check probabilities on held-out distribution and calibrate separately if decisions require risk estimates.
7. **Expected approach:** Measure model size, p95 latency, throughput, memory and cold start on target hardware.
8. **Expected approach:** Select iteration count using validation not test; avoid monitoring test to stop training.
9. **Expected approach:** Report error/calibration with denominator and uncertainty; test where performance gaps originate.
10. **Expected approach:** Pin data snapshot, library/seed, feature pipeline, hyperparameters and training code; preserve artifact metadata.
11. **Expected approach:** Follow estimator/library capability and data/cardinality tradeoff; validate unknown/missing categories.
12. **Expected approach:** Toy fit/predict tests show API and shape only, not superiority or production quality.

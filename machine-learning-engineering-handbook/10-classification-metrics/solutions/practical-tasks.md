# Classification Metrics practical task solutions

1. **Expected approach:** Precision=TP/(TP+FP), recall=TP/(TP+FN), with explicit zero-denominator policy.
2. **Expected approach:** Report PR/precision/recall at threshold, counts, baseline and review cost.
3. **Expected approach:** Use validation probabilities and explicit false-positive/false-negative/capacity costs.
4. **Expected approach:** AUC summarizes ranking across thresholds; operational policy chooses one threshold.
5. **Expected approach:** F1 ignores true negatives; balanced accuracy averages sensitivity and specificity.
6. **Expected approach:** Include denominators and uncertainty; investigate differences before release.
7. **Expected approach:** Compare predicted probabilities to outcome frequencies on held-out representative data.
8. **Expected approach:** Document convention (often zero) and show no positive predictions/denominator explicitly.
9. **Expected approach:** Bootstrap at independent entity/group and preserve time structure when needed.
10. **Expected approach:** Report majority or rule baseline under same split and operating metric.
11. **Expected approach:** Report all four counts and threshold; rates alone can hide sample scale.
12. **Expected approach:** It calculates thresholded counts/rates only, not ROC/PR, calibration or threshold selection.

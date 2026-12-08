# Classification Metrics

Classification metrics describe ranking, threshold decisions or probability quality. Confusion-matrix counts depend on a threshold and class prevalence. Precision, recall, specificity, F1, balanced accuracy and MCC emphasize different error relationships. ROC AUC measures ranking across thresholds; PR AUC highlights positive-class performance when positives are rare. Calibration measures probability reliability, not ranking.

## Choose by decision costs

Precision asks how many predicted positives are truly positive; recall asks how many actual positives are detected. Specificity measures true-negative rate. F1 is the harmonic mean of precision and recall but ignores true negatives and explicit cost asymmetry. Balanced accuracy averages class recalls. MCC incorporates all confusion cells and can be useful under imbalance. Always show denominators and threshold.

## Threshold, ranking and calibration

ROC/PR curves summarize threshold sweeps; they do not select the operating point. Select threshold on validation data from explicit costs, capacity or policy. Calibration plots compare predicted probabilities to empirical frequencies and need enough samples per region. Recalibrate only with valid held-out data. Report uncertainty and subgroup metrics. The fixture computes confusion metrics and rejects degenerate vectors; it does not establish the appropriate business threshold. References: [scikit-learn classification metrics](https://scikit-learn.org/stable/modules/model_evaluation.html#classification-metrics), [Precision-Recall vs ROC](https://doi.org/10.1371/journal.pone.0118432).

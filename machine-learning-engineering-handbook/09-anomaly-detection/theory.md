# Anomaly Detection

Anomaly detection identifies observations that differ from a reference population or expected process. “Anomaly” is context-dependent and labels are often rare or delayed. This chapter compares robust statistical rules, Isolation Forest, Local Outlier Factor and one-class SVM. Evaluate detection at an operational alert budget, measure false positives and drift, and avoid treating algorithm score as ground-truth probability.

## Methods and assumptions

Robust univariate thresholds are interpretable but miss multivariate patterns. Isolation Forest isolates observations through random partitions and can scale well; contamination and score threshold require context. LOF compares local density and can detect local outliers but has neighbor/novelty mode and scaling constraints. One-class SVM models a boundary and is sensitive to kernel/scale and data volume. PCA/reconstruction methods can find unusual structure but may ignore rare valid modes.

## Threshold and evaluation

The score ranking is distinct from the threshold and alert policy. If labels exist, use precision/recall at review capacity, PR curves, delay and cost; ROC AUC may hide rare-event burden. If labels do not exist, use expert review, injected anomalies carefully and stability checks. Train on a clean reference set where possible. Monitor score distributions, alert volume, feedback and population drift. The fixture fits Isolation Forest on synthetic normal/outlier points and checks ranking direction only; it does not establish operational precision. References: [scikit-learn outlier detection](https://scikit-learn.org/stable/modules/outlier_detection.html), [Isolation Forest paper](https://doi.org/10.1109/ICDM.2008.17).

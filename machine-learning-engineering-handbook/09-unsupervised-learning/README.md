# Unsupervised structure, clustering and anomalies

K-means minimizes within-cluster squared distances through cluster assignment and centroid update. It prefers roughly compact comparable-scale clusters and can converge to different local optima based on initialization. Scale numeric features suitably and compare multiple seeds. DBSCAN detects dense neighborhoods and labels sparse observations as noise. Parameters depend on distance scale and varying density can be difficult. Hierarchical clustering builds relationships under a linkage rule and can be expensive. Choose how to evaluate without ground-truth labels and do not interpret cluster IDs as ordered categories.

PCA finds directions of maximum centered variance. PCA components depend on units and covariance, and retained variance is not equivalent to predictive usefulness. Anomaly scoring asks what is unusual under a chosen reference. A rare positive class can be better modeled as supervised when labels are available. Association rules measure co-occurrence, with support, confidence and lift. High confidence can arise simply because the consequent is common. Interpret patterns with sample and selection caveats.

## Interview and revision

Explain why scaling matters for K-means and PCA, and why the selected scale needs a defensible unit treatment.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)

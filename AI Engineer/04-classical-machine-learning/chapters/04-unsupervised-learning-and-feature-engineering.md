# Unsupervised learning and feature engineering

**Priority:** P1 · **Prerequisites:** linear algebra, statistics and data-quality controls. **Goal:** use structure-discovery methods carefully and build features that are valid at prediction time.

## Unsupervised learning

Unsupervised methods analyze inputs without a provided target label. They can group similar examples, compress representations, detect unusual points or discover latent structure. A discovered cluster is a mathematical grouping under a distance/objective, not automatically a real-world category. Validate usefulness with domain review, stability and downstream outcomes.

### Clustering

K-means assigns points to one of `k` centroids to minimize within-cluster squared distance. It is sensitive to scaling, initialization, outliers and the chosen `k`; it favors roughly spherical clusters in Euclidean space. Multiple initializations and stability checks help but do not prove natural clusters exist. Hierarchical clustering builds a nested merge/split structure; linkage and distance choices change results. Density-based methods such as DBSCAN find dense regions and can mark noise, but parameter sensitivity and varying density complicate use.

Silhouette score compares within-cluster cohesion to nearest alternative cluster, but can favor geometries that do not match business relevance. Evaluate cluster size, stability, interpretability and actionability. Never assign high-stakes treatment solely from a cluster label without fairness, validity and human review.

### Dimensionality reduction

PCA finds orthogonal directions explaining variance after centering; scaling matters when features use different units. It is a linear transform, and high explained variance does not mean task-relevant information is retained. t-SNE/UMAP can visualize local structure but distort global distances and vary with hyperparameters/randomness; do not infer exact cluster separation from a 2D plot alone. Fit transformations on training data for predictive evaluation and version components.

### Anomaly detection

Anomaly methods score examples unlike the fitted reference distribution. Isolation Forest isolates points by random partitions; one-class SVM learns a boundary; statistical rules use explicit distribution assumptions. Rare legitimate examples may be flagged, and novel attacks may evade the detector. Thresholds require representative review capacity and drift monitoring.

## Feature engineering

Features should encode information available at the prediction timestamp and preserve a stable schema between training and serving. Common operations include scaling, one-hot/category encoding, date decomposition, aggregation and domain-derived indicators. Avoid target leakage, post-event fields and aggregates computed over future data. Fit learned transformations only on training partitions. For time-based aggregates, use point-in-time joins and verify cutoff logic.

Feature selection can reduce noise, cost and model complexity, but selecting by correlation with target across the entire dataset leaks evaluation information. Embedded methods, permutation importance and ablation each answer different questions. Correlated variables make importance unstable; treat importance as a diagnostic, not causality.

## Practical tasks

1. Cluster scaled synthetic data with K-means across several `k`; inspect stability, cluster size and silhouette limitations.
2. Build a time-derived feature pipeline and prove no post-prediction timestamp enters the feature set.
3. Compare PCA explained variance with downstream task performance and explain why they may disagree.
4. Create an anomaly detector evaluation set with known rare-but-valid examples and choose a review threshold based on capacity.

## Troubleshooting

- **Clusters change across runs:** inspect seed, initialization, scaling, sample order and parameter sensitivity; report stability.
- **High silhouette, poor usefulness:** inspect geometry assumptions and domain meaning; metric optimizing is not business validation.
- **PCA loses model quality:** target-relevant low-variance dimensions may have been removed.
- **Feature importance unstable:** correlated features, sample variation or model-specific importance bias.
- **Anomaly queue overwhelms operators:** calibrate thresholds, segment score distributions, add feedback and rate limits.

## Assessment

1. Why is a cluster not automatically a business category?
2. What assumptions does K-means make about geometry?
3. What does PCA optimize, and what does it not guarantee?
4. Why can a 2D embedding mislead about global distance?
5. What is point-in-time feature correctness?
6. How can feature selection leak test labels?
7. Why are anomalies not synonymous with fraud/defect?
8. How do correlated features affect interpretation?
9. What should be monitored after unsupervised deployment?
10. Why must transforms be versioned with a model?

## Key notes

- Unsupervised structure depends on representation and metric.
- Cluster labels require external interpretation/validation.
- K-means is sensitive to scale, `k`, initialization and outliers.
- Silhouette is not business utility.
- PCA maximizes variance, not target relevance.
- Visualization embeddings can distort distances.
- Anomaly scores need threshold and review policy.
- Feature timestamps must precede prediction time.
- Point-in-time joins prevent future leakage.
- Fit learned transforms within training folds.
- Feature selection on all labels leaks test information.
- Importance is not causal explanation.
- Version feature definitions/schema with model.
- Monitor drift and alert volume.
- Human feedback requires access and retention controls.

## References and research status

[scikit-learn clustering](https://scikit-learn.org/stable/modules/clustering.html), [decomposition/PCA](https://scikit-learn.org/stable/modules/decomposition.html), [outlier detection](https://scikit-learn.org/stable/modules/outlier_detection.html). External sources remain inaccessible with HTTP tunnel 403; examples are conceptual and not run.

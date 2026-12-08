# Clustering Metrics

Clustering evaluation depends on the question. Internal metrics use feature geometry and assigned labels; external metrics compare predictions with known reference labels; stability metrics ask whether small data or fitting changes alter the result. None proves that clusters are useful business segments. The example uses scikit-learn’s silhouette score and validation limits explicitly.

## Internal metrics

For a point, silhouette compares mean within-cluster distance `a` with the nearest other-cluster mean distance `b`: `(b-a)/max(a,b)`. The sample score is between -1 and 1; higher indicates better separation under the chosen distance, but it favors some shapes/densities and can be costly at scale. A singleton receives a special score convention. Silhouette requires at least two labels and fewer labels than samples. Davies–Bouldin compares within-cluster scatter with between-centroid separation; lower is better under its assumptions. Calinski–Harabasz compares between- and within-cluster dispersion; higher is better, with scale and cluster-count caveats.

## External metrics

When reference labels exist, adjusted Rand index measures pairwise agreement adjusted for chance, while normalized mutual information compares shared information with normalization choices. They assess agreement with those labels, not discovery value or fairness. Labels can be incomplete, arbitrary, imbalanced or reflect a prior taxonomy. Never infer quality from a high external score without checking the reference definition.

## Validation protocol

Use the distance metric and feature representation that match the clustering objective. Standardization can change Euclidean neighborhoods; cosine, Gower or domain-specific distance may be more suitable. Compare several plausible `k` values and algorithms, but select using a predeclared combination of geometry, stability, operational cost and domain review. Avoid repeatedly tuning against one held-out label set. Report sample size, noise handling, metric definition, cluster sizes and per-cluster summaries. Bootstrap or perturb rows/features and refit to assess stability; preserve groups and time boundaries where sampling structure requires it. Inspect metric distributions, not just means.

## Scale and interpretation

Exact silhouette can require pairwise distances and become expensive as `n` grows; use a reproducible sample or chunked approximation and disclose it. Do not average a metric across incompatible distance definitions. A metric can improve while a rare but important segment disappears. Check singleton/noise assignments, minimum cluster size, assignment coverage, drift and whether downstream actions differ meaningfully. References: [scikit-learn clustering evaluation](https://scikit-learn.org/stable/modules/clustering.html#clustering-performance-evaluation), [silhouette_score API](https://scikit-learn.org/stable/modules/generated/sklearn.metrics.silhouette_score.html), [adjusted_rand_score API](https://scikit-learn.org/stable/modules/generated/sklearn.metrics.adjusted_rand_score.html).

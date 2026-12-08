# Clustering

Clustering groups observations without target labels. Results depend on representation, scaling, distance, density, algorithm parameters and sample structure. This chapter compares k-means, hierarchical/agglomerative methods, DBSCAN and Gaussian mixtures. Cluster labels are not ground truth; evaluate stability, utility and domain meaning rather than relying on one internal score.

## Algorithms and geometry

K-means minimizes within-cluster squared distance and favors roughly spherical, similarly sized clusters; choose K and scale features deliberately. Hierarchical methods expose a dendrogram but can be expensive and linkage-sensitive. DBSCAN identifies density-connected groups and noise, but epsilon/min-samples behave differently across density scales and high dimensions. Gaussian mixtures model soft membership under distributional assumptions. Distance metrics and feature weighting define what “similar” means.

## Evaluation and stability

Silhouette and inertia are internal diagnostics, not proof of meaningful groups. Use multiple seeds, resampling and sensitivity to preprocessing/parameters. If labels exist, external scores still depend on label semantics and imbalance. Validate cluster sizes, outliers, temporal persistence and subgroup impacts. Avoid using protected/sensitive attributes as features without governance. The fixture runs standardized k-means on a simple synthetic two-group dataset and checks basic separation; it is not evidence about a real population. References: [scikit-learn clustering](https://scikit-learn.org/stable/modules/clustering.html), [silhouette coefficient](https://scikit-learn.org/stable/modules/generated/sklearn.metrics.silhouette_score.html).

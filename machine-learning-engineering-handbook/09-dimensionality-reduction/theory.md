# Dimensionality Reduction

Dimensionality reduction maps features into a lower-dimensional representation for compression, denoising, visualization or downstream modeling. PCA is linear and variance-preserving under Euclidean assumptions; truncated SVD supports sparse matrices; t-SNE and UMAP emphasize local neighborhoods for visualization and can distort global distances. Fit transforms inside training folds and evaluate downstream utility rather than assuming a plot is a faithful map.

## Linear methods

Center/scale when units differ and fit PCA only on training data. Explained variance describes captured variance, not predictive information. Choose components using validation, reconstruction needs and resource budget. Whitening changes scale. For sparse data, avoid dense centering and consider truncated SVD. Components may rotate under correlated/equal-variance structure and are not causal factors.

## Nonlinear embeddings

t-SNE is stochastic and sensitive to perplexity, initialization and sample size; inter-cluster distances and cluster sizes are not directly interpretable. UMAP also depends on neighborhood/min-distance parameters and can preserve local structure differently. Use multiple seeds and parameter checks. Avoid fitting embeddings on test data when evaluating a predictive pipeline. The fixture checks PCA transform shape and reconstruction on synthetic correlated data; it does not prove visualization truth. References: [scikit-learn decomposition](https://scikit-learn.org/stable/modules/decomposition.html), [t-SNE perplexity guidance](https://distill.pub/2016/misread-tsne/), [UMAP](https://umap-learn.readthedocs.io/en/latest/).

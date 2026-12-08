# Dimensionality Reduction practical task solutions

1. **Expected approach:** Place scaling and PCA in pipeline and fit only on each training fold; transform validation/test afterward.
2. **Expected approach:** Compare explained variance and downstream held-out performance/compute; no single threshold proves adequacy.
3. **Expected approach:** Avoid centering to dense; fit SVD on training sparse matrix and measure reconstruction/utility.
4. **Expected approach:** It quantifies variance retained by directions, not predictive relevance or causal meaning.
5. **Expected approach:** Repeat seeds/parameters and avoid reading global distances or cluster size as literal.
6. **Expected approach:** Use PCA/SVD for linear compression; nonlinear embeddings mainly for local-structure visualization with distortion caveats.
7. **Expected approach:** Fit transform on training only when evaluating a predictive task; do not tune from test visualization.
8. **Expected approach:** Standardize when scale differences are nuisance; apply domain weights when units carry meaningful importance.
9. **Expected approach:** Report both reconstruction error and model utility on held-out samples.
10. **Expected approach:** Resample data and compare subspaces/loadings, especially near equal eigenvalues.
11. **Expected approach:** Measure transform latency, feature compute, model performance and artifact size end-to-end.
12. **Expected approach:** It tests output shape/finiteness only, not interpretability or predictive benefit.

# Visualization for Machine Learning

Visualization helps inspect data, model behavior, uncertainty and operations. A chart encodes choices—aggregation, scale, bins, sampling and missingness—that can change interpretation. This chapter covers chart selection, axes, distributions, subgroup comparisons, uncertainty, calibration, residuals, learning curves, embeddings and reproducible figures. The fixture draws a labeled histogram on synthetic data; it does not establish statistical or causal conclusions.

## Choose encoding for the question

Histograms and density plots show distributions; box/violin summaries hide detail and can mislead on small samples. Scatter plots expose relationships but overplot at scale; use transparency, hexbin or aggregation with counts. Time series should preserve order and label timezone/gaps. Bar charts should show denominators and avoid distorted axes. Heatmaps require meaningful ordering and scale. State units, cohort, sample count and transformations.

## Uncertainty, subgroups and model diagnostics

Show intervals or distributions where estimates are noisy; explain interval construction. Small subgroup estimates need sample counts and uncertainty, not only point color. Residual plots can reveal structure; calibration diagrams compare probabilities and observed frequencies with binning caveats. ROC/PR curves answer different questions under imbalance. Embedding plots can distort distances and should not be read as proof of clusters or causes. Avoid cherry-picked examples and axis ranges.

## Reproducible and accessible reporting

Generate figures from versioned code/data with fixed random seeds, labels, units and alt text. Record filtering and aggregation. Use color palettes that remain distinguishable under common color-vision deficiencies and don't encode only by color. Large dashboards need stable metric definitions, freshness, denominator and alert thresholds. Separate exploratory charting from confirmatory evaluation.

The matplotlib fixture returns an axes object with title, axis labels and histogram bars; tests run on a noninteractive backend. It does not compare chart interpretation or prove model validity. [Matplotlib tutorials](https://matplotlib.org/stable/tutorials/), [seaborn statistical estimation](https://seaborn.pydata.org/tutorial/), [scikit-learn calibration curves](https://scikit-learn.org/stable/modules/calibration.html).

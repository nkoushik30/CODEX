# Exploratory Data Analysis for Machine Learning

Exploratory data analysis (EDA) examines data quality, distributions, relationships and collection mechanisms before modeling. EDA can reveal defects and generate hypotheses; it cannot by itself confirm causal explanations or guarantee generalization. This chapter covers provenance, schema, missingness, duplicates, ranges, distributions, imbalance, leakage, subgroup analysis, visualization and reproducible reporting. The fixture produces summary diagnostics for a small pandas DataFrame; it does not replace domain review.

## Begin with provenance and quality

Document source, time window, sampling, entity key, target definition, collection/label process, units and known exclusions. Check row/column counts, duplicate identifiers, dtypes, nulls, impossible ranges, category drift and timestamp order. Distinguish invalid records from rare legitimate values. Preserve a raw immutable snapshot and record filtering decisions. Data leakage can arise from post-outcome features, duplicates across splits, target-derived fields and preprocessing fit on all data.

## Explore distributions and relationships

Inspect quantiles, histograms, counts and missingness patterns. Segment by target, time, source and relevant cohort, but avoid excessive post-hoc claims. Check class imbalance and label delay. Correlation measures association, not causality; confounding and selection affect interpretation. Visualization binning/scales can conceal tails. Report sample counts and uncertainty, especially for small subgroups.

## Turn findings into validation

Separate exploratory hypotheses from confirmatory analysis. Use train-only fit transforms, grouped/time-aware splits and holdout sets. Compare target leakage candidates and validate feature availability at prediction time. Track schema/drift baselines. EDA charts should be reproducible from code and fixed data version. Do not remove outliers solely to improve metrics without a domain-backed rule and sensitivity analysis.

The helper reports row count, duplicate keys, missing counts and numeric ranges. Three tests verify known synthetic cases. They do not infer causes, assess fairness comprehensively or validate a model. [Pandas EDA guide](https://pandas.pydata.org/docs/getting_started/intro_tutorials/), [scikit-learn data leakage](https://scikit-learn.org/stable/common_pitfalls.html#data-leakage), [NIST EDA handbook](https://www.itl.nist.gov/div898/handbook/eda/).

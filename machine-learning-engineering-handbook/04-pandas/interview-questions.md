# Pandas interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What are Series/DataFrame? | Labeled one-dimensional and tabular labeled structures. | Assuming unlabeled ndarray semantics. | Index? |
| 2 | loc vs iloc? | Label vs integer position. | Mixing labels and offsets. | Duplicates? |
| 3 | Why validate schema? | Catch contract/data drift before model pipeline. | Implicit coercion. | Dtypes? |
| 4 | What is index alignment? | Operations align values by labels. | Assuming positional pairing. | Reindex? |
| 5 | What is merge cardinality validation? | Assert relation such as many-to-one during join. | Allowing silent row multiplication. | Row counts? |
| 6 | Why left join? | Preserve left records without match. | Filter right column in WHERE-equivalent afterward. | Missing segment? |
| 7 | How do missing-value sentinels differ? | None/NaN/NaT/pd.NA behavior depends dtype. | `== NaN`. | isna? |
| 8 | What does groupby dropna affect? | Whether missing keys form groups. | Default assumption. | Policy? |
| 9 | Why avoid chained assignment? | Ambiguous copy/view mutation behavior. | Setting on slice. | loc? |
| 10 | What is a duplicate index risk? | Label selection/assignment may affect multiple rows. | Assume unique labels. | Validate? |
| 11 | Why stable row ID? | Preserve entity/label alignment through transformation. | Rely on incidental index. | Join? |
| 12 | What is data leakage in imputation? | Fit statistics using validation/test observations. | Fit before split. | Correct order? |
| 13 | Vectorized operation benefit? | Native array operations avoid Python per-row loop. | Assuming zero allocation. | Memory? |
| 14 | Why can apply be slow? | Python callback per group/row overhead. | Always avoid apply. | Exceptions? |
| 15 | What is object dtype? | General Python-object references. | Compact typed numeric array. | Memory? |
| 16 | How measure DataFrame memory? | memory_usage(deep=True), plus peak process memory. | Shallow count only. | Copy? |
| 17 | How parse datetime safely? | Explicit format/timezone/UTC and invalid-value policy. | Naive local timestamp. | DST? |
| 18 | Why grouped split? | Prevent correlated entity rows crossing sets. | Random row split. | User ID? |
| 19 | Why time split? | Simulate future prediction and prevent lookahead. | Shuffle dates. | Embargo? |
| 20 | How chunk CSV aggregation? | Combine sufficient statistics with correct weights. | Mean of means. | Sum/count? |
| 21 | What does category dtype trade? | Reduced repeated-value memory, with category vocabulary semantics. | Unknown category ignored. | Cardinality? |
| 22 | What should a merge check? | Keys, cardinality, unmatched rows, row count and null policy. | Only no exception. | Validate arg? |
| 23 | How handle unseen categories? | Explicit unknown/reject mapping. | Silent null. | Monitor? |
| 24 | What does fixture validate? | Schema, aggregation and many-to-one row preservation. | Large dataset. | Next test? |
| 25 | Why pin pandas version? | Defaults/dtype behavior and APIs evolve. | Ignore environment drift. | Lockfile? |

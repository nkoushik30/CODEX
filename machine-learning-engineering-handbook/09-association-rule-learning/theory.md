# Association Rule Learning

Association rules describe co-occurrence patterns such as items purchased together. They are descriptive, not causal. Frequent itemset mining finds sets above minimum support; rules derived from itemsets are ranked using confidence, lift and related measures. Results are sensitive to transaction definition, item frequency, thresholds, sampling and multiple comparisons.

## Measures and algorithms

Support is the fraction of transactions containing an itemset. Confidence estimates the conditional frequency of consequent given antecedent. Lift compares that confidence with consequent baseline prevalence; lift above one signals positive association under the sample. Apriori prunes candidates using downward closure but can generate many candidates; FP-growth compresses transactions into a prefix structure. Sparse data and rare items create computational and statistical challenges.

## Evaluation and use

Define transaction unit/time window, item normalization and minimum support from business/compute context. Split by time or customer for validation; frequent patterns on overlapping samples can be unstable. Correct for multiple comparisons and report counts, not only lift. Validate rules on later data and examine subgroup/cold-start behavior. Do not infer that recommending an item causes purchase. The fixture calculates support/confidence/lift for small transactions; it does not perform full Apriori mining. References: [Agrawal et al. 1993](https://doi.org/10.1109/SIGMOD.1993.147982), [mlxtend association rules](https://rasbt.github.io/mlxtend/user_guide/frequent_patterns/association_rules/).

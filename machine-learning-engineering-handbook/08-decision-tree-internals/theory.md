# Decision Tree Internals

Decision trees recursively partition feature space by choosing splits that reduce an impurity or loss objective. Their rules are interpretable in simple cases, but depth, data perturbation and feature representation affect stability. This chapter covers Gini/entropy, variance reduction, split search, stopping, pruning, missing values, categorical handling, class weights, leaf estimates, feature importance and ensemble connections.

## Split selection and growth

For classification, Gini impurity and entropy measure class mixture; a candidate split is scored by weighted child impurity reduction. For regression, variance/MSE reduction is common. Greedy split selection is not global optimality. A tree can grow until leaves are pure, then overfit. Control max depth, minimum samples per split/leaf, leaf count and feature sampling; select settings through valid validation.

## Pruning, instability and interpretation

Cost-complexity pruning trades training fit against tree size. Small data changes can alter an early split and produce a different tree. Impurity-based feature importance can favor high-cardinality or correlated variables and is not causal. Inspect path rules, held-out performance, subgroup behavior and permutation/ablation evidence. Trees handle nonlinear interactions but can extrapolate poorly and create discontinuous predictions.

## Missing and categorical data

Handling of missing/categorical values depends on implementation/version. One-hot expansion can create high dimensionality; ordinal integer codes may imply artificial order. State unseen-category behavior and test it. Class imbalance affects split criteria; weighting changes objective but does not replace threshold/metric analysis. The local lab implements a one-feature Gini split calculation and verifies a known partition; it is not a full tree trainer. References: [scikit-learn decision trees](https://scikit-learn.org/stable/modules/tree.html), [CART reference](https://doi.org/10.1201/9781315139470).

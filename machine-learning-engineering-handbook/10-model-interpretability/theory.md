# Model Interpretability

Interpretability methods describe relationships between a fitted model, inputs and outputs. Explanations are evidence about model behavior under a method’s assumptions, not causal effects or proof of fairness. Start by defining the audience, decision, unit of explanation and action the explanation should support.

## Global and local explanations

Global feature importance summarizes model reliance across a dataset; local explanations describe one prediction. Permutation importance measures score change after shuffling one feature on an evaluation set. Correlated features can substitute for one another and make each appear unimportant; shuffling may also create unrealistic combinations. Tree impurity importance favors features with many split opportunities and is biased under some data types. Partial dependence averages predictions while varying a feature, which can extrapolate off the observed feature manifold. SHAP-style additive attributions depend on background distribution and feature-dependence assumptions.

## Faithfulness and evaluation

An explanation should be checked for stability under small input/model changes, sensitivity to meaningful changes, and consistency with known constraints. Evaluate on held-out representative data; do not use the test set repeatedly to select explanations. Report the explainer, baseline/background, metric, sample, uncertainty and limitations. A plausible explanation may still be unfaithful; a stable explanation may consistently expose a bad model. Explanations do not establish that changing a feature would change the outcome in the real world.

## Responsible use

Inspect subgroup explanations and error patterns, but do not treat feature attribution as a fairness metric. Sensitive attributes and proxies require a separate impact assessment. Avoid exposing personal data in explanation outputs. References: [scikit-learn permutation importance](https://scikit-learn.org/stable/modules/permutation_importance.html), [Partial Dependence](https://scikit-learn.org/stable/modules/partial_dependence.html), [Lundberg & Lee SHAP](https://papers.nips.cc/paper_files/paper/2017/hash/8a20a8621978632d76c43dfd28b67767-Abstract.html), [Molnar: Interpretable Machine Learning](https://christophm.github.io/interpretable-ml-book/).

The lab uses permutation importance on a synthetic fitted forest. It demonstrates API behavior only; it does not establish explanation fidelity, causal effect or fairness.

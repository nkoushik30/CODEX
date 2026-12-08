# Regression and classification model behavior

**Priority:** P0 · **Prerequisites:** supervised learning, probability and linear algebra. **Goal:** understand how common estimators form predictions and what assumptions or limits matter in production.

## Regression models

Linear regression predicts `ŷ = wᵀx + b` by choosing parameters that minimize squared residuals in ordinary least squares. It is a useful baseline and can be interpretable, but coefficients are affected by feature scaling, collinearity, omitted variables and outliers. Prediction quality does not establish causal effects. Least-squares fitting can be unstable when features are nearly dependent; regularization or feature redesign may help.

Ridge regression adds an L2 penalty, discouraging large coefficients while generally retaining all features. Lasso adds an L1 penalty and can set coefficients to zero, but selection can be unstable among correlated features. Elastic Net combines penalties. Regularization strength must be selected using training/validation only. For heavy-tailed residuals, MAE/Huber-style objectives may better match the desired error cost than squared loss.

## Classification models

Logistic regression models class probabilities using a sigmoid for binary classes or softmax for multiclass. It learns a linear decision boundary in transformed feature space. Decision trees partition feature space by threshold/rule splits; depth and leaf constraints control complexity. Ensembles average or add models: random forests reduce variance through randomized trees; gradient boosting sequentially improves a loss and can deliver strong tabular performance but needs careful tuning and calibration review.

Nearest-neighbor methods classify by local similarity and depend on a meaningful distance and feature scaling. Support Vector Machines seek a margin boundary; kernels can represent nonlinear boundaries but introduce parameter/scale choices. Naive Bayes applies conditional-independence assumptions that are often false yet can still yield useful baselines. No family is universally best.

## Probability, ranking and decisions

A classifier may output a score, rank or probability-like value. Ranking quality (ROC-AUC/PR-AUC) does not guarantee calibrated probabilities. Calibration can be evaluated with reliability diagrams/Brier score and corrected on validation data. Thresholds convert scores into actions; choose thresholds using error costs, prevalence, review capacity and policy. Under prevalence shift, precision changes even if class-conditional behavior remains stable.

Class weights and over/undersampling can change the learned objective; resampling must occur within training folds to avoid leakage. Synthetic sampling can create unrealistic points and harm calibration. Report class counts and metrics beyond accuracy. For multilabel tasks, choose per-label or global thresholds intentionally.

## Interpretability and limits

Coefficients, feature importance and local explanations are model-dependent summaries, not causal proofs. Correlated features can share/split importance. Tree impurity importance may favor high-cardinality features. Explanation methods approximate behavior within a chosen method/context; validate stability and communicate uncertainty. For high-impact decisions, evaluate subgroup performance and provide review/appeal paths as required.

## Example workflow (illustrative)

A scikit-learn `Pipeline` can combine preprocessing and estimator so each cross-validation fold fits transforms only on its training split. The code below is illustrative and has not been executed in this environment:

```python
from sklearn.compose import ColumnTransformer
from sklearn.impute import SimpleImputer
from sklearn.linear_model import LogisticRegression
from sklearn.pipeline import Pipeline
from sklearn.preprocessing import OneHotEncoder, StandardScaler

numeric = Pipeline([("impute", SimpleImputer(strategy="median")),
                    ("scale", StandardScaler())])
categorical = Pipeline([("impute", SimpleImputer(strategy="most_frequent")),
                        ("encode", OneHotEncoder(handle_unknown="ignore"))])
preprocess = ColumnTransformer([("num", numeric, numeric_columns),
                                ("cat", categorical, categorical_columns)])
model = Pipeline([("preprocess", preprocess),
                  ("classifier", LogisticRegression(max_iter=1000))])
```

The pipeline prevents fitting preprocessing on validation/test data when cross-validation wraps the full estimator. Column lists, missing-value semantics and solver settings must match the dataset and installed library version.

## Practical tasks

1. Compare ordinary least squares, Ridge and Lasso on correlated features. Report validation error, coefficient stability and effect of scaling.
2. Compare logistic regression, constrained tree and boosted-tree classifier on an imbalanced set. Evaluate PR-AUC, calibration and threshold costs.
3. Build a grouped cross-validation pipeline with preprocessing inside the estimator. Confirm no entity appears in both train and validation partitions.

## Troubleshooting

- **Regression coefficients change drastically:** inspect scaling, collinearity, outliers and split variation.
- **High accuracy, low positive recall:** examine prevalence, confusion matrix, threshold and class handling.
- **AUC high, probability decisions poor:** assess calibration and distribution shift.
- **Validation score too optimistic:** inspect leakage, nested tuning and repeated use of test set.
- **Unknown category fails inference:** define schema/version and unknown-category policy.

## Assessment

1. What objective does ordinary least squares minimize?
2. How do Ridge and Lasso penalties differ?
3. Why is a coefficient not necessarily causal?
4. What does a decision threshold do?
5. How do ranking and calibration differ?
6. Why must resampling occur inside training folds?
7. What assumption is associated with Naive Bayes?
8. Why can feature importance mislead with correlated inputs?
9. When might MAE be preferable to RMSE?
10. Why wrap preprocessing and model in one pipeline?

## Key notes

- Linear regression is a baseline, not a causal analysis.
- Collinearity makes coefficient interpretation unstable.
- Ridge shrinks; Lasso can zero coefficients; both need validation.
- Trees model nonlinear partitions and can overfit.
- Ensembles trade complexity for predictive strength.
- Classifier scores are not automatically calibrated probabilities.
- Thresholds reflect operational costs and capacity.
- Accuracy hides minority-class failures.
- Resampling only training data prevents leakage.
- Unknown categories need explicit policy.
- Feature importance is not causal explanation.
- Correlated inputs complicate attribution.
- Calibration can change when prevalence shifts.
- Evaluate segments with uncertainty and privacy care.
- Version preprocessing together with the estimator.

## References and research status

[scikit-learn linear models](https://scikit-learn.org/stable/modules/linear_model.html), [ensemble methods](https://scikit-learn.org/stable/modules/ensemble.html), [calibration](https://scikit-learn.org/stable/modules/calibration.html), [fairness and model interpretation cautions in NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework). Sources were not fetched due to HTTP tunnel 403; code is illustrative, not run.

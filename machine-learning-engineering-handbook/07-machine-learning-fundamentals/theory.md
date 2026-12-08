# Machine Learning Fundamentals

Machine learning estimates a function from data and evaluates whether it generalizes to the intended population. A complete workflow defines the prediction unit and target, creates valid splits, chooses a loss/algorithm, fits parameters, tunes only on development data, and evaluates once on a held-out set. This chapter covers supervised and unsupervised learning, empirical risk, generalization, bias/variance, regularization, optimization, baselines, leakage and deployment assumptions.

## Learning setup and generalization

For supervised learning, examples pair features with labels; unsupervised methods model structure without target labels. State the prediction time and available features. Train, validation and test splits must match independence assumptions: group related entities together and respect time when future predictions are the goal. Reusing test feedback for model selection leaks information into evaluation. Compare against a simple baseline and use confidence intervals or repeated splits when uncertainty matters.

## Objective, optimization and regularization

An objective combines data loss and possibly a regularization term. Optimization finds parameters that reduce the empirical objective; it does not guarantee low future error. Learning rate, scaling, initialization, stopping and conditioning affect numerical behavior. Regularization trades fit for constrained complexity; choose strength using validation data. Diagnose optimization failures separately from overfitting and data quality.

## Evaluation and responsible use

Metric choice follows error costs, class prevalence, calibration needs and decision thresholds. AUC does not pick a threshold; accuracy can hide minority-class failure. Assess subgroups and temporal drift with sample counts and uncertainty. Document population, label process, intended use and human impact. Model quality is not established by training loss alone. The fixture implements least-squares gradient descent on a small synthetic dataset and checks convergence toward a known coefficient; it does not demonstrate generalization on real data.

References: [scikit-learn model evaluation](https://scikit-learn.org/stable/modules/model_evaluation.html), [Elements of Statistical Learning](https://hastie.su.domains/ElemStatLearn/), [Google ML Crash Course](https://developers.google.com/machine-learning/crash-course).

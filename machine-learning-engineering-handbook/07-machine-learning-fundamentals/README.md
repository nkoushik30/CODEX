# ML problems, baselines and experiment design

Define prediction target, prediction time, training population and action. Supervised learning uses labels. Unsupervised learning identifies structure without a target. Semi-supervised uses labeled and unlabeled examples under additional assumptions. Reinforcement learning optimizes sequential decisions and feedback. A loss used for training is not always the business metric. A simple baseline provides a falsifiable starting point. For a class imbalance, a majority baseline can achieve high accuracy while detecting no positives. For regression, mean squared loss is minimized at the conditional mean under the model, while absolute loss corresponds to a median.

Generalization is about performance on the intended future distribution. Underfitting is poor fitting even on training data. Overfitting can appear as a large gap between training and honest validation. More model capacity, data or regularization changes this trade. Partition training, tuning and final evaluation and use metrics appropriate to rarity and decisions. Record reproducible configuration, data provenance and uncertainties.

## Interview and revision

Explain why predicting no positives can yield 98% accuracy and still fail the stated operational goal.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)

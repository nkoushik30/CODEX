# Supervised regression, classification and ensembles

Linear regression minimizes a loss over continuous outcomes. With an intercept the model behaves as a plane in feature space. High multicollinearity weakens coefficient interpretation. Bootstrap or regularization can help diagnose or reduce variance. Logistic regression models the log odds as a linear combination and turns score into probability through sigmoid for binary outcomes. Choose thresholds from costs and capacity, and inspect calibration. Naive Bayes approximates class-conditional feature independence, which can make probability estimates overconfident while giving a useful classifier.

Trees select splits by impurity reduction or regression error, and can overfit through depth or small leaves. Random forests average diverse trees, with randomization and sampling reducing correlation. Gradient boosting fits successive weak models to improve current loss, using residuals for squared error or loss gradients in general. Learning rate, depth and number of rounds interact. KNN estimates from neighboring samples and depends strongly on scale and distance in high dimensions. SVM margin and kernel choice introduce distinct optimization and scaling considerations. Evaluate under the same split and feature information across candidates.

## Interview and revision

Compare bagging and boosting by how learners depend on one another and what instability or bias concerns they target.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)

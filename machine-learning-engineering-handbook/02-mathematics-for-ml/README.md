# Linear algebra, calculus, probability and optimization

A data matrix `X` with n samples and d features has shape `(n,d)`. A weight vector `(d,)` produces one score per sample. The dot product is a weighted sum and its geometry relates to norms and angle. Covariance matrices measure joint variation, while eigenvectors identify invariant directions. Singular value decomposition expresses a matrix in singular directions and supports dimensionality reduction. A gradient vector collects partial derivatives. Chain rule propagates sensitivities through a composition. For mean squared loss `L=||Xw−y||²/n`, gradient is `(2/n)Xᵀ(Xw−y)`. The Hessian is `(2/n)XᵀX`, positive semidefinite. Linearly dependent columns can make different weights yield equal predictions.

Probability quantifies uncertainty under a model. Conditional probability is `P(A|B)=P(A∩B)/P(B)`. Bayes combines likelihood with priors. An expected value weights outcomes. Variance measures spread and covariance dependence in second moments. Bernoulli models binary outcomes and binomial counts independent equal-probability trials. Normal models continuous symmetric variation and is an approximation in some sampling settings. Hypothesis tests need specified assumptions and do not give probability a null is true. Entropy and cross-entropy quantify uncertainty and predictive mismatch under defined distributions. Gradient descent trades learning rate against stability. Check gradients numerically with a small perturbation in a smooth region.

## Interview and revision

Differentiate a covariance matrix eigenvector from a model coefficient. Verify matrix shapes before interpreting either.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)

# Probability distributions for Machine Learning

A distribution describes uncertainty over values. Choosing one implies support, shape and assumptions; a convenient family is not automatically a good model. This chapter develops Bernoulli, Binomial, categorical, Multinomial and Gaussian distributions, PMFs versus PDFs, parameterization, log probabilities, sampling and distribution shift. The local fixture computes a few scalar probabilities and does not fit distributions or establish empirical goodness of fit.

## Discrete distributions

Bernoulli(p) models one binary trial with success probability p. Its PMF is p for 1 and 1−p for 0; mean p and variance p(1−p). Binomial(n,p) counts successes across n independent trials with shared p: choose(n,k)pᵏ(1−p)ⁿ⁻ᵏ. Categorical assigns probabilities across K outcomes. Multinomial counts categories in n trials. A one-hot categorical label is not the same representation as a probability vector; training targets and predicted class probabilities have different meanings.

## Continuous distributions and density

A continuous variable has a probability density whose integral over a region gives probability. A PDF value can exceed one and is not itself the probability at an exact point. Gaussian/Normal(μ,σ²) has location μ and positive variance σ², with symmetric unbounded support. Always state whether a second parameter means standard deviation, variance, precision or log-scale. Mixtures and heavy-tailed families may better represent skew or outliers, depending on evidence.

## Likelihoods, logs and numerical care

For independent observations, joint likelihood is the product of per-example probabilities or densities; log likelihood is their sum. Use log PMFs and stable log-sum-exp for mixtures/normalization. A zero likelihood has negative-infinite log likelihood and calls for a declared model/smoothing response, not a silent epsilon without justification. Probability calibration and proper scoring rules such as log loss assess predicted probabilities; accuracy alone hides confidence errors. Compare held-out likelihood only when train/validation partitions respect time, entity and deployment context.

## Sampling and model checks

Random sampling uses a pseudorandom generator; seed and algorithm/version affect reproducibility. Validate support, parameter constraints and normalization. Check fitted distribution assumptions with plots and diagnostics, residual behavior, tail counts and held-out metrics. A statistically plausible marginal distribution may still miss dependencies or conditional structure. Do not assume independent samples merely because a model likelihood factorizes.

The pure-Python fixture implements Binomial PMF and Gaussian density over validated scalar inputs. Tests check boundary probabilities, known density and invalid parameters. It does not perform random sampling, parameter estimation, uncertainty intervals or distribution fit assessment. [SciPy continuous and discrete distributions](https://docs.scipy.org/doc/scipy/tutorial/stats.html), [NumPy random sampling](https://numpy.org/doc/stable/reference/random/index.html), [scikit-learn log loss](https://scikit-learn.org/stable/modules/generated/sklearn.metrics.log_loss.html).

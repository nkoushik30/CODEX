# Probability for Machine Learning

Probability models uncertainty in observations, labels, parameters and predictions. This chapter introduces sample spaces, events, conditional probability, independence, Bayes' theorem, random variables, expectation, variance, covariance and common distributions. The fixture covers finite discrete probability mass functions only; continuous densities, statistical estimation and causal claims require further material.

## Events, conditioning and independence

A sample space Ω lists possible outcomes and an event is a subset. Probability assigns values from zero to one, with total mass one. For events A and B with P(B)>0, P(A|B)=P(A∩B)/P(B). Independence means P(A∩B)=P(A)P(B), equivalently observing B does not change A's probability under the stated model. It is a model assumption, not a synonym for unrelated in everyday language. Conditional independence can hold given a variable even when marginal independence does not.

Bayes' rule reverses conditioning: P(A|B)=P(B|A)P(A)/P(B). In classification, the likelihood P(x|y) and prior P(y) combine into posterior P(y|x). Base rates matter: high sensitivity alone does not imply a high positive predictive value when the event is rare. State the conditioning population and avoid reading causal effects from conditional association.

## Random variables and moments

A random variable maps outcomes to numeric values. A discrete PMF p(x) sums to one. Expectation E[X]=Σx p(x) is a probability-weighted mean, not necessarily a possible outcome. Variance E[(X−E[X])²] measures spread in squared units; standard deviation is its square root. Covariance captures joint linear co-variation and is affected by units; correlation standardizes it but only describes linear association. For a transformation g(X), E[g(X)] generally differs from g(E[X]).

Bernoulli models a binary event; Binomial counts successes in fixed independent equal-probability trials; categorical represents one of K outcomes; Multinomial counts category outcomes. A Gaussian distribution is continuous and described by location and scale, but tails are unbounded. These are modeling choices, not guarantees that real data follows a distribution.

## Likelihood, log probability and ML

Likelihood treats observed data as fixed and model parameters as variable: L(θ)=p(data|θ). Maximizing likelihood estimates parameters under the chosen model; minimizing negative log likelihood is a common objective. For independent observations, log likelihood sums individual log probabilities, improving numerical stability. A low-probability observation may be surprising under a model but does not alone prove the model is wrong. Calibration, held-out evaluation and distribution shift matter. Do not confuse probability of data given parameters with probability of parameters given data.

The labs validate finite PMF normalization, expectation, variance, entropy and Bayes updating, then add data-based sample moments/covariance, a Wilson interval for a Bernoulli rate and a seeded percentile bootstrap. For example, zero observed successes does not imply a zero event rate; the interval makes uncertainty visible. Bootstrap resampling assumes the observed rows are representative and exchangeable; clustered, temporal or otherwise dependent data needs a matching resampling design. Tests use exact fixtures and a reproducible small bootstrap, not a study population or causal inference. [Probability axioms (OpenStax)](https://openstax.org/details/books/introductory-statistics), [SciPy probability distributions](https://docs.scipy.org/doc/scipy/tutorial/stats.html), [scikit-learn probability calibration](https://scikit-learn.org/stable/modules/calibration.html).

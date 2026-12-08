# Probability and statistics for AI engineering

**Priority:** P0 · **Prerequisites:** fractions, algebra and linear algebra. **Goal:** reason about uncertainty, data variation, model metrics and experiment results without mistaking a score for certainty.

## Random variables and distributions

A random variable maps outcomes to values. A probability distribution describes how likely those values are under a model. Discrete variables use probability masses; continuous variables use densities, where probability is area over an interval. Common distributions include Bernoulli (one binary event), categorical (one of several classes), binomial (count of successes in repeated trials), normal (continuous symmetric values) and Poisson (counts under assumptions about rate and independence). Distribution choice is an assumption; observed data should be inspected rather than forced into a convenient family.

The expected value is the long-run average under a distribution. Variance measures squared spread around the mean; standard deviation is its square root and returns to the original units. Covariance indicates whether two variables vary together; correlation normalizes covariance but only measures linear association. Neither proves causation. Outliers and skew can make means/correlations misleading, so inspect distributions and robust summaries.

## Conditional probability and Bayes' rule

Conditional probability `P(A|B)` is the probability of event A among cases where B holds. Bayes' rule updates a prior with evidence: `P(A|B)=P(B|A)P(A)/P(B)`. This explains why a classifier's positive predictive value depends on the base rate as well as sensitivity/specificity. A rare condition can yield many false positives even with a seemingly strong detector. Calibration asks whether predicted probabilities match empirical frequencies; a model can rank well and still be poorly calibrated.

## Sampling and estimates

A dataset is a sample from a target population. A sample statistic estimates a population quantity and varies across samples. The Central Limit Theorem gives conditions under which sample means approach a normal distribution as sample size grows; it does not say raw data become normal or eliminate bias. Confidence intervals express uncertainty under a procedure and assumptions; they are not a probability that a fixed parameter lies in one already computed interval under the frequentist interpretation.

A p-value is the probability, assuming a specified null model, of seeing data at least as extreme as observed. It is not the probability the null is true, nor an effect size. Repeated testing and flexible analysis increase false discoveries. Report effect size, uncertainty, sample selection and practical significance. Bootstrap resampling can estimate uncertainty when analytic assumptions are difficult, but resampling must respect dependence/groups/time structure.

## Likelihood and model fitting

A likelihood evaluates how probable observed data are under parameter values; maximum likelihood chooses parameters that maximize it. Negative log-likelihood is commonly optimized because sums and gradients are convenient. Cross-entropy for classification connects to likelihood under a categorical model. Optimization finds parameters for the chosen objective; it does not prove the objective matches product value. Metrics and decision thresholds are separate choices.

## Evaluation implications

Class imbalance changes the meaning of metrics. Precision is the fraction of predicted positives that are correct; recall is the fraction of actual positives found. Accuracy can be high by predicting the majority class. A confusion matrix makes error counts concrete. Threshold selection should reflect false-positive/false-negative impact and downstream review capacity. Report uncertainty and segment behavior, but protect small-group privacy and avoid overinterpreting small samples.

Data splits and experiment design determine what inference is valid. If examples share a user/document or temporal process, independent random sampling may underestimate uncertainty. Use group or time-aware splits, paired comparisons when the same cases are evaluated, and predefine primary measures where possible. Do not tune repeatedly on a held-out test set.

## Practical implementation

`../examples/stats_basics.py` calculates descriptive summaries and a Wilson interval for a binomial proportion. Wilson intervals behave better than the simple normal approximation for small samples/extreme proportions, but still rely on a binomial sampling model. The code is a teaching implementation, not a replacement for a validated stats package in safety-critical analysis.

### Guided task

For a binary classifier, compute precision, recall and accuracy from a confusion matrix. Create an imbalanced example where accuracy looks good while recall is poor. State which error matters to the user and why.

### Independent challenge

Compare two model versions on the same held-out cases. Choose a primary metric, estimate uncertainty with a paired bootstrap that respects user groups, and explain why repeated model selection on this set would bias the result.

## Common mistakes

- Interpreting correlation as causal effect.
- Calling p-value the probability the hypothesis is true.
- Reporting accuracy alone on imbalanced outcomes.
- Treating one train/test split as uncertainty-free.
- Bootstrapping individual rows when rows are clustered by user.
- Choosing the metric after seeing results without disclosure.
- Ignoring base rates when interpreting precision.
- Claiming a model is calibrated from ranking metrics alone.

## Assessment

1. Explain a Bernoulli variable and its parameter.
2. Distinguish variance and standard deviation.
3. What does conditional probability condition on?
4. Explain how base rate affects positive predictive value.
5. What does a p-value mean, and what does it not mean?
6. Why can repeated significance tests mislead?
7. What is the difference between ranking and calibration?
8. Why use group-aware splits or bootstrap samples?
9. Why is accuracy weak for rare positive outcomes?
10. What does a confidence interval procedure quantify?

Answers: binary distribution with success probability; squared-unit spread versus original-unit spread; the subset/event B; precision depends on prior prevalence and false positives; tail probability under a null, not probability null is true; multiple comparisons increase false positives; ranking orders examples, calibration aligns probabilities; dependencies violate iid assumptions; majority guessing can dominate; repeated-sampling coverage under procedure assumptions.

## Key revision notes

- Probability models describe uncertainty under assumptions.
- Expected value is a distribution-weighted mean.
- Variance is squared spread; standard deviation has original units.
- Correlation is not causation and misses nonlinear dependence.
- Bayes updates prior belief with evidence.
- Positive predictive value depends on prevalence.
- A p-value is conditional on the null model.
- Statistical significance is not practical importance.
- Confidence intervals require assumptions and sampling design.
- Bootstrap respects data dependence only when resampling units preserve it.
- Accuracy can hide minority-class failure.
- Precision and recall answer different operational questions.
- Calibration and discrimination are distinct properties.
- Thresholds reflect costs and human review capacity.
- Reusing a test set for tuning contaminates its role.

## References and research status

[OpenStax Introductory Statistics](https://openstax.org/details/books/introductory-statistics), [scikit-learn calibration](https://scikit-learn.org/stable/modules/calibration.html), and [NIST/SEMATECH e-Handbook](https://www.itl.nist.gov/div898/handbook/). External docs were not reachable in this batch (HTTP tunnel 403); verify details against current references before using for consequential decisions.

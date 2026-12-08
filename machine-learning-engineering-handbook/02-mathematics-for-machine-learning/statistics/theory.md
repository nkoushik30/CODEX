# Statistics for Machine Learning

Statistics uses samples to describe populations, estimate uncertainty and compare hypotheses. Machine learning evaluation depends on sampling design, estimands, dependence structure and uncertainty—not only a single score. This chapter covers descriptive statistics, estimators, sampling distributions, confidence intervals, bootstrap, hypothesis tests, multiple comparisons, effect sizes and leakage. The fixture computes descriptive moments and a normal-approximation interval for independent observations; that interval has assumptions and is not a universal guarantee.

## Samples, estimators and uncertainty

A population is the target collection/process; a sample is observed data drawn under a mechanism. An estimator is a rule applied to a sample; its estimate is a realized value. Bias, variance and consistency describe estimator behavior under repeated sampling/model assumptions. Sample mean estimates a population mean. Sample variance commonly uses n−1 for an unbiased estimate under independent identically distributed observations with finite variance. Skew, outliers and dependence can make simple summaries misleading.

A confidence interval procedure with nominal level 95% covers the fixed target parameter in 95% of repeated samples under its assumptions. It is not the probability that the fixed parameter lies inside this realized interval under frequentist interpretation. Bootstrap resamples observed units to approximate uncertainty; it must resample at the independent sampling unit (for example, users or groups), not blindly individual rows when observations cluster.

## Tests, effect sizes and multiplicity

A hypothesis test controls a long-run error rate under assumptions. A p-value is the probability, under the null model and test assumptions, of a statistic at least as extreme as observed; it is not the probability the null is true or the probability the result is “due to chance.” Statistical significance does not imply practical importance. Report effect sizes and intervals. Repeated testing inflates false-positive risk; predefine analyses or adjust/validate multiple comparisons.

## Evaluation design and leakage

Choose a metric that matches the decision: threshold, costs, calibration, ranking or regression error. Split by time, entity or group to represent deployment and avoid leakage. Keep model selection on validation data and reserve final test data. Confidence intervals must reflect the sampling unit and repeated experiment design. Compare models with paired evaluation when observations align. Account for hyperparameter selection and random-seed variation; a test set reused to select repeatedly is no longer an independent final assessment.

The lab computes mean, sample variance and a z-based interval for small independent data. Four tests cover exact examples and input constraints. It does not model clustering, heavy tails, finite-sample t uncertainty, multiple comparisons or model-selection bias. [NIST statistical methods](https://www.itl.nist.gov/div898/handbook/), [scikit-learn cross-validation](https://scikit-learn.org/stable/modules/cross_validation.html), [SciPy bootstrap](https://docs.scipy.org/doc/scipy/reference/generated/scipy.stats.bootstrap.html).

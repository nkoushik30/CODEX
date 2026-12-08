# Probability interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a sample space? | Set of modeled possible outcomes. | Omitting the model boundary. | Give a coin example. |
| 2 | What is an event? | Subset of outcomes. | Treating event as probability. | Complement? |
| 3 | What is conditional probability? | P(A∩B)/P(B), when P(B)>0. | Reversing the condition. | Explain denominator. |
| 4 | Define independence. | Joint probability factors into marginals. | Equating with disjointness. | Can disjoint events be independent? |
| 5 | What is conditional independence? | Independence after conditioning on specified variables. | Assuming marginal independence. | Give model use. |
| 6 | State Bayes' theorem. | P(A|B)=P(B|A)P(A)/P(B). | Ignoring base rate. | Screening example? |
| 7 | What is a random variable? | Numeric mapping from outcomes. | Saying it is random number alone. | Discrete example. |
| 8 | What is a PMF? | Probability mass assigned to discrete outcomes. | Forgetting sum one. | Validate one. |
| 9 | What is expectation? | Probability-weighted mean. | Assuming it is a possible value. | Example? |
| 10 | Define variance. | Expected squared deviation from mean. | Omitting squared units. | Standard deviation? |
| 11 | What does covariance measure? | Joint linear co-variation, scale-dependent. | Inferring causation. | Correlation relation? |
| 12 | What does correlation normalize? | Linear covariance by standard deviations. | Treating zero as independence universally. | Nonlinear relation? |
| 13 | What is entropy? | Expected information / uncertainty of a distribution. | Calling it model accuracy. | Uniform K categories? |
| 14 | What does Bernoulli model? | One binary trial. | Confusing with Binomial count. | Mean and variance? |
| 15 | What does Binomial model? | Success count over n independent equal-p trials. | Applying with varying probabilities. | Parameters? |
| 16 | What is categorical distribution? | One outcome among K categories. | Expecting counts. | Multinomial? |
| 17 | Define likelihood. | Probability of observed data as function of parameters. | Calling it posterior. | Prior's role? |
| 18 | Why use log likelihood? | Converts products to sums and improves numeric stability. | Claiming it changes optimum always. | When equivalent? |
| 19 | Why can multiplying probabilities underflow? | Many small floating values approach representational zero. | Ignoring scale. | Stable alternative? |
| 20 | What is calibration? | Predicted probabilities match empirical frequencies in groups/limits. | Confusing with accuracy. | How evaluate? |
| 21 | What is prevalence? | Event rate in the target population. | Using training prevalence blindly. | Why matters? |
| 22 | How does prevalence shift affect PPV? | Posterior positive probability changes even with fixed sensitivity/specificity. | Believing metrics transport unchanged. | Recompute how? |
| 23 | What is a prior? | Distribution over hypotheses/parameters before observed evidence. | Calling frequency necessarily subjective. | Posterior? |
| 24 | Why group train/test splits? | Avoid leakage from correlated entities across sets. | Randomly splitting rows. | Example entity? |
| 25 | What does the lab validate? | Tiny finite PMF calculations and input guards. | Claiming statistical estimation. | Next validation? |

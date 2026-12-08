# Probability distributions interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a PMF? | Mass at discrete outcomes summing to one. | Using for continuous density. | Support? |
| 2 | What is a PDF? | Density integrated over intervals for probability. | Calling point value probability. | Can exceed one? |
| 3 | Bernoulli use? | One binary trial with parameter p. | Confusing trial and count. | Variance? |
| 4 | Binomial assumptions? | Fixed n independent trials with shared p. | Applying with heterogeneous p. | PMF? |
| 5 | Categorical distribution? | One outcome among K with class probabilities. | Treating vector as one-hot. | Multinomial? |
| 6 | Gaussian parameters? | Mean μ and variance or standard deviation (state convention). | Mixing σ and σ². | Support? |
| 7 | What is a mixture model? | Weighted combination of component distributions. | Assuming one component per label necessarily. | Normalization? |
| 8 | Why log likelihood? | Products become sums and numerics improve. | Taking log of negative probability. | Zero case? |
| 9 | What is log-sum-exp for? | Stable computation of log of summed exponentials. | Directly exponentiating extreme values. | Derive shift. |
| 10 | Define support. | Values with possible nonzero probability/density. | Ignoring invalid samples. | Example? |
| 11 | What is a proper scoring rule? | Score optimized in expectation by honest predictive probabilities. | Confusing with accuracy. | Log loss? |
| 12 | Why assess calibration? | Check probabilities correspond to empirical frequencies. | Reporting only accuracy. | Reliability diagram? |
| 13 | How does overdispersion appear in counts? | Variance exceeds simple model's expected variance. | Naming cause from symptom. | Alternative? |
| 14 | Why can Normal fail on latency? | Symmetric unbounded shape may underrepresent skew/heavy tails. | Fitting mean only. | Metrics? |
| 15 | What is a random seed? | Initial state for pseudorandom sequence. | Guaranteeing deterministic full training. | Other randomness? |
| 16 | What is a one-hot vector? | Encoding one selected category with one active coordinate. | Treating it as distribution uncertainty. | Target encoding? |
| 17 | What is a likelihood? | Probability/density of observed data as parameter function. | Posterior over parameters. | Prior? |
| 18 | Why check distribution assumptions? | Model errors affect forecasts, uncertainty and tails. | Treating family as fact. | Diagnostic? |
| 19 | What is a quantile? | Value below which given probability mass lies. | Confusing with mean. | Tail evaluation? |
| 20 | What does a density unit mean? | Reciprocal units of modeled variable. | Treating as dimensionless mass. | Change units? |
| 21 | Why use grouped/time splits? | Respect dependence and deployment order. | Random splitting related rows. | Leakage example? |
| 22 | What is censoring? | Value/event is only partially observed under a process. | Treating censored as exact. | Survival model? |
| 23 | What is a zero-inflated model? | Mixture allowing extra zero process plus count distribution. | Assuming all zeros structural. | Validate how? |
| 24 | Why monitor distribution shift? | Deployment may violate training distribution assumptions. | Assuming train fit persists. | Which statistics? |
| 25 | What does this lab verify? | Scalar Binomial PMF and Normal PDF formulas/guards. | Claiming fit or sampling. | Next evidence? |

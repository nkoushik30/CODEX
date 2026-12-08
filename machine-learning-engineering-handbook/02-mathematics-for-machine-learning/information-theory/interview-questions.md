# Information theory interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is self-information? | −log p for an outcome. | Forgetting log base. | Units? |
| 2 | Define entropy. | Expected self-information. | Calling it semantic importance. | Deterministic case? |
| 3 | Uniform entropy over K outcomes? | log K. | Mixing bits/nats. | Base 2? |
| 4 | What is conditional entropy? | Expected residual uncertainty given another variable. | Negative value. | Bound? |
| 5 | What is cross-entropy? | Expected code/model cost under P using Q. | Reversing roles. | Classification? |
| 6 | Define KL divergence. | Expected log ratio log(P/Q). | Assuming symmetric. | Nonnegative? |
| 7 | When is KL infinite? | P positive where Q is zero. | Adding epsilon silently. | Objective effect? |
| 8 | Does KL satisfy metric triangle rule? | No; it is not a metric. | Treating as distance. | Asymmetry? |
| 9 | What is mutual information? | Reduction in uncertainty/dependence measure between variables. | Causal inference. | Formula? |
| 10 | MI of independent variables? | Zero. | Confusing finite sample estimate. | Conditional MI? |
| 11 | What is data-processing inequality? | Processing cannot increase info along Markov chain. | Claiming model utility. | Assumptions? |
| 12 | Categorical cross-entropy connection? | Negative log probability assigned to observed class. | Omitting target semantics. | Label smoothing? |
| 13 | What units does entropy use? | Bits for log base 2, nats for natural log. | Comparing mixed bases. | Convert? |
| 14 | What is perplexity? | Exponential average natural-log loss under defined tokenization. | Comparing tokenizers raw. | Normalize? |
| 15 | Why is entropy not privacy? | It lacks threat model/release guarantee. | Assuming randomness anonymizes. | Formal mechanism? |
| 16 | Why is MI estimation difficult? | Finite high-dimensional sample bias and variance. | Trusting point estimate. | Validation? |
| 17 | What does cross entropy optimize? | Expected negative log assigned target probability. | Treating as calibration proof. | Evaluate calibration. |
| 18 | What is a coding interpretation of KL? | Extra expected code length using Q instead of P. | Negative code costs. | Units? |
| 19 | Why is KL direction chosen deliberately? | Reference and approximation distributions have distinct roles. | Reversing terms. | Mode seeking? |
| 20 | What is conditional MI? | Dependence of X,Y given Z. | Confusing with MI always. | Causal caveat? |
| 21 | Does high MI imply prediction usefulness? | No; estimation, target and shift matter. | Causal/utility claim. | Test how? |
| 22 | How handle zero-probability predicted class? | Log loss infinite; use justified positive-support model. | Silent clipping. | Document? |
| 23 | What does log base change? | Scale/units, not qualitative ordering. | Mixing formulas. | Conversion factor? |
| 24 | Why same tokenization for perplexity? | Denominator and events differ. | Comparing incomparable rates. | Report what? |
| 25 | What does the finite lab validate? | Entropy, cross-entropy, KL and MI arithmetic on small distributions. | Sample estimation. | Next evidence? |

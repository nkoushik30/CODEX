# Probability distributions practical answers

1. P(1)=.2, P(0)=.8; mean .2, variance .16.
2. C(5,2)(.3)^2(.7)^3 = 0.3087.
3. Sum C(n,k)p^k(1-p)^(n-k)=1 by binomial theorem; also calculate for a small n.
4. Probability is integral over an interval; exact point mass is zero for a continuous distribution.
5. φ(0)=1/√(2π)≈.3989; φ(1)=e^(−1/2)/√(2π)≈.2420.
6. σ=√variance; variance has squared units while σ uses original units.
7. Categorical distribution is a probability vector; one-hot encodes one observed category, not uncertainty itself.
8. Independent observation products become sums of log probabilities, avoiding many underflow-prone multiplications.
9. Random row split can put future/related observations in training and validation, inflating performance; use chronological/grouped split.
10. Sum log probabilities and use log-sum-exp for sums in log space; define zero-probability handling explicitly.
11. Inspect residual shape, Q-Q behavior, heteroscedasticity and tail exceedances on held-out data with sample sizes.
12. Seed fixes pseudorandom sequence for a given implementation; algorithm/library/hardware or nondeterministic operations can still change exact outcomes.

# Probability practical answers

1. Ω={HH,HT,TH,TT}; examples: first-head {HH,HT}, exactly-one-head {HT,TH}, no-head {TT}.
2. Divide the joint count by the conditioning-column total; state denominator and population.
3. Verify P(A∩B)=P(A)P(B) within exact or sampling uncertainty.
4. Posterior = sensitivity×prevalence / (sensitivity×prevalence + false-positive-rate×(1−prevalence)); report that base rate can keep posterior modest.
5. If success probability p, mean p and variance p(1−p).
6. For n independent equal-p trials, mean np and variance np(1−p).
7. Uniform K categories has log₂K bits; concentrated masses have lower entropy.
8. For X∈{−1,1} equally likely, E[X]=0 but E[X²]=1.
9. Covariance has product units and scale; correlation is normalized linear association in [−1,1], neither alone implies causation.
10. L(p)=∏p^{xᵢ}(1−p)^{1−xᵢ}; log L=Σ[xᵢlog p+(1−xᵢ)log(1−p)].
11. Likelihood is a function of parameters given observed data; a posterior additionally requires a prior and normalization.
12. Bin predictions, compare average predicted probability to observed frequency with uncertainty, use held-out data and report sample sizes; calibration does not guarantee ranking or subgroup adequacy.

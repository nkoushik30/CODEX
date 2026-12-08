# Information theory scenario responses

## INFO-01
KL is asymmetric; D(P||Q) weights regions by P while D(Q||P) weights by Q and may diverge differently. State reference/approximation roles and verify formula/reduction.

## INFO-02
Log loss is infinite mathematically. Use a declared model with smoothing/positive support or constrained parameterization; do not silently clip without documenting changed objective.

## INFO-03
Use leakage-safe time/entity splits, estimate uncertainty, control selection bias/multiple features and validate downstream utility. MI alone is not causal or predictive under shift.

## INFO-04
Entropy measures uncertainty, not anonymity. Define attacker knowledge and release mechanism; evaluate re-identification risk and formal privacy guarantees if needed.

## INFO-05
Use identical tokenization, dataset, normalization and aggregation; report bits/nats per token or another common denominator. Raw perplexity is not comparable otherwise.

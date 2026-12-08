# Probability distributions scenarios

## DIST-01 · Count model overdispersed
Observed count variance greatly exceeds its mean, violating a basic Poisson model expectation. Compare alternatives and split evidence without assuming a specific cause.

## DIST-02 · Gaussian tails miss outages
Rare extreme latency is underpredicted by a Gaussian fit. Inspect tails, mixtures and conditional regimes; select an operationally relevant score.

## DIST-03 · Likelihood underflow
Batch probability becomes zero although every sample probability is positive. Replace the computation stably and test edge cases.

## DIST-04 · Category added by producer
A new label appears in production but is absent in training. Define unknown-category handling and schema evolution.

## DIST-05 · Random seed mismatch
Two training runs with the same seed differ. Trace all randomness and nondeterministic operations and define reproducibility scope.

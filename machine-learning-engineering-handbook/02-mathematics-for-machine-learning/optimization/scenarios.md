# Optimization scenarios

## OPT-01 · Loss diverges
Loss grows every iteration. Inspect gradient/update sign, learning rate, scaling, precision and optimizer state.

## OPT-02 · Training improves, validation worsens
Training objective declines while held-out metric degrades. Separate optimization from generalization and define stopping/model-selection rules.

## OPT-03 · Resume run differs
Checkpoint resume diverges from uninterrupted training. Identify missing optimizer, RNG, sampler and schedule state.

## OPT-04 · Adam and AdamW differ
Changing optimizer changes regularization behavior despite same nominal weight decay. Explain and test exact semantics.

## OPT-05 · Tiny training loss, poor class performance
Loss decreases but thresholded performance is unacceptable. Inspect labels, objective/metric mismatch, calibration and data splits.

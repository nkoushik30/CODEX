# Calculus scenario responses

## CALC-01
Check whether the applied update subtracts the gradient, whether the logged gradient is finite, and whether learning-rate units changed. Replay one batch and compare predicted local loss change with the actual small-step change. A single rising step can occur with stochastic batches; persistent divergence suggests an instability but does not alone identify its cause.

## CALC-02
Sweep several h values and compare absolute and relative error away from kinks; use float64 for the tiny check. Freeze randomness and state, isolate each operation, and check gradient accumulation and broadcasting. At nondifferentiable points compare a documented subgradient convention.

## CALC-03
Record per-layer activation and gradient norms, inspect saturation and data scale, then test one change at a time such as suitable initialization, normalization or residual paths. Chain-rule products can shrink or grow; no architectural remedy is universal.

## CALC-04
Measure gradient mean/variance over a fixed sample and monitor held-out objective. A larger batch can reduce sampling variance at greater compute/memory cost. Tune learning rate and schedule using a fixed protocol; define stopping from validation behavior rather than noisy training steps alone.

## CALC-05
A large Hessian condition number yields narrow and flat directions that challenge isotropic steps. Normalize features or test a preconditioner, compare convergence per compute and verify held-out metrics. Measure curvature rather than infer it solely from a slow curve.

# Calculus scenarios

Use analytical reasoning and tiny reproducible examples. Reference responses are in [solutions](solutions/scenarios.md).

## CALC-01 · Loss rises after an update
A training loss jumps after a parameter update. Examine gradient sign, learning rate, scaling, optimizer state and finite-value instrumentation. Supply a minimal reproduction and distinguish a derivative bug from an unstable step.

## CALC-02 · Gradient check mismatch
An automatic gradient disagrees with finite differences. Vary step size, inputs, precision and nondifferentiable points. Report absolute and relative errors and isolate the smallest failing operation.

## CALC-03 · Saturated model
Gradients vanish through a deep composition. Draw the computation graph and explain repeated chain-rule factors. Propose measurements and candidate architectural/initialization changes without promising a universal fix.

## CALC-04 · Mini-batch noise
Training updates fluctuate while the averaged loss trends down. Compare batch gradients, variance, batch size and learning-rate schedule; define a measured stopping/validation rule.

## CALC-05 · Ill-conditioned objective
One parameter direction converges quickly and another slowly. Relate Hessian eigenvalue scales to conditioning and compare feature scaling or preconditioning using a controlled experiment.

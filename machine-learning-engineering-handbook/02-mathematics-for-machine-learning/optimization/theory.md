# Optimization for Machine Learning

Optimization selects parameters to minimize or maximize an objective under constraints. Training behavior depends on objective geometry, data sampling, parameterization, step-size schedule and implementation. This chapter covers gradient descent, stochastic and mini-batch updates, momentum, adaptive methods, learning-rate schedules, regularization, constraints, convergence diagnostics and early stopping. The fixture compares simple update rules on one convex quadratic; its convergence does not generalize to deep models.

## Objective, gradient and constraints

An objective combines data loss and possibly regularization. Gradient descent updates θₜ₊₁=θₜ−ηₜ∇L(θₜ). Stochastic gradient descent estimates gradients from sampled examples; mini-batches trade gradient noise for compute and memory. Convexity and smoothness enable some convergence guarantees with appropriate step sizes, but non-convex neural objectives do not inherit all guarantees. Constraints may require projection, reparameterization or a constrained optimizer.

## Momentum and adaptive steps

Momentum accumulates a moving direction, smoothing noisy updates and accelerating consistent directions. Adaptive optimizers such as Adam combine first and second moment estimates with bias correction; epsilon placement and weight-decay semantics are implementation details. AdamW separates decoupled weight decay from gradient moments. These methods can improve practical training but do not guarantee generalization or a global optimum. Track optimizer state when resuming and record library/version/configuration.

## Learning rates, scaling and convergence

Learning-rate schedules may warm up, decay or respond to validation signals. Too-large rates overshoot/diverge; too-small rates make progress slow. Feature/gradient scale and conditioning affect stable step sizes. Monitor training and validation objectives, gradient norms, parameter norms, update-to-weight ratio, nonfinite values and learning rate. Early stopping selects based on validation policy and may require restoring the best checkpoint. Do not tune repeatedly against a final test set.

The lab implements plain gradient descent and momentum on f(w)=½||w−t||², then adds a small NumPy tanh classifier trained with Adam on a seeded synthetic XOR split. It checks analytic backprop against central differences, training loss, held-out validation loss, and restoration of the best validation weights. The validation split controls early stopping and is not a final unbiased test set. This manual NumPy implementation does not establish PyTorch/TensorFlow parity, real-data generalization, accelerator behavior, or benchmark performance. [PyTorch optimizer documentation](https://pytorch.org/docs/stable/optim.html), [Adam paper](https://arxiv.org/abs/1412.6980), [AdamW paper](https://arxiv.org/abs/1711.05101).

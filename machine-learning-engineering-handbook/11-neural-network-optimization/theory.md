# Neural Network Optimization

Optimization updates model parameters to reduce training loss. It is distinct from model selection: optimizer settings are chosen using training/validation evidence, while final generalization is measured on held-out data.

## Gradient descent families

SGD uses a noisy minibatch gradient. Momentum accumulates a decayed velocity, smoothing directions and accelerating consistent gradients. Adam adapts per-parameter first and second moments with bias correction; its defaults are useful baselines, not guarantees. AdamW decouples weight decay from adaptive gradient scaling. L2 regularization adds a penalty to the objective; under adaptive optimizers it is not always equivalent to decoupled weight decay.

## Learning rate and stability

Learning rate is often the most influential optimizer setting. Warmup, cosine/step decay and plateau schedules change it according to training progress; define step units and checkpoint scheduler state. Gradient clipping limits extreme updates but cannot fix bad data, loss scaling or wrong gradients. Batch size changes gradient noise, memory use and optimization dynamics. Monitor loss, gradient norms, update/weight norms, finite values and validation metrics. Divergence can come from learning rate, initialization, malformed targets, numerical overflow or incorrect batching.

## Reproducibility and validation

Seed sources of randomness, record optimizer state/config and checkpoint resumable state. Compare optimizers on identical splits, budgets and metrics, with multiple seeds when variability matters. Tune on validation without repeatedly consulting the final test. References: [PyTorch optimizers](https://pytorch.org/docs/stable/optim.html), [Adam paper](https://arxiv.org/abs/1412.6980), [Decoupled Weight Decay](https://arxiv.org/abs/1711.05101), [SGD with momentum](https://distill.pub/2017/momentum/).

The lab implements one SGD-with-momentum update on NumPy arrays and verifies an exact scalar step. It does not train a network or compare convergence.

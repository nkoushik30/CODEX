# Deep Learning Fundamentals

A neural network composes parameterized transformations and nonlinear activations. Training minimizes a loss over data using gradients. Distinguish model capacity, optimization, generalization, data quality and evaluation; a falling training loss alone does not show useful learning.

## Forward pass and gradients

For layers `h = f(Wx+b)`, forward propagation computes activations and loss; backpropagation applies chain rule to obtain parameter gradients. Mini-batch SGD updates parameters using gradient estimates; learning rate controls step size. Momentum accumulates direction; Adam adapts first/second moments, with bias correction. Weight decay regularizes parameter magnitude (decoupled AdamW differs from L2 penalty in Adam). Initialization (Xavier/Glorot, He) preserves activation/gradient scale under assumptions. ReLU can die for always-negative preactivations; GELU/SiLU are alternatives.

## Training stability and generalization

Normalize inputs using training statistics; BatchNorm uses batch/running statistics, LayerNorm normalizes per example feature groups. Dropout randomly masks activations in training and is disabled/adjusted for evaluation. Early stopping selects validation checkpoint. Data augmentation must preserve label. Gradient clipping bounds exploding gradients. Learning-rate warmup/scheduling, batch size, mixed precision and accumulation affect optimization and resource use. Overfit appears as train/validation gap; remedies include more data, regularization, capacity change, augmentation and leakage check. Underfit shows high error on both.

## Loss, metrics and experiments

Choose loss to match label/task: cross-entropy for classification, regression losses, contrastive or ranking objectives as needed. Logits are unnormalized scores; softmax converts to probabilities but calibration is separate. Handle imbalance via sampling/weights and report per-class metrics. Seed controls randomness but full determinism may be backend/hardware dependent. Track code/data/config/checkpoint versions, experiment, hardware and metrics. Separate train/validation/test, tune only on validation and evaluate final test once.

## References

- [PyTorch autograd](https://pytorch.org/docs/stable/autograd.html)
- [Deep Learning book](https://www.deeplearningbook.org/)
- [Adam paper](https://arxiv.org/abs/1412.6980)

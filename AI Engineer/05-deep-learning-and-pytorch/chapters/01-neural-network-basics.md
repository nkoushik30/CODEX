# Neural network fundamentals

**Priority:** P0 · **Prerequisites:** linear algebra, calculus intuition and supervised learning. **Goal:** explain a neural network's forward computation, training signal and common generalization failures.

## Neuron and layer

A basic unit computes an affine transform `z = wᵀx + b`, then applies an activation `a = φ(z)`. A layer applies this to many units. Parameters are weights/biases learned from data; architecture describes their connections. Without a nonlinear activation between affine layers, a stack is still one affine function. Nonlinearities such as ReLU, sigmoid and tanh allow richer functions but have distinct gradient/saturation behavior.

A network maps an input tensor through layers to output logits or values. For classification, logits are often converted to probabilities with sigmoid/softmax for interpretation or loss calculation. Use numerically stable fused loss implementations when available; manually applying softmax and logarithms can underflow/overflow.

## Loss, gradient and optimization

A loss quantifies mismatch between prediction and target under a chosen objective. Mean squared error is common in regression; cross-entropy is common for classification. The objective encodes assumptions and may not directly represent user utility. Gradients measure local sensitivity of loss to parameters. Backpropagation applies the chain rule through the computation graph to efficiently calculate gradients.

Gradient descent updates parameters opposite the gradient. Stochastic/minibatch variants estimate the full-data gradient from subsets. Learning rate controls step size; too large can diverge, too small can learn slowly. Momentum/Adam track gradient statistics but do not remove the need for validation. Batch size, data order, normalization and initialization affect optimization.

```mermaid
flowchart LR
  X[Input batch] --> F[Forward pass]
  F --> L[Loss vs target]
  L --> B[Backpropagate gradients]
  B --> O[Optimizer update]
  O --> F
```

The loop repeats over batches/epochs. Validation runs without gradient updates. Keep test evaluation separate from decisions about architecture and hyperparameters.

## Initialization, normalization and regularization

Initialization sets starting weights to control signal/gradient scale. Poor scale can produce vanishing or exploding gradients. Normalization layers can stabilize activations but maintain running statistics or batch-dependent behavior; train/eval mode matters. Dropout randomly masks units during training as regularization and is typically disabled at inference. Weight decay penalizes parameter magnitude. Early stopping selects a checkpoint by validation metric. Regularization is not a substitute for representative data or leakage-safe evaluation.

## Training and generalization

Training loss decreases as the optimizer fits observed examples; validation loss estimates unseen performance under the validation distribution. Train loss much lower than validation may indicate overfitting, distribution mismatch or preprocessing inconsistency. Both high may indicate underfitting, bad learning rate, label noise, bug or insufficient model capacity. Learning curves and tiny-batch overfit tests help separate implementation bugs from generalization issues.

Use deterministic seeds where possible and record framework, hardware, dataset, code, configuration and checkpoint. GPU kernels and distributed reductions can remain nondeterministic. Precision modes affect memory/speed/accuracy and require validation. Checkpoint model plus optimizer/scheduler state if training must resume faithfully.

## Practical tasks

1. Implement a tiny neural classifier and verify tensor shapes/finite loss on a synthetic dataset.
2. Deliberately overfit a tiny batch to check gradient flow, then add validation and regularization.
3. Compare two learning rates and plot training/validation loss; diagnose divergence vs overfit.
4. Save/reload a checkpoint and verify equivalent predictions within tolerance.

## Troubleshooting

- **Loss is NaN:** check input/label range, loss/activation pairing, learning rate, normalization and finite gradients.
- **Loss never changes:** check optimizer includes parameters, gradients exist, labels/shape align and model is in training mode.
- **Train improves, validation worsens:** overfit or distribution/split mismatch; inspect curves and examples.
- **Inference differs from training:** call eval mode, load correct checkpoint, apply same preprocessing and dtype.
- **GPU out of memory:** inspect batch/sequence size, activations, precision and retained computation graphs; reduce bounded workload and profile.

## Assessment

1. Why are nonlinear activations needed?
2. What does backpropagation compute?
3. How do logits differ from probabilities?
4. What can a large learning rate cause?
5. Why can training loss not establish generalization?
6. Why must dropout behavior differ between train/eval?
7. What does overfit-a-tiny-batch test reveal?
8. What state may a training checkpoint need?
9. Why can fixed seeds fail to guarantee identical GPU results?
10. How can a loss become non-finite?

## Key notes

- A layer is affine transform plus activation.
- Stacked affine layers without nonlinearities remain affine.
- Loss choice defines what training optimizes.
- Backprop applies chain rule efficiently.
- Learning rate controls update size.
- Training mode and evaluation mode can differ.
- Normalization state can affect inference.
- Validation is for selection; test is final estimate.
- Overfit tiny batch to debug learning ability.
- Check shapes, labels and gradient presence.
- NaN often traces to scale, invalid values or unstable loss.
- Save full optimizer state to resume training.
- Record model/data/configuration versions.
- GPU determinism has limits.
- Profile before optimizing throughput.

## References and research status

[PyTorch autograd](https://pytorch.org/docs/stable/notes/autograd.html), [Neural Networks tutorial](https://pytorch.org/tutorials/beginner/blitz/neural_networks_tutorial.html), and [Deep Learning book](https://www.deeplearningbook.org/). Network access returned HTTP tunnel 403; framework-specific behavior and code were not executed.

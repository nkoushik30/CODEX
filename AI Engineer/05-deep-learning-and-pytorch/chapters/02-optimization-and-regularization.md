# Optimization, regularization and training stability

**Priority:** P0 · **Prerequisites:** neural network forward/backward pass and loss. **Goal:** diagnose training dynamics and choose controls that improve generalization without hiding data or implementation problems.

## Gradient descent and learning rate

For parameters `θ`, gradient descent updates `θ ← θ - η∇L(θ)`, where `η` is the learning rate and `L` is loss. A learning rate too large can overshoot/diverge; too small can make progress slow or stall. Minibatch gradients are noisy estimates, which can help optimization but make curves fluctuate. Track training and validation curves, gradient norms and learning rate schedule.

Momentum accumulates a smoothed direction from prior gradients. Adam adapts per-parameter step scales using moving averages of gradient and squared gradient; decoupled weight decay differs from adding an L2 term to the loss. Optimizer choice is not independent of learning rate, batch size, architecture or schedule. Compare under a controlled protocol.

Schedulers reduce or vary learning rate over training. Warmup can stabilize early steps in some transformer setups; cosine/step schedules have different assumptions. Select schedules using training/validation evidence and record them. A schedule should not be used to compensate for an invalid data pipeline.

## Regularization

Regularization constrains model behavior or effective capacity to reduce overfitting. L2/weight decay discourages large parameters; dropout randomly masks activations during training; data augmentation applies label-preserving transformations; early stopping selects a checkpoint using validation. Each method can hurt if assumptions fail: augmentation may change labels, dropout can be inappropriate for certain architectures, and early stopping can overfit a repeatedly inspected validation set.

Batch normalization uses batch statistics during training and running estimates in evaluation; very small or shifting batches can destabilize estimates. Layer normalization normalizes within each example's feature dimension and is common in sequence models. Their placement and train/eval behavior matter. Gradient clipping caps gradient norm/value to limit extreme updates; it is a guardrail, not a root-cause fix.

## Stability diagnostics

- **Loss explodes:** inspect learning rate, input/target scale, invalid labels, gradient norms, normalization and mixed precision.
- **Loss is flat:** verify gradients exist, parameters are in optimizer, model is in train mode, and labels align.
- **Train improves, validation worsens:** inspect overfitting, split shift, leakage, preprocessing and checkpoint selection.
- **Run-to-run variance is high:** record seeds, data order, hardware, libraries, kernels and distributed behavior; report variability.
- **Memory grows each step:** check retained computation graphs, stored tensors with gradients and checkpointing/batch sizing.

## Precision and checkpoints

Mixed precision can improve throughput and reduce memory on supported hardware but can introduce underflow/overflow; use framework-supported autocasting/scaling and validate convergence/quality. Gradient accumulation simulates a larger batch with memory trade-offs, but changes optimization characteristics compared with a true large batch. Profile throughput and peak memory rather than assuming a speedup.

A resumable checkpoint may include model weights, optimizer/scheduler state, mixed-precision scaler, epoch/step, random generator states, configuration and dataset/model identifiers. Save atomically and protect access. A weights-only export for inference is not sufficient for exact training resume.

## Practical tasks

1. Compare two learning rates and plot train/validation loss; identify divergence, slow convergence and overfitting.
2. Compare no regularization vs weight decay/dropout using the same split and report variance.
3. Simulate gradient clipping on a toy network and explain why it does not fix bad labels or input scale.
4. Save/resume a training run and compare metrics/checkpoint metadata.

## Assessment

1. What role does learning rate play?
2. How does minibatch gradient differ from full-batch gradient?
3. Why distinguish Adam weight decay from L2 loss penalty?
4. What does dropout do during training and evaluation?
5. How can augmentation damage labels?
6. Why can BatchNorm fail with tiny batches?
7. What does gradient clipping protect against and what does it not fix?
8. Why keep optimizer state in a resumable checkpoint?
9. What does mixed precision risk?
10. Why is a training schedule not a substitute for clean data?

## Key notes

- Learning rate strongly affects convergence/stability.
- Optimizer, batch size and schedule interact.
- Minibatch gradients are noisy estimates.
- Regularization encodes assumptions about acceptable models.
- Augmentation must preserve task labels.
- Dropout is typically disabled at evaluation.
- BatchNorm tracks running statistics; LayerNorm behaves differently.
- Gradient clipping is a guardrail, not root-cause repair.
- Validation-based early stopping can overfit repeated decisions.
- Mixed precision requires quality and stability checks.
- Gradient accumulation changes optimization behavior.
- Checkpoint model and optimizer state for resumption.
- Save checkpoints atomically and with lineage metadata.
- Record hardware/software and nondeterminism limits.
- Profile actual memory and throughput.

## References and research status

[PyTorch optimizer docs](https://pytorch.org/docs/stable/optim.html), [AMP](https://pytorch.org/docs/stable/amp.html), [checkpointing](https://pytorch.org/tutorials/recipes/recipes/saving_and_loading_a_general_checkpoint.html). Sources could not be fetched due to HTTP tunnel 403; these details are not verified against the current release.

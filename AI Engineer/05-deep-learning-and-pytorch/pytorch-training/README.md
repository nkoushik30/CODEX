# Deep learning and PyTorch training

**Priority:** P0 · **Goal:** train and diagnose a small neural model reproducibly.

## Tensors and autograd

Tensors carry shape, dtype and device. Shape mismatches often reveal a modeling error; make dimensions explicit in notes. Autograd tracks operations to compute gradients. A typical training step clears prior gradients, runs forward computation, calculates a scalar loss, backpropagates, and updates parameters. Evaluation should disable gradient tracking and use inference/eval modes appropriately.

```python
for epoch in range(epochs):
    model.train()
    for features, labels in train_loader:
        optimizer.zero_grad(set_to_none=True)
        logits = model(features)
        loss = loss_fn(logits, labels)
        loss.backward()
        optimizer.step()
    model.eval()
```

The snippet is illustrative; data shapes, loss, device placement and metrics depend on the task. Avoid reporting test metrics during hyperparameter tuning.

## Training behavior

Learning rate, batch size, initialization, optimizer, regularization and data quality interact. Monitor train and validation curves. Training loss falling while validation loss rises suggests overfitting; both flat may indicate a broken gradient path, poor scale or unsuitable learning rate. Gradient clipping can help certain unstable runs but should not conceal a deeper bug.

Save checkpoints with model, optimizer, epoch, configuration, dependency versions and dataset reference when resuming matters. Store weights safely and verify provenance. GPU memory, precision and determinism vary by hardware/software.

## Practical tasks

1. Train a small classifier; record config, seed, metrics, versions and checkpoint.
2. Overfit a tiny batch deliberately to verify the model can learn, then restore correct training.
3. Compare a regularized and unregularized run using validation curves and error inspection.

## References

PyTorch tutorials: <https://pytorch.org/tutorials/> · reproducibility notes: <https://pytorch.org/docs/stable/notes/randomness.html>

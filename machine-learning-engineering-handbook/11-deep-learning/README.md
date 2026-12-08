# Neural networks, backpropagation and optimization

A dense layer computes `XW+b`; dimensions must align. Composing linear layers remains linear without activations. ReLU offers simple gradients with inactive regions, while sigmoid and tanh can saturate. Cross-entropy compares predicted categorical distributions against labels. With logits, use a stable log-sum-exp or a framework loss accepting logits. Applying softmax first changes what a logits-based loss expects. Backpropagation propagates gradients by chain rule from loss to parameters. PyTorch autograd records operations when needed, then accumulates gradients in parameter `.grad`. Clear gradients deliberately between independent batches. Evaluation mode and disabled gradient recording serve different purposes.

SGD uses noisy minibatch gradients. Momentum and Adam adapt the update dynamics, and learning rate schedules affect convergence. Generalization depends on data, architecture, augmentation and regularization. Dropout and batch normalization may behave differently in training and evaluation. Record seeds, batch size, optimizer, environment and stopping criteria. Use validation for decisions and inspect learning curves and slice metrics rather than optimizing aggregate train loss.

## Interview and revision

Derive the gradient of a scalar squared error through one affine layer and identify where the activation derivative enters.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [PyTorch 2.8 autograd mechanics](https://raw.githubusercontent.com/pytorch/pytorch/v2.8.0/docs/source/notes/autograd.rst)
- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)

# Neural Network Fundamentals

A feed-forward neural network composes affine transformations and nonlinear activations. Without a nonlinearity, stacking affine layers is equivalent to one affine map. Training adjusts parameters to reduce an objective on examples while controlling generalization.

## Forward pass and representation

For layer input `x`, weights `W` and bias `b`, compute `z = Wx + b`, then `a = phi(z)`. Hidden layers learn representations; output activation and loss must match the task. Sigmoid maps a scalar to (0,1), softmax maps logits to class probabilities (with numerical stabilization), and ReLU is `max(0,z)`. Initialization scale affects saturation and gradient flow. Batch shape and axis conventions must be explicit.

## Loss and backpropagation

A loss defines training pressure, not just reporting. Binary cross-entropy with logits combines sigmoid and log loss stably; multiclass cross-entropy pairs logits with class labels. Backpropagation applies the chain rule from output loss to each parameter. Gradients can vanish/explode through depth, saturation or poor scaling. Gradient descent updates `theta <- theta - eta * grad`; learning rate and batch size affect convergence/noise. Regularization, normalization, residual paths, initialization and optimizers address different failure modes.

## Generalization and debugging

Training loss alone cannot establish generalization. Use validation splits that match deployment, monitor learning curves, compare a simple baseline, inspect class imbalance and check for leakage. Verify gradients numerically on tiny problems, check finite values and overfit a tiny batch as a debugging test. References: [Deep Learning book: feedforward networks](https://www.deeplearningbook.org/contents/mlp.html), [PyTorch autograd](https://pytorch.org/tutorials/beginner/basics/autogradqs_tutorial.html), [Glorot & Bengio initialization](http://proceedings.mlr.press/v9/glorot10a.html), [He initialization](https://arxiv.org/abs/1502.01852).

The lab implements a single sigmoid neuron and analytic binary-cross-entropy gradients; finite differences check the derivative on one small example. It is a teaching fixture, not a neural training framework.

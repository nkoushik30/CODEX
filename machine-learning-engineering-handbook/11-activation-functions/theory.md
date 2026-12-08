# Activation Functions

Activation functions introduce nonlinearity and shape signal/gradient flow. Select them with the layer, output meaning, initialization, loss and optimizer in mind; no activation is universally best.

## Common functions

Sigmoid `1/(1+exp(-x))` is bounded in (0,1), useful for binary probability outputs with a matching loss, but saturates and has small derivatives at large magnitudes. Tanh is zero-centered and bounded in (-1,1), but also saturates. ReLU `max(0,x)` is cheap and often effective in hidden layers; negative inputs have zero gradient, producing inactive units. Leaky ReLU keeps a small negative slope. GELU smoothly gates inputs and is common in transformer architectures. Softmax normalizes a vector of logits into class probabilities; compute stably by subtracting the maximum logit and pair with a compatible cross-entropy loss.

## Derivatives and initialization

Gradients multiply through each layer, so activation saturation/dead regions combine with depth and initialization to influence optimization. Xavier/Glorot initialization targets signal flow for symmetric activations; He initialization scales for ReLU-like activations. Derivative conventions at nondifferentiable points (such as ReLU at zero) are implementation choices. Use logits-based losses for numerical stability rather than composing unstable probability/log operations by hand.

## Selection and validation

Match output activation/loss to the task: binary logits with BCE-with-logits, multiclass logits with cross-entropy, and linear outputs for unconstrained regression. Check activation and gradient distributions, finite values and dead-unit rates. Compare choices using a fixed validation protocol; control other factors and random seeds. References: [PyTorch activation functions](https://pytorch.org/docs/stable/nn.functional.html), [Glorot & Bengio](http://proceedings.mlr.press/v9/glorot10a.html), [He et al.](https://arxiv.org/abs/1502.01852), [Hendrycks & Gimpel GELU](https://arxiv.org/abs/1606.08415).

The lab implements sigmoid, tanh, ReLU and stable softmax for small NumPy inputs; tests check known values and probability normalization, not training quality.

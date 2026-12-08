# Calculus for Machine Learning

Calculus describes local change and accumulation. In machine learning it explains sensitivity of a loss to parameters and motivates gradient-based optimization. This chapter introduces derivatives, partial derivatives, chain rule, gradients, Jacobians, Hessians, directional derivatives, numerical differentiation and optimization. The runnable fixture uses a convex quadratic; it does not represent every non-convex training problem.

## Derivative and local approximation

For scalar function f, the derivative at x is the limit of the difference quotient when that limit exists: f'(x)=lim(h→0)(f(x+h)-f(x))/h. It is the slope of the best local linear approximation, not an average change over a wide interval. For f(x)=x², f'(x)=2x. The derivative is local and depends on the point; discontinuities and corners may lack an ordinary derivative.

For f(x₁,…,xₙ), the gradient is the vector of partial derivatives. It points in the direction of greatest local increase under the usual Euclidean metric; its negative is the steepest local decrease. A directional derivative in direction v is ∇f(x)·v (for a unit vector, change per unit distance). A Jacobian collects output-coordinate derivatives for vector-valued functions; a Hessian collects second partial derivatives and describes local curvature. Shapes and row/column conventions matter when composing these objects.

## Chain rule and backpropagation

For composition f(g(x)), the chain rule multiplies local derivatives. In a computational graph, each node's derivative is combined with the upstream gradient, producing reverse-mode automatic differentiation: backpropagation. For a scalar loss and many parameters, reverse mode computes the gradient efficiently relative to one forward evaluation, though memory, checkpointing and operation support matter. A non-differentiable activation can still have a derivative almost everywhere or a chosen subgradient, as with ReLU at zero. Gradient flow does not imply that the objective is convex or that optimization finds a global minimum.

## Numerical derivatives and gradient descent

A central finite difference estimates f'(x) using (f(x+h)-f(x-h))/(2h). Too-large h has truncation error; too-small h suffers cancellation and floating-point error. Compare numerical and analytic gradients on deterministic smooth functions and use a relative tolerance. Gradient descent updates θ←θ−η∇L(θ), where η is a learning rate. A large rate may diverge or oscillate; a small rate may progress slowly. Stochastic mini-batch gradients add sampling noise. Scaling, conditioning, initialization, regularization, optimizer state, stopping criteria and validation metrics influence training.

The local lab minimizes f(w)=Σᵢ(wᵢ−tᵢ)²/2, whose exact gradient is w−t. A companion [optimization lab](../optimization/lab/tiny_network.py) computes vector-Jacobian backpropagation for a two-layer network and checks selected parameter gradients against central differences. This makes the chain rule concrete for higher-dimensional parameters without using a framework's automatic differentiation. The synthetic XOR training check does not imply deep-network convergence or real-data generalization. [Calculus overview (OpenStax)](https://openstax.org/details/books/calculus-volume-1), [PyTorch autograd notes](https://pytorch.org/docs/stable/notes/autograd.html), [NumPy floating-point documentation](https://numpy.org/doc/stable/user/misc.html).

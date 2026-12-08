# Calculus interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What does a derivative measure? | Local rate of change / slope of local linear approximation. | Calling it a global average. | Give x² example. |
| 2 | Define a partial derivative. | Change with respect to one coordinate holding others fixed. | Forgetting coordinates. | Give a two-variable example. |
| 3 | What is a gradient? | Vector of partial derivatives of a scalar function. | Mixing row/column convention. | What direction does it point? |
| 4 | What is a directional derivative? | Local change along a specified direction. | Forgetting unit scaling. | Express with a dot product. |
| 5 | What does the Jacobian represent? | Derivatives of vector outputs with respect to vector inputs. | Reversing axes without saying so. | State its shape. |
| 6 | What does the Hessian represent? | Second partial derivatives and local curvature. | Claiming it proves global convexity automatically. | What is positive semidefinite? |
| 7 | State the chain rule. | Derivative of a composition combines local derivatives. | Treating layers independently. | Link to backprop. |
| 8 | What is backpropagation? | Reverse-mode accumulation of derivatives through a computation graph. | Calling it the optimizer. | What does it return? |
| 9 | Why use reverse mode for scalar loss? | It computes many input derivatives efficiently relative to forward evaluations. | Claiming zero memory cost. | Name a memory tradeoff. |
| 10 | What is a subgradient? | A generalized slope choice for suitable nonsmooth functions. | Assuming every kink has a unique derivative. | ReLU at zero? |
| 11 | Define central finite difference. | Symmetric difference quotient around the point. | Using too large a step blindly. | Why sweep step sizes? |
| 12 | What are truncation and cancellation errors? | Approximation error from finite h and rounding from subtracting close values. | Expecting smaller h always helps. | What precision helps? |
| 13 | What is gradient descent? | Parameters update opposite the loss gradient scaled by a step size. | Confusing gradient with update sign. | Write the rule. |
| 14 | What happens with too-large learning rate? | Oscillation or divergence may occur. | Assuming monotonicity for all objectives. | How diagnose? |
| 15 | What is a mini-batch gradient? | Estimate from a subset of training examples. | Assuming it equals full data gradient. | What affects variance? |
| 16 | What is a convex function? | Every segment lies above its chord; local minima are global under standard conditions. | Inferring convexity from one curve. | Give a quadratic test. |
| 17 | Does gradient descent guarantee a global minimum for deep nets? | No; objective and optimization conditions matter. | Overstating guarantees. | What can be measured? |
| 18 | Why scale features? | Scales can improve conditioning and optimization behavior. | Claiming scaling fixes all problems. | How validate? |
| 19 | What is a vanishing gradient? | Gradient magnitude shrinks through computation paths. | Confusing with zero loss. | Which measurements help? |
| 20 | How does Hessian conditioning matter? | Unequal curvature scales make isotropic steps difficult. | Using condition number as sole diagnosis. | Candidate intervention? |
| 21 | Why gradient-check autodiff? | To detect local implementation or wiring errors on small cases. | Treating it as quality evaluation. | How select h? |
| 22 | What does a learning-rate schedule change? | Step size over training time or events. | Ignoring schedule state. | What evidence guides it? |
| 23 | What are regularization gradients? | Derivatives of penalty terms add to objective gradients. | Forgetting objective definition. | L2 example? |
| 24 | Why use validation data? | Estimate behavior beyond optimized training samples. | Tuning on final test set. | Define data split role. |
| 25 | What limits the provided calculus lab? | It checks tiny exact quadratic behavior, not deep models or generalization. | Generalizing fixture results. | Name a next validation layer. |

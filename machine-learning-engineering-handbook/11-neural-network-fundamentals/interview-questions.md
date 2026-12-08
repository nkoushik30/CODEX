# Neural Network Fundamentals interview questions and answers

1. **Question:** What does a dense layer compute?
   **Answer:** Affine transform Wx+b followed by a nonlinearity.

2. **Question:** Why add nonlinear activations?
   **Answer:** They let stacked layers represent nonlinear functions.

3. **Question:** What is backpropagation?
   **Answer:** Chain-rule computation of loss gradients through model operations.

4. **Question:** What does sigmoid output?
   **Answer:** A scalar in (0,1), often interpreted as binary probability after calibration assumptions.

5. **Question:** What does ReLU compute?
   **Answer:** max(0,z).

6. **Question:** What does softmax do?
   **Answer:** Maps logits to normalized class probabilities.

7. **Question:** Why use logits loss?
   **Answer:** Numerically stable combined formulation avoids explicit probability clipping in common APIs.

8. **Question:** What is gradient descent update?
   **Answer:** Parameter minus learning rate times gradient.

9. **Question:** What does learning rate control?
   **Answer:** Update step scale.

10. **Question:** What is vanishing gradient?
   **Answer:** Gradients shrink across layers, limiting earlier parameter learning.

11. **Question:** What is exploding gradient?
   **Answer:** Gradient magnitude grows excessively and destabilizes updates.

12. **Question:** Why initialize weights carefully?
   **Answer:** Control activation/gradient scale at start of training.

13. **Question:** Why include bias?
   **Answer:** Allows affine shift independent of input.

14. **Question:** What is a batch dimension?
   **Answer:** Axis representing examples processed together.

15. **Question:** What does training loss measure?
   **Answer:** Objective on training examples, not generalization.

16. **Question:** Why use validation split?
   **Answer:** Model selection/early stopping on held-out data.

17. **Question:** What is overfit-a-tiny-batch test?
   **Answer:** Debugging check that the network can fit a small controlled subset.

18. **Question:** Why finite-difference gradients?
   **Answer:** Approximate derivative numerically to check analytic/autodiff gradients.

19. **Question:** What does gradient clipping address?
   **Answer:** Caps large gradients; it does not solve every instability.

20. **Question:** What does regularization do?
   **Answer:** Constrains/penalizes parameter behavior to affect fit and generalization.

21. **Question:** Why check tensor shapes?
   **Answer:** Axis mistakes can yield valid but incorrect calculations.

22. **Question:** What is universal approximation not?
   **Answer:** A guarantee of easy training, good finite-data generalization or efficient representation.

23. **Question:** What does a learning curve compare?
   **Answer:** Training and validation behavior over training progression.

24. **Question:** What does the included lab implement?
   **Answer:** One binary sigmoid neuron and analytic gradients.

25. **Question:** Does it validate deep architecture quality?
   **Answer:** No.

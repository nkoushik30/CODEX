# Reinforcement Learning interview questions and answers

1. **Question:** What is reinforcement learning?
   **Answer:** Learning a policy from interaction/reward feedback.

2. **Question:** What is an MDP?
   **Answer:** State, action, transition, reward and discount framework for sequential decisions.

3. **Question:** What is a policy?
   **Answer:** Mapping from states/observations to actions or action distributions.

4. **Question:** What is a value function?
   **Answer:** Expected return from state or state-action under a policy.

5. **Question:** What is return?
   **Answer:** Discounted or undiscounted cumulative reward over time.

6. **Question:** What is discount factor?
   **Answer:** Weight assigned to future reward relative to immediate reward.

7. **Question:** What is exploration?
   **Answer:** Trying actions to learn outcomes beyond current best-known choice.

8. **Question:** What is exploitation?
   **Answer:** Choosing actions believed to maximize current expected reward.

9. **Question:** What is Q-learning?
   **Answer:** Off-policy temporal-difference learning of action values.

10. **Question:** What is Bellman equation?
   **Answer:** Recursive relationship for value using immediate reward and expected next value.

11. **Question:** What is temporal difference?
   **Answer:** Learning from a bootstrapped target and current estimate difference.

12. **Question:** What is Monte Carlo evaluation?
   **Answer:** Estimate return from completed sampled trajectories.

13. **Question:** What is reward shaping risk?
   **Answer:** Proxy rewards can incentivize behavior misaligned with true goal.

14. **Question:** What is off-policy learning?
   **Answer:** Learning/evaluation target differs from behavior policy.

15. **Question:** What is a replay buffer?
   **Answer:** Store transitions for sampled updates in off-policy methods.

16. **Question:** What is distribution shift in offline RL?
   **Answer:** Deployment policy visits states/actions poorly represented in logged data.

17. **Question:** Why use multiple seeds?
   **Answer:** Expose stochastic performance variation and instability.

18. **Question:** What is policy evaluation?
   **Answer:** Estimate policy outcome using trials or justified model before comparison/deployment.

19. **Question:** What is safe exploration?
   **Answer:** Constrain data-collecting actions to an acceptable risk envelope.

20. **Question:** What is sim-to-real gap?
   **Answer:** Differences between simulated and deployed environment dynamics.

21. **Question:** Why separate terminated and truncated?
   **Answer:** True terminal state differs from time limit cutoff for value bootstrapping.

22. **Question:** What is a baseline?
   **Answer:** Simple policy/control result for contextual comparison.

23. **Question:** What does high training return prove?
   **Answer:** Only return on training distribution/simulator under measured setup.

24. **Question:** What is constrained RL?
   **Answer:** Optimize reward subject to explicit safety/resource constraints.

25. **Question:** When avoid RL?
   **Answer:** When reliable labels, direct optimization or rules solve task with less risk/cost.

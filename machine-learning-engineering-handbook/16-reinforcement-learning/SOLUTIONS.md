# Phase 16 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Initialize estimates equally, record tie handling and use visit counts with incremental sample means. Epsilon-greedy explores both actions, so training reward can be lower while estimate quality improves. Evaluate a fixed greedy policy after training, using separate random seeds and confidence across episodes. A bandit lacks state transitions and does not establish general RL convergence.

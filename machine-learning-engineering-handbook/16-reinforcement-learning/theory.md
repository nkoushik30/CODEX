# Reinforcement Learning

Reinforcement learning (RL) studies sequential decisions from reward feedback. A Markov decision process specifies states, actions, transitions, rewards, terminal conditions and a horizon; partial observability may require belief state or recurrent policy. RL can be sample-inefficient, stochastic and vulnerable to reward misspecification, simulator mismatch and unsafe exploration.

## Values and learning

A policy maps observations to actions. Return aggregates future rewards with discount factor. Value functions estimate expected return; Bellman relationships support dynamic programming and temporal-difference learning. Monte Carlo estimates use completed episodes and tend to have higher variance; TD bootstraps and introduces target bias. Q-learning updates toward reward plus discounted best next action for nonterminal transitions. Epsilon-greedy explores by random action at a chosen rate, but exploration policy must fit safety and action constraints.

## Evaluation and safety

Use simple baselines, multiple random seeds, held-out environments and confidence intervals. Distinguish episode termination from time-limit truncation. Inspect state/action coverage, reward components, constraint violations and tail outcomes, not just mean training return. Offline RL can extrapolate poorly outside logged data support. Safety shields, bounded actions and fallback policies can reduce risk but require their own validation. Pin environment/version, configuration and seed; report variation.

## References

- Sutton and Barto, [Reinforcement Learning: An Introduction](http://incompleteideas.net/book/the-book-2nd.html)
- [Gymnasium](https://gymnasium.farama.org/)
- [Spinning Up in Deep RL](https://spinningup.openai.com/en/latest/)
- [Safe RL survey](https://arxiv.org/abs/2305.14622)

# Reinforcement learning fundamentals

An MDP specifies states, actions, transition probabilities, reward and discount. A policy selects behavior. Value functions estimate cumulative return under policy assumptions. The Bellman relation combines immediate reward with the discounted future. Q-learning updates `Q(s,a) ← Q(s,a)+α[r+γ max_a' Q(s',a')−Q(s,a)]` for nonterminal transitions. For a true terminal transition there is no future term. Gymnasium distinguishes termination from truncation, and time limits can require bootstrapping according to problem semantics. An exploration schedule trades action coverage against exploitation. Evaluate learned behavior using separate episodes and seeds.

Model-based approaches use transitions or an environment model. Policy gradient and actor-critic approaches handle different settings from small tabular problems at higher variance and tuning cost. Offline RL learns from logged behavior and can make unsupported extrapolations where actions are absent. Reward choice changes what the policy optimizes. A sparse or misspecified reward can produce inefficient or undesirable behavior. Check safety and constraints in the environment directly when possible.

## Interview and revision

Distinguish reward, one-step target, return and value. Explain the bias introduced by incorrectly treating time truncation as terminal.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Gymnasium migration and episode termination](https://raw.githubusercontent.com/Farama-Foundation/Gymnasium/main/docs/introduction/migration_guide.md)
- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)

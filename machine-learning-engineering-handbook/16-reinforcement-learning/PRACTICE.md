# Phase 16 practice

Read the [phase chapter](README.md).

## Guided exercise

Run a deterministic tabular transition fixture. Start with `Q=2`, `α=.5`, `r=1`, `γ=.9` and max next value 4. Verify nonterminal update `3.3` and terminal update `1.5`. Review why rollout limits differ from underlying terminal state.

## Independent exercise

Create a two-action bandit environment with different fixed rewards and compare greedy behavior with epsilon-greedy over several seeds. Track average reward and count of actions. Document why training and evaluation goals differ.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

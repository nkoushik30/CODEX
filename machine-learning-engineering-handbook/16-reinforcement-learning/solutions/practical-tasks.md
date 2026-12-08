# Reinforcement Learning practical task solutions

1. **Solution:** Specify state, action, transition, reward, terminal conditions, horizon and what is observable.
2. **Solution:** Align reward with objective and constraints; inspect for shortcuts/gaming and compare to unshaped outcome.
3. **Solution:** Select random action with probability epsilon and greedy action otherwise; schedule exploration and evaluate uncertainty.
4. **Solution:** Use episode-complete returns versus bootstrapped updates; consider horizon and variance/bias.
5. **Solution:** Use reward plus discounted max next-action value for off-policy update, with terminal handling.
6. **Solution:** Separate environment seeds/episodes, compare baseline and confidence intervals; avoid selecting on final test.
7. **Solution:** Inspect reward scale, learning rate, bootstrap target, exploration, replay distribution and environment nonstationarity.
8. **Solution:** Store transitions with versioned environment semantics; sample representative experience and handle terminal/truncation correctly.
9. **Solution:** Measure dataset support, conservatism and OOD action risk; do not deploy without constrained evaluation.
10. **Solution:** Bound action space, constraints and fallback; test safety violations under varied seeds.
11. **Solution:** Pin environment/code/config/seeds and record all metrics/checkpoints, while reporting stochastic variance.
12. **Solution:** Compare with supervised/control/optimization baseline given reward signal, exploration risk and data cost.

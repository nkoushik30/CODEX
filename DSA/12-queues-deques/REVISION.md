# Queues/deques — spaced retrieval

Learner status: Not Started. Revisit after1/3/7/14/30days. Reproduce invariant,two traces,implementation and complexity without reading answers.

- Draw ring physical/logical order after wraparound;test capacity0/1 and linked last-removal reset.
- Derive lazy two-stack FIFO order and one-queue LIFO rotation. Distinguish amortized bounds.
- Explain FIFO versus priority selection,explicit equal-key ties and unsorted heap iteration.
- Rescan stream uniqueness and ready-task policy independently;trace idle time and checked completion.
- Prove both monotonic-deque removals;trace equal values and window1/n.
- Prove first-discovery shortest distance using FIFO layers;extend to simultaneous sources and no-source boundaries. Trace the same-end push/pop counterexample.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Chapter](README.md)

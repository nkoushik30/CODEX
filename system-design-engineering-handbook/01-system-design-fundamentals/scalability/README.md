# Scalability

This dedicated package follows [requirements engineering](../requirements-engineering/README.md). It uses a reservation service to reason about scale-up, scale-out, elastic replica startup, state placement and real bottlenecks.

- [Theory, derivations and capacity lab](theory.md)
- [Guided and independent exercises](practical-tasks.md) with [worked solutions](solutions/practical-tasks.md)
- [Five engineering scenarios](scenarios.md) with [reference decisions](solutions/scenarios.md)
- [Interview bank](interview-questions.md) and [assessment](assessment.md)

In `lab`, run `python -m unittest discover -s tests -v` and `python scale_lab.py`. The output is deterministic simulated capacity and queue accounting, not deployment throughput, timing or performance evidence.

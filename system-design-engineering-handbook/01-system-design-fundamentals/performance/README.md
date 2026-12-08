# Performance

Follow this chapter after [scalability](../scalability/README.md). Trace requests from arrival to receipt, separate queueing from processing and transport, and interpret tail latency without overclaiming from a small sample.

- [Theory and measured-vs-modeled walkthrough](theory.md)
- [Guided and independent practice](practical-tasks.md) and [worked solutions](solutions/practical-tasks.md)
- [Five engineering scenarios](scenarios.md) and [reference decisions](solutions/scenarios.md)
- [Interview bank](interview-questions.md) and [assessment](assessment.md)

From `lab`, run `python performance_lab.py` and `python -m unittest discover -s tests -v`. The deterministic Python 3.12 fixture uses synthetic timestamps and counts. It does not generate network requests or produce a service benchmark.

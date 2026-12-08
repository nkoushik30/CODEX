# Phase 1 · System Design Fundamentals

Before selecting a database, cache or message broker, establish the user promise, the work the system performs, and what must remain true when requests overlap or fail. A reservation for the last copy is a compact starting point. The design needs an authority for stock. Its retry protocol must distinguish an unknown outcome from failure, and separate notification from confirmation. Even at low traffic, these properties determine correctness.

The [introductory package](introduction-to-system-design/README.md) works through context, HLD, LLD, component design, data and infrastructure views, calculations and a concurrent Java fixture. Follow it with your own architecture decision record and test. Continue with [requirements engineering](requirements-engineering/README.md) and its traceability lab. Next, study [scalability](scalability/README.md) using the dedicated stage, skew and elasticity model. Continue to [performance](performance/README.md) to diagnose request rates, queues and tail latency. Study [reliability and availability](reliability-and-availability/README.md) next to calculate budgets, identify single points of failure and evaluate recovery. Use [capacity estimation](capacity-estimation/README.md) to size traffic, storage, bandwidth, memory, cache, compute and connections with stated assumptions. See [content status](../CONTENT-GENERATION-STATUS.md) for written coverage.

Phase evidence begins with a design that traces the user promise to a measured test. To finish the entire phase when material is available, quantify expected and peak demand, define measurable service objectives and constraints, and explain how evidence would change a deployment decision.

## Additional phase study

Continue with the [Phase 1 companion chapter](phase-study.md), [practice](PRACTICE.md) and [worked solution](SOLUTIONS.md).

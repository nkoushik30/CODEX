# Five function, binding and scope scenarios

Use synthetic features and local Python only. Compare your design and evidence with the [reference outcomes](solutions/function-scenarios.md).

1. **Held-out leakage.** A data split is maintained correctly until a scorer refits standardization on each evaluation batch. Build two test batches with different means and prove evaluation uses the same learned transform. Explain how to attach stats version to the result.
2. **Run-to-run contamination.** Two experiments share a mutable default list and show suspiciously increasing row counts. Reproduce across two calls and establish a new instance or sentinel policy. Include explicit history as a separate case.
3. **Signature change.** A helper accepts `limit` by keyword and a wrapper introduces a positional-only argument. Simulate Python's binding failures and distinguish from invalid magnitude. Design explicit version migration and caller tests.
4. **Counter at scale.** An in-memory nonlocal counter is used during local smoke checks, then claimed as a distributed total. Write a test for two independent factories, identify concurrency assumptions, and design a centralized or mergeable metrics contract.
5. **Transform registry.** Loop-created transforms all use the last fold's center. Reproduce with three functions, fix with separately bound scopes, and test that serving cannot observe another fold's mutable state.

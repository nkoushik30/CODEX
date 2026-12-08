# Classes and objects scenarios

Try your own diagnosis before reading the [reference decisions](solutions/scenarios.md).

1. **Inconsistent construction.** A second factory creates a lot without the checks in the default path. A leading-space SKU aggregates separately downstream. Show where to validate and what a regression test should observe.
2. **Historical totals drift.** The code stores lot references in an end-of-day report. Morning fulfillment changes the historical totals. Repair the boundary and prove it.
3. **Lost stock update.** Two server handlers concurrently add to the same lot instance. Their results sometimes overlap. Explain how the current contract applies and provide a realistic ownership alternative.
4. **Startup regression.** A child gets a missing field inside an overridable callback invoked by the parent constructor. Produce a minimal trace and outline a safe startup sequence.
5. **Mixed error signals.** The API turns both negative reservations and insufficient reservations into a silent false. Redesign the caller contract with distinct outcomes and tests.

## Fixture and acceptance details

### JAVA-OO-01 · Feature implementation

A regional book distributor opens a second restock channel. Its CLI and an upstream import currently construct local inventory objects separately, and the import accepts `" BK-1"`. The merge job counts the same SKU twice. Add a supported construction path for imported lots and keep the quantity invariant and identity grammar consistent across both paths. Keep one single-threaded owner, preserve error categories and avoid changing valid SKU spelling. Use JDK 21 and the StockLot example. Submit the entry point, a reasoned normalization policy and tests for `BK-1`, leading whitespace, null and 10,001 units. Acceptance requires equal snapshots for equivalent canonical inputs and no created instance for any rejected input. Verify with `./verify.sh` and the added cases. Work in scratch source and remove any compiled output.

### JAVA-OO-02 · Refactoring

A warehouse metrics team saves 500 lot objects in a daily report stored in memory. Later writes change the historical report. Replace the reporting boundary with capture-time values, preserving identifiers, quantities and iteration order. Keep the update path unchanged and make one linear capture pass. Use the current demo and a Java list. Deliver an immutable report interface and test a capture before mutating two source lots, including a nested collection test if the report adds one. Acceptance requires unchanged old rows and correct amounts in a new capture. Prove reports cannot mutate the inventory through their return values. Run the verifier and remove scratch classes.

### JAVA-OO-03 · Production debugging

A retail adapter launches two workers against one lot and intermittently reports quantity 1 after two successful adds of 1 from zero. Threads share the live object, while instrumentation records each handler's parsed quantity and success. The discrepancy causes confirmation totals to differ from available stock. Reproduce the lost-update interleaving with two synthetic workers or a deterministic recorder, then use one owner to serialize operations. Deliver a before/after trace and a safe implementation sketch with a stress check, preserving capacity guard semantics. Show successful increments total 2 and rejected increments cannot pass capacity. Measure the handler with contention locally only. Keep real orders out of logs and stop or join scratch workers after the run.

### JAVA-OO-04 · Reliability

A distribution service builds routing components in a base constructor. A child override reads a required warehouse zone and sometimes sees null during startup. An object whose configuration is incomplete must never enter the routing registry. Build a scratch Java 21 reproduction with an ordered trace, then design a startup interface that validates inputs, constructs the object and registers only the fully usable result. Deliver the trace, code and tests for valid and invalid initialization. Verify registration never happens for invalid input and every callback after registration sees a valid zone. Keep startup local and remove temporary sources and output after verification.

### JAVA-OO-05 · Enterprise handoff

A commerce team maps Java domain operations to a checkout API and must distinguish bad input, depleted stock and a successful reservation. Currently the controller logs a bare false for every failed call, leading clients to retry invalid requests. Implement or diagram a controller boundary preserving identifiers while distinguishing three outcomes. Domain transitions remain single-owner within this lab. For a distributed version, describe transaction and retry identity without using a database account. Deliver a mapping, local tests for units −1, greater than stock, and exact remaining stock, and the production design sketch. Verify external results and internal quantities separately. Include a log minimization rule and remove scratch outputs.

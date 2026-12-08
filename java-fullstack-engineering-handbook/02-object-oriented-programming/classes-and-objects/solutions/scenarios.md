# Reference decisions for classes and objects

Compare with the [scenarios](../scenarios.md).

1. Route all supported factories to one checked constructor. Make the whitespace policy explicit and assert that every entry rejects a leading-space SKU while accepting the same canonical one. Test quantity bounds through all entry points.
2. Store detached immutable snapshots at the report boundary. Capture four units, perform a two-unit withdrawal and verify the historical row still shows four. Return immutable collections of these values if multiple lots are included.
3. An add includes a read, capacity decision and write. Interleavings can lose updates even with private fields. Make one owner serialize operations within a process, or use a database transaction with atomic conditional updates for shared persistent stock. Validate retry handling with a stable operation identifier where duplicate operations matter.
4. Trace `Base()` calling an override while `Child` fields still have default values. Avoid the callback in construction. Pass required capabilities as constructor parameters, finish construction, then run an explicit initialization step before handing the instance to request handlers. Test the first visible state.
5. Reject nonpositive units as malformed input, use false or a structured business rejection for insufficient data, and preserve stock in both cases. Map these outcomes explicitly at the API boundary. Test invalid, refused and successful transitions and compare persisted or reported quantity.

## Acceptance evidence

- **JAVA-OO-01** routes the imported values to `new StockLot(sku, zone, units)`. Reject leading whitespace under the given canonical grammar. Fixture results for `BK-1`, `" BK-1"`, null, and quantity 10,001 are accept, reject, reject and reject. Check the zero-unit overload with the same identifiers.
- **JAVA-OO-02** captures using `List<StockLot.Snapshot> rows = lots.stream().map(StockLot::snapshot).toList()`. Two models starting at 4 and 2 give old values [4, 2]. After taking one from the first and adding two to the second, a fresh capture reads [3, 4]. The old row fields and list are immutable for this scalar snapshot.
- **JAVA-OO-03** records the synthetic interleaving read A=0, read B=0, write A=1, write B=1. A single owner processes each entire call and reads 0 then 1, leaving 2. Join both workers before checking. Stress repetition may reveal a race but cannot prove synchronization correctness; reason about ownership and validate rejection at the capacity boundary.
- **JAVA-OO-04** can make routing assembly a factory operation. Validate the zone, construct an instance with the required finalized data, then register it. A recording fake registry must see zero events for an invalid zone and exactly one event for valid A1, whose receiver snapshot already shows A1.
- **JAVA-OO-05** uses a structured result at the controller, such as invalid request, insufficient stock, and accepted reservation. For a lot at three, inputs −1 and four leave three. An accepted request of three leaves zero. A remote transaction would use a conditional decrement with a database invariant and a reservation operation ID, returning the persisted prior result for an idempotent retry.

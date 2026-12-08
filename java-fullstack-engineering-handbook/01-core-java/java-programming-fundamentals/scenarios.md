# Five Java type and arithmetic scenarios

Each fictional scenario asks for an implementation, decision and verification note. Work in a scratch copy with the JDK. See the [reference outcomes](solutions/scenarios.md) after solving them.

1. **Settlement importer.** A payment team shifts an overnight count of integer cents to a single aggregate. One source file has totals over int range. Define text grammar, fail-without-success semantics, accepted limits and tests for exact maximum and one beyond. Provide a pure sum method and command-line demonstration. Reusing `int` from the CSV schema is an unsafe assumption until proven.
2. **Warehouse adapter.** A one-byte sensor flags stock-alert and power-alert. One language transmits 128 and Java reads it as a negative byte. Propose a checked unsigned decoding boundary. Demonstrate raw `-128`, mixed flags `129` and an invalid external `256`. Record how you preserve other reserved bits when needed.
3. **Nullable quote.** An external discount record contains null, false and a valid zero percent. Define separate default and malformed-input behavior. Test with a boxed `Integer`, and prove a null path does not silently create a discounted result or throw.
4. **Pricing rounding disagreement.** Two systems disagree by one cent when doubling a 1-cent item's 50% discount. Compare line-level and subtotal-level rules. Build a reproducible fixture with both outcomes, choose one contract and create a reconciliation note before deployment.
5. **Repricing incident.** A caller's deployed application still displays an old Java `public static final int` rate after a library update. Design a compatibility verification and a deployment fix. Use separate compilation steps to show the dependency effect, and add a startup-effective settings test.

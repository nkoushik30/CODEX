# Python collections scenarios

These fictional cases use only local synthetic rows. Work through implementation and evidence first, then compare to the [reference decisions](solutions/collection-scenarios.md).

1. **Training label mismatch.** Two teams build a label mapping by enumerating a set. Different processes interpret column 2 differently. Produce a stable training map, a persisted contract and a held-out unseen-label test.
2. **Feature schema drops a column.** A schema update adds one name, but pairing name/value silently truncates the shorter. Reproduce and ensure result publication fails before partial state leaks. Test duplicate names and wrong feature order.
3. **Unexpected edits in review.** A developer shallow-copies a batch of rows to simulate dropping a feature, but an inner list mutation changes baseline data. Choose detached snapshots or immutable rows and assess storage and test costs.
4. **Replay conflicts.** Two crawler events share an ID but have different normalized labels. Design deduplication that keeps idempotent duplicates while treating conflict separately. Include first-seen ordering and explicit later corrected-record policy.
5. **Localization limit.** Identifiers include accented or supplementary characters in a user-visible description but an encoded byte cap truncates records. Define text and byte units, how to guard incomplete sequences and what normalization does or does not permit.

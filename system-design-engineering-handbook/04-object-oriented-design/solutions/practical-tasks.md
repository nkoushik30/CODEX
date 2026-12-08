# Object-oriented design practical answers

1. Private state and transition methods validate only allowed lifecycle paths.
2. Value objects compare all value fields; entities compare stable identity.
3. Group policy with its state owner; split unrelated infrastructure, not arbitrary line counts.
4. Interface when multiple substitutable implementations/test boundary are meaningful; otherwise concrete dependency can be simpler.
5. Compose collaborators to avoid inheriting unsupported behavior.
6. Adapter must preserve defined method contracts, errors, idempotency and consistency promises.
7. Final fields, constructor validation and no mutation; define currency/time-zone semantics.
8. Store/check operation key with outcome or make transition idempotent under stated scope.
9. Keep domain rule independent of HTTP/database SDK; inject ports/adapters where useful.
10. Run same semantic cases against implementations including failure and ordering guarantees.
11. Makes dependencies explicit and replaceable; globals hide coupling and shared mutation.
12. Identify mutable fields, synchronization/publication, object sharing and ownership.

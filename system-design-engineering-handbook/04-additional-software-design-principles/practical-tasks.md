# Additional design principles practical tasks

1. Find duplicated business knowledge and distinguish it from coincidentally similar code.
2. Remove a speculative feature based on YAGNI without deleting an actual reliability requirement.
3. Simplify a design while preserving operational constraints under KISS.
4. Add fail-fast configuration validation before service startup.
5. Decide which client errors should be returned versus process-fatal errors.
6. Apply Law of Demeter to an object chain and identify where the rule is overapplied.
7. Separate two concerns with different owners and deployment cadence.
8. Document a surprising but necessary API behavior to reduce caller astonishment.
9. Make illegal retry configuration unrepresentable with an immutable value.
10. Evaluate whether two similar validators should be shared or remain independent.
11. Design a reversible rollout with explicit compatibility contract.
12. Name the maintenance cost introduced by each principle in a concrete example.

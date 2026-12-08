# Additional software design principles assessment

1. Define DRY accurately.
2. When should similar code not be deduplicated?
3. Define YAGNI.
4. What known requirements must YAGNI preserve?
5. Define KISS in system design context.
6. Define fail-fast.
7. Which errors should not crash an entire service?
8. What is least astonishment?
9. Define separation of concerns.
10. What does Law of Demeter discourage?
11. What does it not ban?
12. How make config units explicit?
13. Why validate at startup?
14. How handle malformed user input?
15. What is premature abstraction cost?
16. How can shared utility couple teams?
17. What makes state immutable?
18. What makes retry configuration invalid?
19. Why preserve resilience requirements in a simplification?
20. What is a reversible rollout?
21. How document surprising behavior?
22. Why can broad error-catching violate fail-fast?
23. How decide if common code encodes same knowledge?
24. What does local config fixture validate?
25. What does it not validate?
26. Give a contract test for retry config.
27. How identify concrete principle benefit?
28. Name a maintenance cost to track.
29. Why avoid packed numeric configuration?
30. What evidence is required to validate this design?

## Completion check
Run Java 21 checks and review one actual design change for requirement preservation, clarity and rollback.

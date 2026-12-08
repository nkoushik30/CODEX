# Persistence Performance and Internal Behavior assessment answer key

1. **Expected answer:** A unit-of-work identity map tracking managed entities and changes.
2. **Expected answer:** No, it issues pending SQL within the active transaction.
3. **Expected answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.
4. **Expected answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.
5. **Expected answer:** The persistence context, not cross-process/shared application state.
6. **Expected answer:** A unit-of-work identity map tracking managed entities and changes.
7. **Expected answer:** No, it issues pending SQL within the active transaction.
8. **Expected answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.
9. **Expected answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.
10. **Expected answer:** The persistence context, not cross-process/shared application state.
11. **Expected answer:** A unit-of-work identity map tracking managed entities and changes.
12. **Expected answer:** No, it issues pending SQL within the active transaction.
13. **Expected answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.
14. **Expected answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.
15. **Expected answer:** The persistence context, not cross-process/shared application state.
16. **Expected answer:** A unit-of-work identity map tracking managed entities and changes.
17. **Expected answer:** No, it issues pending SQL within the active transaction.
18. **Expected answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.
19. **Expected answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.
20. **Expected answer:** The persistence context, not cross-process/shared application state.
21. **Expected answer:** A unit-of-work identity map tracking managed entities and changes.
22. **Expected answer:** No, it issues pending SQL within the active transaction.
23. **Expected answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.
24. **Expected answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.
25. **Expected answer:** The persistence context, not cross-process/shared application state.
26. **Expected answer:** Capture SQL count, rows and p95; apply use-case-specific fetch plan/projection and assert bounded query count.
27. **Expected answer:** Process chunks, flush/clear at measured interval and ensure transaction scope/memory remain bounded.
28. **Expected answer:** Benchmark representative writes and inspect driver/identifier strategy; monitor lock time, memory and DB throughput.
29. **Expected answer:** Flush sends pending SQL within the transaction; commit finalizes transaction durability.
30. **Expected answer:** Define invalidation/consistency and cache only when measured benefit justifies correctness/operations cost.

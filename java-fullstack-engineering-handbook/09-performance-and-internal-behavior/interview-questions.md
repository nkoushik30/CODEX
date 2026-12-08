# Persistence Performance and Internal Behavior interview questions and answers

1. **Question:** Explain: What is a persistence context?
   **Answer:** A unit-of-work identity map tracking managed entities and changes.

2. **Question:** Explain: Does flush commit?
   **Answer:** No, it issues pending SQL within the active transaction.

3. **Question:** Explain: Why can fetch joins break pagination?
   **Answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.

4. **Question:** Explain: What is batching benefit?
   **Answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.

5. **Question:** Explain: What does a first-level cache scope cover?
   **Answer:** The persistence context, not cross-process/shared application state.

6. **Question:** How would you measure: What is a persistence context?
   **Answer:** A unit-of-work identity map tracking managed entities and changes.

7. **Question:** How would you measure: Does flush commit?
   **Answer:** No, it issues pending SQL within the active transaction.

8. **Question:** How would you measure: Why can fetch joins break pagination?
   **Answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.

9. **Question:** How would you measure: What is batching benefit?
   **Answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.

10. **Question:** How would you measure: What does a first-level cache scope cover?
   **Answer:** The persistence context, not cross-process/shared application state.

11. **Question:** What failure occurs in: What is a persistence context?
   **Answer:** A unit-of-work identity map tracking managed entities and changes.

12. **Question:** What failure occurs in: Does flush commit?
   **Answer:** No, it issues pending SQL within the active transaction.

13. **Question:** What failure occurs in: Why can fetch joins break pagination?
   **Answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.

14. **Question:** What failure occurs in: What is batching benefit?
   **Answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.

15. **Question:** What failure occurs in: What does a first-level cache scope cover?
   **Answer:** The persistence context, not cross-process/shared application state.

16. **Question:** How would you validate: What is a persistence context?
   **Answer:** A unit-of-work identity map tracking managed entities and changes.

17. **Question:** How would you validate: Does flush commit?
   **Answer:** No, it issues pending SQL within the active transaction.

18. **Question:** How would you validate: Why can fetch joins break pagination?
   **Answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.

19. **Question:** How would you validate: What is batching benefit?
   **Answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.

20. **Question:** How would you validate: What does a first-level cache scope cover?
   **Answer:** The persistence context, not cross-process/shared application state.

21. **Question:** What limitation applies to: What is a persistence context?
   **Answer:** A unit-of-work identity map tracking managed entities and changes.

22. **Question:** What limitation applies to: Does flush commit?
   **Answer:** No, it issues pending SQL within the active transaction.

23. **Question:** What limitation applies to: Why can fetch joins break pagination?
   **Answer:** Joined child rows multiply roots, so database row limit may not equal entity page size.

24. **Question:** What limitation applies to: What is batching benefit?
   **Answer:** Potentially fewer network round trips for repeated statements, subject to driver/provider support.

25. **Question:** What limitation applies to: What does a first-level cache scope cover?
   **Answer:** The persistence context, not cross-process/shared application state.

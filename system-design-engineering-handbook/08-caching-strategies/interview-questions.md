# Caching Strategies interview questions and answers

1. **Question:** Explain: What is write-through?
   **Answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.

2. **Question:** Explain: What is write-behind risk?
   **Answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.

3. **Question:** Explain: What is request coalescing?
   **Answer:** Concurrent misses for the same key share a single origin load.

4. **Question:** Explain: Why use outbox invalidation?
   **Answer:** It couples source commit with durable invalidation intent for retry after failures.

5. **Question:** Explain: How does cache outage amplify origin load?
   **Answer:** Misses fall through and concurrent retries can overload origin unless bounded.

6. **Question:** How would you validate: What is write-through?
   **Answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.

7. **Question:** How would you validate: What is write-behind risk?
   **Answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.

8. **Question:** How would you validate: What is request coalescing?
   **Answer:** Concurrent misses for the same key share a single origin load.

9. **Question:** How would you validate: Why use outbox invalidation?
   **Answer:** It couples source commit with durable invalidation intent for retry after failures.

10. **Question:** How would you validate: How does cache outage amplify origin load?
   **Answer:** Misses fall through and concurrent retries can overload origin unless bounded.

11. **Question:** What failure mode matters for: What is write-through?
   **Answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.

12. **Question:** What failure mode matters for: What is write-behind risk?
   **Answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.

13. **Question:** What failure mode matters for: What is request coalescing?
   **Answer:** Concurrent misses for the same key share a single origin load.

14. **Question:** What failure mode matters for: Why use outbox invalidation?
   **Answer:** It couples source commit with durable invalidation intent for retry after failures.

15. **Question:** What failure mode matters for: How does cache outage amplify origin load?
   **Answer:** Misses fall through and concurrent retries can overload origin unless bounded.

16. **Question:** What operational signal helps for: What is write-through?
   **Answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.

17. **Question:** What operational signal helps for: What is write-behind risk?
   **Answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.

18. **Question:** What operational signal helps for: What is request coalescing?
   **Answer:** Concurrent misses for the same key share a single origin load.

19. **Question:** What operational signal helps for: Why use outbox invalidation?
   **Answer:** It couples source commit with durable invalidation intent for retry after failures.

20. **Question:** What operational signal helps for: How does cache outage amplify origin load?
   **Answer:** Misses fall through and concurrent retries can overload origin unless bounded.

21. **Question:** What tradeoff applies to: What is write-through?
   **Answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.

22. **Question:** What tradeoff applies to: What is write-behind risk?
   **Answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.

23. **Question:** What tradeoff applies to: What is request coalescing?
   **Answer:** Concurrent misses for the same key share a single origin load.

24. **Question:** What tradeoff applies to: Why use outbox invalidation?
   **Answer:** It couples source commit with durable invalidation intent for retry after failures.

25. **Question:** What tradeoff applies to: How does cache outage amplify origin load?
   **Answer:** Misses fall through and concurrent retries can overload origin unless bounded.

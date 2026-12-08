# Caching Fundamentals interview questions and answers

1. **Question:** Explain: What is cache-aside?
   **Answer:** Application checks cache, reads source on miss and populates cache.

2. **Question:** Explain: Does TTL guarantee exact expiration?
   **Answer:** No; expiration enforcement and eviction timing depend on cache implementation.

3. **Question:** Explain: What is cache stampede?
   **Answer:** Many requests recompute/fetch the same expired/missing key concurrently.

4. **Question:** Explain: Why is write-behind risky?
   **Answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.

5. **Question:** Explain: What metrics matter beyond hit rate?
   **Answer:** Latency, evictions, stale/invalidation errors, memory and origin load.

6. **Question:** How would you test: What is cache-aside?
   **Answer:** Application checks cache, reads source on miss and populates cache.

7. **Question:** How would you test: Does TTL guarantee exact expiration?
   **Answer:** No; expiration enforcement and eviction timing depend on cache implementation.

8. **Question:** How would you test: What is cache stampede?
   **Answer:** Many requests recompute/fetch the same expired/missing key concurrently.

9. **Question:** How would you test: Why is write-behind risky?
   **Answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.

10. **Question:** How would you test: What metrics matter beyond hit rate?
   **Answer:** Latency, evictions, stale/invalidation errors, memory and origin load.

11. **Question:** What failure mode affects: What is cache-aside?
   **Answer:** Application checks cache, reads source on miss and populates cache.

12. **Question:** What failure mode affects: Does TTL guarantee exact expiration?
   **Answer:** No; expiration enforcement and eviction timing depend on cache implementation.

13. **Question:** What failure mode affects: What is cache stampede?
   **Answer:** Many requests recompute/fetch the same expired/missing key concurrently.

14. **Question:** What failure mode affects: Why is write-behind risky?
   **Answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.

15. **Question:** What failure mode affects: What metrics matter beyond hit rate?
   **Answer:** Latency, evictions, stale/invalidation errors, memory and origin load.

16. **Question:** What metric reveals: What is cache-aside?
   **Answer:** Application checks cache, reads source on miss and populates cache.

17. **Question:** What metric reveals: Does TTL guarantee exact expiration?
   **Answer:** No; expiration enforcement and eviction timing depend on cache implementation.

18. **Question:** What metric reveals: What is cache stampede?
   **Answer:** Many requests recompute/fetch the same expired/missing key concurrently.

19. **Question:** What metric reveals: Why is write-behind risky?
   **Answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.

20. **Question:** What metric reveals: What metrics matter beyond hit rate?
   **Answer:** Latency, evictions, stale/invalidation errors, memory and origin load.

21. **Question:** What cost/tradeoff applies to: What is cache-aside?
   **Answer:** Application checks cache, reads source on miss and populates cache.

22. **Question:** What cost/tradeoff applies to: Does TTL guarantee exact expiration?
   **Answer:** No; expiration enforcement and eviction timing depend on cache implementation.

23. **Question:** What cost/tradeoff applies to: What is cache stampede?
   **Answer:** Many requests recompute/fetch the same expired/missing key concurrently.

24. **Question:** What cost/tradeoff applies to: Why is write-behind risky?
   **Answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.

25. **Question:** What cost/tradeoff applies to: What metrics matter beyond hit rate?
   **Answer:** Latency, evictions, stale/invalidation errors, memory and origin load.

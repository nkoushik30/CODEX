# Low-Level Design Case Studies: Parking Lot interview questions and answers

1. **Question:** Explain the concept: What invariant prevents two active tickets for one spot?
   **Answer:** Use an atomic transition and durable uniqueness at the persistence boundary.

2. **Question:** Explain the concept: Why is an in-memory map insufficient in production?
   **Answer:** It loses state on restart and provides no cross-process coordination.

3. **Question:** Explain the concept: How should exit handle ambiguous payment timeout?
   **Answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.

4. **Question:** Explain the concept: What is the value of lifecycle state modeling?
   **Answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.

5. **Question:** Explain the concept: What does the fixture establish?
   **Answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.

6. **Question:** Give a failure example for: What invariant prevents two active tickets for one spot?
   **Answer:** Use an atomic transition and durable uniqueness at the persistence boundary.

7. **Question:** Give a failure example for: Why is an in-memory map insufficient in production?
   **Answer:** It loses state on restart and provides no cross-process coordination.

8. **Question:** Give a failure example for: How should exit handle ambiguous payment timeout?
   **Answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.

9. **Question:** Give a failure example for: What is the value of lifecycle state modeling?
   **Answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.

10. **Question:** Give a failure example for: What does the fixture establish?
   **Answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.

11. **Question:** How would you validate: What invariant prevents two active tickets for one spot?
   **Answer:** Use an atomic transition and durable uniqueness at the persistence boundary.

12. **Question:** How would you validate: Why is an in-memory map insufficient in production?
   **Answer:** It loses state on restart and provides no cross-process coordination.

13. **Question:** How would you validate: How should exit handle ambiguous payment timeout?
   **Answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.

14. **Question:** How would you validate: What is the value of lifecycle state modeling?
   **Answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.

15. **Question:** How would you validate: What does the fixture establish?
   **Answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.

16. **Question:** What design assumption affects: What invariant prevents two active tickets for one spot?
   **Answer:** Use an atomic transition and durable uniqueness at the persistence boundary.

17. **Question:** What design assumption affects: Why is an in-memory map insufficient in production?
   **Answer:** It loses state on restart and provides no cross-process coordination.

18. **Question:** What design assumption affects: How should exit handle ambiguous payment timeout?
   **Answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.

19. **Question:** What design assumption affects: What is the value of lifecycle state modeling?
   **Answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.

20. **Question:** What design assumption affects: What does the fixture establish?
   **Answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.

21. **Question:** What should be monitored for: What invariant prevents two active tickets for one spot?
   **Answer:** Use an atomic transition and durable uniqueness at the persistence boundary.

22. **Question:** What should be monitored for: Why is an in-memory map insufficient in production?
   **Answer:** It loses state on restart and provides no cross-process coordination.

23. **Question:** What should be monitored for: How should exit handle ambiguous payment timeout?
   **Answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.

24. **Question:** What should be monitored for: What is the value of lifecycle state modeling?
   **Answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.

25. **Question:** What should be monitored for: What does the fixture establish?
   **Answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.

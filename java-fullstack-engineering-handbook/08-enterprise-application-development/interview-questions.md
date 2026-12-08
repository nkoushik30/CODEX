# Enterprise Application Development interview questions and answers

1. **Question:** Explain: What is dependency inversion?
   **Answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.

2. **Question:** Explain: Why use an outbox?
   **Answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.

3. **Question:** Explain: What is a saga?
   **Answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.

4. **Question:** Explain: Why separate DTO from domain entity?
   **Answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.

5. **Question:** Explain: What does graceful shutdown require?
   **Answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.

6. **Question:** How would you validate: What is dependency inversion?
   **Answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.

7. **Question:** How would you validate: Why use an outbox?
   **Answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.

8. **Question:** How would you validate: What is a saga?
   **Answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.

9. **Question:** How would you validate: Why separate DTO from domain entity?
   **Answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.

10. **Question:** How would you validate: What does graceful shutdown require?
   **Answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.

11. **Question:** What failure mode matters for: What is dependency inversion?
   **Answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.

12. **Question:** What failure mode matters for: Why use an outbox?
   **Answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.

13. **Question:** What failure mode matters for: What is a saga?
   **Answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.

14. **Question:** What failure mode matters for: Why separate DTO from domain entity?
   **Answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.

15. **Question:** What failure mode matters for: What does graceful shutdown require?
   **Answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.

16. **Question:** What tradeoff applies to: What is dependency inversion?
   **Answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.

17. **Question:** What tradeoff applies to: Why use an outbox?
   **Answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.

18. **Question:** What tradeoff applies to: What is a saga?
   **Answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.

19. **Question:** What tradeoff applies to: Why separate DTO from domain entity?
   **Answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.

20. **Question:** What tradeoff applies to: What does graceful shutdown require?
   **Answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.

21. **Question:** What production signal would you watch for: What is dependency inversion?
   **Answer:** High-level policy depends on stable abstractions; infrastructure implements ports defined toward the application/domain.

22. **Question:** What production signal would you watch for: Why use an outbox?
   **Answer:** It closes the database-write/message-publish dual-write gap through an atomic local record plus retry.

23. **Question:** What production signal would you watch for: What is a saga?
   **Answer:** A sequence of local transactions with explicit compensation/recovery for distributed workflows.

24. **Question:** What production signal would you watch for: Why separate DTO from domain entity?
   **Answer:** To keep external contract/versioning and writable fields distinct from internal persistence/business state.

25. **Question:** What production signal would you watch for: What does graceful shutdown require?
   **Answer:** Stop admission, drain bounded in-flight work and close app-owned resources safely.

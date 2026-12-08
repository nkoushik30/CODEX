# Amazon Bedrock interview questions and answers

1. **Question:** What is Amazon Bedrock?
   **Answer:** Managed AWS service for foundation model access and generative AI application features.

2. **Question:** What is InvokeModel?
   **Answer:** API path for sending inference request to supported model.

3. **Question:** What is model access?
   **Answer:** Regional/entitlement permissions required to invoke selected foundation model.

4. **Question:** What is Bedrock Guardrails?
   **Answer:** Configurable controls for content/topic/sensitive data and prompt attack filtering.

5. **Question:** What is Bedrock Knowledge Bases?
   **Answer:** Managed RAG ingestion/retrieval integration.

6. **Question:** What is Bedrock Agent?
   **Answer:** Managed agent orchestration with configured action groups and knowledge sources.

7. **Question:** What is an action group?
   **Answer:** Tool/API capability exposed to an agent through a schema/implementation.

8. **Question:** Why authorize tools in application?
   **Answer:** Model intent does not establish identity or permission.

9. **Question:** What is Bedrock prompt management?
   **Answer:** Managed prompt organization/versioning capability.

10. **Question:** What is token billing?
   **Answer:** Usage cost often based on input/output token quantities and model pricing.

11. **Question:** What is model evaluation?
   **Answer:** Comparing behavior on defined data/criteria before deployment.

12. **Question:** Why region check?
   **Answer:** Model availability, data path, latency and pricing vary by region.

13. **Question:** What is VPC endpoint?
   **Answer:** Private network connection to supported AWS service API.

14. **Question:** How handle throttling?
   **Answer:** Bounded retry/backoff, queue/concurrency management and timeout budget.

15. **Question:** What is streaming inference?
   **Answer:** Return generated output incrementally.

16. **Question:** Why version prompt config?
   **Answer:** Trace and reproduce model behavior changes.

17. **Question:** What is RAG vs fine-tuning?
   **Answer:** Retrieve changing knowledge versus adapt model behavior/weights.

18. **Question:** How isolate tenant?
   **Answer:** Authorization filters, scoped IAM/data keys/caches and tested access boundaries.

19. **Question:** What is model fallback?
   **Answer:** Approved alternate model/behavior with tested quality and contract.

20. **Question:** What should be logged?
   **Answer:** Version, latency, token count, error and safe IDs with minimized sensitive content.

21. **Question:** What is prompt injection?
   **Answer:** Untrusted input tries to alter instruction or action.

22. **Question:** Why evaluate guardrail false positives?
   **Answer:** Overblocking harms valid use and can bias cohorts.

23. **Question:** What is Bedrock pricing?
   **Answer:** Service/model-specific usage or provisioned throughput charges that vary by region/options.

24. **Question:** What is model quota?
   **Answer:** Limit on invocations/concurrency/tokens for account/model/region.

25. **Question:** Does managed Bedrock guarantee output safety?
   **Answer:** No; configure controls, evaluate and monitor application behavior.

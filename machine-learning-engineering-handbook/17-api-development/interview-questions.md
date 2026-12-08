# API Development interview questions and answers

1. **Question:** What is an inference API?
   **Answer:** Network contract exposing model prediction behavior to clients.

2. **Question:** What is OpenAPI?
   **Answer:** Machine-readable HTTP API description and schema format.

3. **Question:** What is idempotency key?
   **Answer:** Request identifier supporting safe retry without duplicate operation.

4. **Question:** When use async API?
   **Answer:** When work may exceed caller latency budget or needs durable queuing.

5. **Question:** What is correlation ID?
   **Answer:** Identifier connecting request logs/traces across components.

6. **Question:** Why validate payload size?
   **Answer:** Bound parsing, memory and compute consumption.

7. **Question:** What is HTTP 429?
   **Answer:** Rate limit response, commonly with retry guidance.

8. **Question:** What is HTTP 503?
   **Answer:** Temporary service unavailability or overload response.

9. **Question:** What is API versioning?
   **Answer:** Managing contract evolution so consumers can migrate safely.

10. **Question:** What is schema validation?
   **Answer:** Checking request/response fields, types and constraints.

11. **Question:** Why reject nonfinite values?
   **Answer:** NaN/Infinity can break model math and downstream serialization.

12. **Question:** What is authn vs authz in API?
   **Answer:** Identity verification versus permission for route/model/resource.

13. **Question:** Why derive tenant from identity?
   **Answer:** Prevent caller-controlled tenant scope and cross-tenant access.

14. **Question:** What is request deadline?
   **Answer:** Latest acceptable completion time propagated to downstream work.

15. **Question:** How cancel inference?
   **Answer:** Propagate client disconnect/deadline cancellation and release resources.

16. **Question:** What is OpenAPI contract test?
   **Answer:** Compare implementation requests/responses against declared schema.

17. **Question:** Why not expose raw exception?
   **Answer:** It may leak secrets, internals or sensitive data.

18. **Question:** What is response envelope?
   **Answer:** Stable structured fields for result, version, status and metadata.

19. **Question:** Why output finite checks?
   **Answer:** Reject NaN/Infinity or malformed values before returning.

20. **Question:** How test overload behavior?
   **Answer:** Load test concurrency, queue limits, 429/503 and recovery.

21. **Question:** What is an API deprecation window?
   **Answer:** Period for clients to migrate before version retirement.

22. **Question:** What should API logs avoid?
   **Answer:** Unnecessary sensitive input/output, credentials and personal data.

23. **Question:** What is backpressure?
   **Answer:** Signal or reject excess work to protect service capacity.

24. **Question:** What is model version routing?
   **Answer:** Controlled mapping of requests/cohorts to model artifacts.

25. **Question:** Does OpenAPI prove service correct?
   **Answer:** No; implementation and behavioral tests must validate the contract.

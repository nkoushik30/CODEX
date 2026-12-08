# Prompt Engineering interview questions and answers

1. **Question:** What is prompt engineering?
   **Answer:** Designing and evaluating the model input/output contract for a task.

2. **Question:** Does a system prompt enforce authorization?
   **Answer:** No. Authorization must be enforced by application code.

3. **Question:** What is prompt injection?
   **Answer:** Untrusted input attempts to override instructions or induce unsafe behavior.

4. **Question:** How handle retrieved text?
   **Answer:** Treat it as untrusted data; constrain influence and validate resulting actions.

5. **Question:** What makes a useful few-shot example?
   **Answer:** Representative, correct, diverse and focused on a pattern instructions do not convey.

6. **Question:** What is prompt versioning?
   **Answer:** Tracking exact template/config changes with evaluation and rollout provenance.

7. **Question:** Why schema constrain output?
   **Answer:** Reduce format ambiguity, while still requiring parsing and semantic validation.

8. **Question:** What is semantic validation?
   **Answer:** Checking meaning, ranges and invariants beyond syntax.

9. **Question:** Can model tool arguments be trusted?
   **Answer:** No; validate schema, identity, authorization and side effects independently.

10. **Question:** What is an abstention contract?
   **Answer:** Explicit way to report missing evidence or uncertainty rather than guess.

11. **Question:** Why keep a holdout set?
   **Answer:** Avoid tuning to examples used to measure generalization.

12. **Question:** What belongs in prompt evaluation?
   **Answer:** Task quality, grounding, format, safety, subgroup results, latency and cost.

13. **Question:** What is paired evaluation?
   **Answer:** Comparing versions on the same examples to reduce sample variation.

14. **Question:** What are LLM judge risks?
   **Answer:** Bias, instability, rubric mismatch and poor calibration against people.

15. **Question:** Why not expose chain of thought?
   **Answer:** Hidden reasoning is not a proof and may be unreliable or sensitive.

16. **Question:** What is a refusal state?
   **Answer:** Explicit outcome indicating the request is disallowed or cannot be safely answered.

17. **Question:** Why test multilingual prompts?
   **Answer:** Quality and safety can vary with language and dialect.

18. **Question:** What is least privilege for tools?
   **Answer:** Expose only minimal actions/data needed for the task.

19. **Question:** Why idempotent tool actions?
   **Answer:** Retries should not duplicate consequential side effects.

20. **Question:** What should logs retain?
   **Answer:** Minimal safe metadata needed for operations and evaluation under retention policy.

21. **Question:** How detect prompt regression?
   **Answer:** Versioned test suite and staged rollout with quality and safety guardrails.

22. **Question:** What is a prompt template variable?
   **Answer:** Typed data value inserted into a fixed trusted message structure.

23. **Question:** Why delimit untrusted data?
   **Answer:** Clarify content boundaries, although delimiters alone cannot stop injection.

24. **Question:** What is an output repair loop risk?
   **Answer:** Repeated repair may mask failures, increase cost or turn invalid actions into valid-looking ones.

25. **Question:** What proves a prompt is safe?
   **Answer:** No prompt alone proves safety; layered controls, evaluations and monitoring reduce risk.

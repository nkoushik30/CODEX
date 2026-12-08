# Text Generation interview questions and answers

1. **Question:** What is greedy decoding?
   **Answer:** Select highest-score next token at each step.

2. **Question:** What is beam search?
   **Answer:** Maintain multiple likely token sequences during search.

3. **Question:** What is temperature?
   **Answer:** Rescales logits to control sampling sharpness.

4. **Question:** What is top-k?
   **Answer:** Restricts sampling to k highest-ranked tokens.

5. **Question:** What is top-p?
   **Answer:** Restricts to smallest set with cumulative probability p.

6. **Question:** What is EOS?
   **Answer:** End-of-sequence token.

7. **Question:** What is stop sequence?
   **Answer:** Configured text/token pattern ending generation.

8. **Question:** What is max-new-tokens?
   **Answer:** Limit on completion length excluding prompt.

9. **Question:** What is constrained decoding?
   **Answer:** Restrict token sequence to grammar/schema/allowed values.

10. **Question:** Why validate generated JSON?
   **Answer:** Model output can violate syntax or semantic constraints.

11. **Question:** What is repetition penalty?
   **Answer:** Logit adjustment discouraging repeated token patterns.

12. **Question:** Why seed not guarantee output?
   **Answer:** Runtime, batching, kernel or provider differences can change sampling.

13. **Question:** What is prompt template?
   **Answer:** Structured message construction with variables and serialization.

14. **Question:** Why separate roles?
   **Answer:** Preserve instruction/control boundaries and message semantics.

15. **Question:** What is truncation?
   **Answer:** Dropping input tokens to fit context maximum.

16. **Question:** Why track truncation?
   **Answer:** Important instructions/evidence may be removed.

17. **Question:** What is streaming?
   **Answer:** Delivering partial generated tokens as produced.

18. **Question:** What is cancellation?
   **Answer:** Stopping in-flight generation/resource use after client abandonment.

19. **Question:** Why output sanitization?
   **Answer:** Generated text may contain executable/untrusted markup.

20. **Question:** What is refusal?
   **Answer:** Model declines request under a safety behavior.

21. **Question:** What is prompt injection?
   **Answer:** Input attempts to override instructions or induce unsafe behavior.

22. **Question:** What is regression prompt set?
   **Answer:** Versioned representative inputs for comparing model/prompt changes.

23. **Question:** What is grounding metric?
   **Answer:** Measure whether response claims are supported by evidence.

24. **Question:** How test output variance?
   **Answer:** Repeat across seeds/runs and report distribution on prompt suite.

25. **Question:** Does fluent output prove correctness?
   **Answer:** No.

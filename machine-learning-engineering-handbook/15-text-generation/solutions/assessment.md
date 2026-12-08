# Text Generation assessment answer key

1. **Expected answer:** Select highest-score next token at each step.
2. **Expected answer:** Maintain multiple likely token sequences during search.
3. **Expected answer:** Rescales logits to control sampling sharpness.
4. **Expected answer:** Restricts sampling to k highest-ranked tokens.
5. **Expected answer:** Restricts to smallest set with cumulative probability p.
6. **Expected answer:** End-of-sequence token.
7. **Expected answer:** Configured text/token pattern ending generation.
8. **Expected answer:** Limit on completion length excluding prompt.
9. **Expected answer:** Restrict token sequence to grammar/schema/allowed values.
10. **Expected answer:** Model output can violate syntax or semantic constraints.
11. **Expected answer:** Logit adjustment discouraging repeated token patterns.
12. **Expected answer:** Runtime, batching, kernel or provider differences can change sampling.
13. **Expected answer:** Structured message construction with variables and serialization.
14. **Expected answer:** Preserve instruction/control boundaries and message semantics.
15. **Expected answer:** Dropping input tokens to fit context maximum.
16. **Expected answer:** Important instructions/evidence may be removed.
17. **Expected answer:** Delivering partial generated tokens as produced.
18. **Expected answer:** Stopping in-flight generation/resource use after client abandonment.
19. **Expected answer:** Generated text may contain executable/untrusted markup.
20. **Expected answer:** Model declines request under a safety behavior.
21. **Expected answer:** Input attempts to override instructions or induce unsafe behavior.
22. **Expected answer:** Versioned representative inputs for comparing model/prompt changes.
23. **Expected answer:** Measure whether response claims are supported by evidence.
24. **Expected answer:** Repeat across seeds/runs and report distribution on prompt suite.
25. **Expected answer:** No.
26. **Expected answer:** Greedy is deterministic highest score; sampling introduces controlled diversity.
27. **Expected answer:** Tune jointly on task prompts and measure quality, diversity, invalid output and variance.
28. **Expected answer:** Define EOS/stop strings/max tokens and partial-output behavior.
29. **Expected answer:** Prioritize instruction/evidence/query and expose truncation metadata.
30. **Expected answer:** Use grammar/schema constraints plus independent parse/semantic validation.

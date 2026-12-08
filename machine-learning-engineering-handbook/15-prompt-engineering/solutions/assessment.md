# Prompt Engineering assessment answer key

1. **Expected answer:** Designing and evaluating the model input/output contract for a task.
2. **Expected answer:** No. Authorization must be enforced by application code.
3. **Expected answer:** Untrusted input attempts to override instructions or induce unsafe behavior.
4. **Expected answer:** Treat it as untrusted data; constrain influence and validate resulting actions.
5. **Expected answer:** Representative, correct, diverse and focused on a pattern instructions do not convey.
6. **Expected answer:** Tracking exact template/config changes with evaluation and rollout provenance.
7. **Expected answer:** Reduce format ambiguity, while still requiring parsing and semantic validation.
8. **Expected answer:** Checking meaning, ranges and invariants beyond syntax.
9. **Expected answer:** No; validate schema, identity, authorization and side effects independently.
10. **Expected answer:** Explicit way to report missing evidence or uncertainty rather than guess.
11. **Expected answer:** Avoid tuning to examples used to measure generalization.
12. **Expected answer:** Task quality, grounding, format, safety, subgroup results, latency and cost.
13. **Expected answer:** Comparing versions on the same examples to reduce sample variation.
14. **Expected answer:** Bias, instability, rubric mismatch and poor calibration against people.
15. **Expected answer:** Hidden reasoning is not a proof and may be unreliable or sensitive.
16. **Expected answer:** Explicit outcome indicating the request is disallowed or cannot be safely answered.
17. **Expected answer:** Quality and safety can vary with language and dialect.
18. **Expected answer:** Expose only minimal actions/data needed for the task.
19. **Expected answer:** Retries should not duplicate consequential side effects.
20. **Expected answer:** Minimal safe metadata needed for operations and evaluation under retention policy.
21. **Expected answer:** Versioned test suite and staged rollout with quality and safety guardrails.
22. **Expected answer:** Typed data value inserted into a fixed trusted message structure.
23. **Expected answer:** Clarify content boundaries, although delimiters alone cannot stop injection.
24. **Expected answer:** Repeated repair may mask failures, increase cost or turn invalid actions into valid-looking ones.
25. **Expected answer:** No prompt alone proves safety; layered controls, evaluations and monitoring reduce risk.
26. **Expected answer:** Specify fields, evidence source, unknown handling, schema validation, confidence/escalation, privacy, cost and quality thresholds.
27. **Expected answer:** Use fixed trusted template and typed data fields; treat document contents as untrusted and test injection attempts.
28. **Expected answer:** Select small, representative and diverse examples covering normal and boundary cases; keep evaluation holdout separate.
29. **Expected answer:** Define types, required/optional fields, enums, null semantics and cross-field constraints; parse and validate independently.
30. **Expected answer:** Narrow allowlist/schema; validate principal, permission, arguments, idempotency and confirmation in deterministic service.

# Prompt Engineering practical task solutions

1. **Solution:** Specify fields, evidence source, unknown handling, schema validation, confidence/escalation, privacy, cost and quality thresholds.
2. **Solution:** Use fixed trusted template and typed data fields; treat document contents as untrusted and test injection attempts.
3. **Solution:** Select small, representative and diverse examples covering normal and boundary cases; keep evaluation holdout separate.
4. **Solution:** Define types, required/optional fields, enums, null semantics and cross-field constraints; parse and validate independently.
5. **Solution:** Narrow allowlist/schema; validate principal, permission, arguments, idempotency and confirmation in deterministic service.
6. **Solution:** Require explicit unknown/abstain state and source references; never encourage fabricated completion.
7. **Solution:** Include common, boundary, adversarial and subgroup examples with expected behavior and versioned labels.
8. **Solution:** Use paired representative examples and rubric; track quality, format, safety, latency and spend.
9. **Solution:** Stratify languages/dialects and measure task quality and failure rates; seek native reviewer coverage.
10. **Solution:** Store version, outcome metrics and minimal redacted fields; set access, retention and deletion policy.
11. **Solution:** Calibrate against human-rated set, check position bias/agreement and retain spot-check review.
12. **Solution:** Keep authority and permissions outside the prompt; isolate data, restrict tools and verify outputs/actions.

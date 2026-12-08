# AI Agents practical task solutions

1. **Solution:** Use an agent only where dynamic planning/tool selection adds measurable value over deterministic workflow.
2. **Solution:** Expose narrow tools with typed input/output, per-action authorization, timeout, quota and side-effect classification.
3. **Solution:** Set wall-clock, step, token, tool-call and cost budgets; define explicit terminal states.
4. **Solution:** Require human confirmation for high-impact or irreversible actions and bind approval to exact arguments.
5. **Solution:** Treat external/tool results as untrusted data; restrict authority and validate follow-up calls.
6. **Solution:** Use idempotency keys and bounded retries; detect duplicate action and retain operation state.
7. **Solution:** Store only useful, consented, scoped facts with source/time/deletion controls; avoid hidden sensitive memory.
8. **Solution:** Measure task completion, unsafe action, tool correctness, recovery, latency and cost on versioned traces.
9. **Solution:** Retry transient bounded errors, use fallback/compensation and tell caller what completed.
10. **Solution:** Capture plan/tool/version/decision metadata without secrets and correlate each external side effect.
11. **Solution:** Detect repeated state/tool arguments and enforce budgets/circuit breaker plus safe cancellation.
12. **Solution:** Sandbox tools, least privilege, staged traffic, policy tests, kill switch and audit/recovery.

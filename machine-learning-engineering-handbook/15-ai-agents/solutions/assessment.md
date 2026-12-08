# AI Agents assessment answer key

1. **Expected answer:** A model-driven system that selects actions/tools iteratively toward a goal.
2. **Expected answer:** When dynamic decisions materially help and risks/operations are controlled.
3. **Expected answer:** Typed contract defining allowed tool inputs and outputs.
4. **Expected answer:** Limit actions and authority available to the model.
5. **Expected answer:** External state change such as sending, writing, purchasing or deleting.
6. **Expected answer:** Before high-impact/irreversible operations with approval bound to exact action.
7. **Expected answer:** Untrusted content tries to alter plan or induce unauthorized tool use.
8. **Expected answer:** No; validate and treat it as untrusted input.
9. **Expected answer:** Limit steps, tool calls, tokens, wall-clock and provider spend.
10. **Expected answer:** Repeated same operation does not produce duplicate effects.
11. **Expected answer:** Follow-up step that counteracts a prior effect when rollback is unavailable.
12. **Expected answer:** Ordered record of model decisions, tool calls and outcomes.
13. **Expected answer:** Task success, unsafe actions, tool validity, retries, latency and cost.
14. **Expected answer:** A person reviews/approves a decision/action during execution.
15. **Expected answer:** Check operation state by idempotency key before retrying.
16. **Expected answer:** Minimal scoped tool permissions for a particular task/user.
17. **Expected answer:** Contain impact and restrict filesystem/network/process access.
18. **Expected answer:** Repeated or excessive actions without progress or termination.
19. **Expected answer:** Track repeated states/actions and impose strict execution budgets.
20. **Expected answer:** Purpose, consent, minimal retention, scope and deletion.
21. **Expected answer:** Principal, action arguments, approval, tool result and correlation under safe logging.
22. **Expected answer:** Operational mechanism to stop runs or disable tools quickly.
23. **Expected answer:** Self-review may help but independent deterministic validation remains necessary.
24. **Expected answer:** Distinguish success, refusal, timeout, partial completion and error.
25. **Expected answer:** Repeatable evaluation fixture, not guarantee against new real-world behavior.
26. **Expected answer:** Use an agent only where dynamic planning/tool selection adds measurable value over deterministic workflow.
27. **Expected answer:** Expose narrow tools with typed input/output, per-action authorization, timeout, quota and side-effect classification.
28. **Expected answer:** Set wall-clock, step, token, tool-call and cost budgets; define explicit terminal states.
29. **Expected answer:** Require human confirmation for high-impact or irreversible actions and bind approval to exact arguments.
30. **Expected answer:** Treat external/tool results as untrusted data; restrict authority and validate follow-up calls.

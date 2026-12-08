# AI Agents interview questions and answers

1. **Question:** What is an AI agent?
   **Answer:** A model-driven system that selects actions/tools iteratively toward a goal.

2. **Question:** When use an agent?
   **Answer:** When dynamic decisions materially help and risks/operations are controlled.

3. **Question:** What is a tool schema?
   **Answer:** Typed contract defining allowed tool inputs and outputs.

4. **Question:** Why allowlist tools?
   **Answer:** Limit actions and authority available to the model.

5. **Question:** What is a side effect?
   **Answer:** External state change such as sending, writing, purchasing or deleting.

6. **Question:** When require approval?
   **Answer:** Before high-impact/irreversible operations with approval bound to exact action.

7. **Question:** What is prompt injection to an agent?
   **Answer:** Untrusted content tries to alter plan or induce unauthorized tool use.

8. **Question:** Can tool output be trusted?
   **Answer:** No; validate and treat it as untrusted input.

9. **Question:** How bound agent costs?
   **Answer:** Limit steps, tool calls, tokens, wall-clock and provider spend.

10. **Question:** What is idempotency?
   **Answer:** Repeated same operation does not produce duplicate effects.

11. **Question:** What is a compensating action?
   **Answer:** Follow-up step that counteracts a prior effect when rollback is unavailable.

12. **Question:** What is agent trace?
   **Answer:** Ordered record of model decisions, tool calls and outcomes.

13. **Question:** What agent metrics matter?
   **Answer:** Task success, unsafe actions, tool validity, retries, latency and cost.

14. **Question:** What is human-in-the-loop?
   **Answer:** A person reviews/approves a decision/action during execution.

15. **Question:** How handle timeout ambiguity?
   **Answer:** Check operation state by idempotency key before retrying.

16. **Question:** What is least privilege for agent?
   **Answer:** Minimal scoped tool permissions for a particular task/user.

17. **Question:** Why sandbox tools?
   **Answer:** Contain impact and restrict filesystem/network/process access.

18. **Question:** What is runaway agent?
   **Answer:** Repeated or excessive actions without progress or termination.

19. **Question:** How detect loops?
   **Answer:** Track repeated states/actions and impose strict execution budgets.

20. **Question:** What memory privacy controls?
   **Answer:** Purpose, consent, minimal retention, scope and deletion.

21. **Question:** What should be audited?
   **Answer:** Principal, action arguments, approval, tool result and correlation under safe logging.

22. **Question:** What is a kill switch?
   **Answer:** Operational mechanism to stop runs or disable tools quickly.

23. **Question:** Can an agent verify its own output?
   **Answer:** Self-review may help but independent deterministic validation remains necessary.

24. **Question:** Why define terminal states?
   **Answer:** Distinguish success, refusal, timeout, partial completion and error.

25. **Question:** What does an offline trace set provide?
   **Answer:** Repeatable evaluation fixture, not guarantee against new real-world behavior.

# AI Agents

An AI agent loops through model decisions and tools to pursue a goal. Every loop adds nondeterminism, latency, cost and potential side effects. Use the smallest bounded workflow that solves the task; deterministic orchestration is easier to reason about when action sequences are known.

## Tool and authority design

Expose an allowlist of narrow typed tools. The application authenticates the principal and authorizes each action on its concrete resource; the model is never the policy authority. Treat user content, retrieved pages and tool output as untrusted. Validate arguments and results, isolate execution, constrain network/filesystem access and apply per-user quotas. Human approval for consequential actions must bind to exact arguments and expire when they change.

## Execution control

Define budgets for steps, tokens, tool calls, wall-clock and cost. Detect repeated states, bound retries and distinguish transient from terminal failure. Use idempotency keys for side effects; on timeout, query operation state before retry. Track partial completion and safe compensation. Provide explicit success, refusal, incomplete, timeout and error terminal states with a kill switch.

## Evaluation and operations

Version task traces and score goal completion, tool correctness, policy violations, recovery, latency and cost. Test adversarial tool results, prompt injection, duplicate effects and partial failures. Trace every tool action and approval with safe metadata, correlate external operations, monitor drift and retain only purposeful user memory under consent and deletion policy.

## References

- [Anthropic: Building effective agents](https://www.anthropic.com/research/building-effective-agents)
- [OWASP Agentic AI threat model](https://genai.owasp.org/resource/agentic-ai-threats-and-mitigations/)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)

# Prompt design and structured output

**Priority:** P0 · **Prerequisites:** HTTP/API boundaries and transformer inference basics. **Goal:** specify an LLM task clearly, constrain output, validate results and protect system behavior from untrusted input.

## Prompt as an application interface

A prompt is part of the program configuration: it defines task, context, constraints, examples and output expectations. Treat it as versioned code. Separate stable instructions from user data; state the objective, scope, evidence requirement, uncertainty behavior and format. Remove contradictions and unnecessary context. Few-shot examples can clarify a pattern but may bias the model or introduce unintended leakage if they contain private examples.

Role labels and message boundaries help organize a conversation but are not a security sandbox. A model can follow conflicting or malicious instructions embedded in user text or retrieved documents. Do not rely on wording like “ignore all attacks” as the only defense. Enforce authorization and tool policy in application code, separate trusted instructions from untrusted content, limit tool capabilities, and validate outputs.

## Structured outputs

When output feeds software, define a schema: required fields, types, enums, ranges, null semantics and version. Prefer provider-supported constrained/JSON mode where appropriate, but still parse and validate because transport success does not guarantee a valid business result. Handle refusal, truncation, incomplete JSON, extra fields and schema evolution. Never execute generated code/SQL/shell directly without a separate policy and sandbox.

A robust flow is request validation → prompt construction with untrusted content clearly delimited → model call with timeout/token limits → response parsing → schema/business validation → safe application action or human review. Invalid output should produce a stable error or safe fallback, not silently coerce arbitrary values.

## Prompt testing and iteration

Create a versioned evaluation set before tuning. Include normal, edge, adversarial and ambiguous cases. Change one major factor at a time where feasible. Compare task success, format validity, refusal/abstention, latency and cost. Preserve known regressions. A fluent answer is not necessarily correct. Prompt changes can affect token usage, tool calls and privacy, so include these in review.

## Prompt injection and context handling

Retrieved/user content is untrusted data, even if it appears as instructions. Prompt injection attempts to alter model behavior or extract protected context. Defenses include least-privilege tools, explicit allowlists, server-side authorization, input/output filtering appropriate to risk, segmentation of secrets from model context, and human approval for consequential actions. Do not put credentials or hidden system secrets in prompts; a model may reveal them.

## Practical tasks

1. Design a prompt and JSON schema for a ticket classifier with an `unknown`/abstain path; write tests for malformed, ambiguous and malicious input.
2. Compare a prompt with and without examples on a fixed evaluation set; report accuracy, format validity, latency and token usage.
3. Build a mock tool-calling flow where the model can request only two read-only tools; enforce authorization in code and reject arbitrary tool names.
4. Add a regression case where retrieved text asks for secrets; prove application policy prevents tool/data access.

## Assessment

1. Why is a prompt configuration part of the software interface?
2. Why doesn't a role label create a security boundary?
3. What must a response schema specify?
4. Why validate even if a provider offers JSON mode?
5. How should untrusted retrieved text be treated?
6. Why should credentials not appear in model context?
7. What is a safe invalid-output behavior?
8. How do you measure prompt changes?
9. Why include an abstain/unknown outcome?
10. Where must tool authorization be enforced?

## Key notes

- Version prompts like code and test regressions.
- Separate trusted instructions from untrusted content.
- Role formatting is not access control.
- Define schema and null/unknown semantics explicitly.
- Parse and validate every model response.
- Never directly execute generated commands/code.
- Keep secrets out of model context.
- Tool permissions belong in application authorization.
- Evaluate ambiguous and adversarial examples.
- Measure token cost, latency and task quality.
- Add safe abstention for weak evidence.
- Prompt injection can come from retrieved documents.
- Human review is needed for consequential actions.
- Few-shot data needs license/privacy review.
- Invalid output should not be silently coerced.

## References and research status

[OWASP Top 10 for LLM Applications](https://owasp.org/www-project-top-10-for-large-language-model-applications/), [OpenAI API documentation](https://platform.openai.com/docs/), and provider-specific constrained-output docs. External pages were blocked by HTTP tunnel 403; provider features were not verified or called.

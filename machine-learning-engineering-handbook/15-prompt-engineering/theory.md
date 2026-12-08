# Prompt Engineering

Prompt engineering defines a versioned interface between an application and a model: instructions, examples, variable data, tool contracts, output constraints and evaluation. A prompt is not a security boundary and does not guarantee a particular answer. Keep application policy and authorization in deterministic code.

## Design method

Start with a task contract: inputs, outputs, allowed evidence, prohibited actions, refusal conditions, latency/cost budget and measurable acceptance criteria. Use concise, explicit instructions and delimit untrusted data as data. Role messages may affect model behavior, but a quoted instruction inside retrieved content remains adversarial input. Never place secrets in a prompt on the assumption the model will hide them.

Use examples only when they demonstrate a desired pattern that instructions alone do not convey. Select representative and boundary examples; avoid accidental label leakage, contradictory instructions and brittle overfitting. For multi-step tasks, ask for a compact internal workflow only if it improves observable results; do not treat hidden reasoning as a proof. Prefer concise requested outputs and independently validate them.

## Structured output and tools

Specify a JSON/schema or grammar when supported, then parse and validate types, ranges, enums and cross-field invariants. A syntactically valid object can still be wrong. Tool calls are untrusted proposals: validate arguments, identity, authorization, idempotency and side effects in application code. Use allowlisted tools and narrow schemas; require confirmation for consequential operations. Handle refusal, timeout, truncation, malformed output and tool errors as explicit states.

## Evaluation and iteration

Maintain a versioned regression set with normal, edge, adversarial and multilingual cases. Compare prompt versions on task quality, factual grounding, format validity, refusal behavior, subgroup performance, latency and cost. Use paired evaluation where possible, blind human review for subjective dimensions, and separate tuning from holdout examples. LLM-as-judge scores need calibration and spot checks. Log prompt/template version and safe metadata without retaining unnecessary sensitive content.

## References

- [OpenAI prompt engineering guide](https://platform.openai.com/docs/guides/prompt-engineering)
- [OWASP LLM prompt injection prevention](https://cheatsheetseries.owasp.org/cheatsheets/LLM_Prompt_Injection_Prevention_Cheat_Sheet.html)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)

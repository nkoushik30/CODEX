# AI threat modeling, prompt injection and data protection

**Priority:** P0 · **Prerequisites:** application security, data governance, retrieval and tool workflows. **Goal:** identify AI-specific attack paths and enforce protection at system boundaries rather than trusting model instructions.

## Threat model

Identify assets (private data, credentials, model weights, tool authority, user trust), actors, trust boundaries, entry points, dependencies and impact. AI attack surfaces include user prompts, retrieved documents, fine-tuning data, provider APIs, tools, output rendering, logs and artifact supply chains. Map abuse cases such as data exfiltration, cross-tenant retrieval, unauthorized tool action, denial of service, model theft and harmful output.

Assess likelihood, impact, detectability and existing controls. Update the threat model when tools, data sources, models or deployment environments change. A safety policy without a technical enforcement path is not a control.

## Prompt injection

Prompt injection places instructions in user input or retrieved content to influence a model beyond intended behavior. It can be direct or indirect, such as text hidden in a document. Because instructions and data share model context, prompt wording alone cannot reliably separate trusted policy from untrusted text.

Controls include keeping secrets out of context; treating retrieved/user content as data; enforcing authorization in code before retrieval/tool access; constraining tool schemas and allowlists; minimizing context; validating outputs; requiring human approval for consequential side effects; isolating execution; rate-limiting; monitoring abuse; and testing adversarial cases. Do not give a model broad shell/database/cloud credentials. A refusal filter may help but cannot replace least privilege.

## Privacy and data governance

Classify inputs/outputs and know where provider data is processed, retained and used. Minimize collection and logging. Review consent, contractual terms, retention, deletion, residency and training use before sending sensitive data to a model service. De-identification is not guaranteed anonymity. Support deletion across source corpus, indexes, caches, exports and derived artifacts when policy requires; model unlearning is separate and must not be promised without evidence.

## Output and tool safety

Model output is untrusted. Escape content in HTML/SQL/shell contexts; validate schema and semantic bounds; do not execute generated code by default. Enforce authorization at the action boundary, not by asking the model. Use read-only tools first, allowlisted targets, quotas, deadlines and exact-action approvals. Record a minimal audit trail without raw secrets/prompts.

## Practical tasks

1. Threat-model a RAG support assistant and mark trust boundaries/data classes.
2. Seed a synthetic document with indirect injection and test that it cannot cause a cross-tenant read or tool invocation.
3. Add a mock approval gate for a destructive action and bind approval to canonical parameters.
4. Review logs for sensitive prompt/response leakage; create redaction and retention policy.

## Incident response

For suspected exposure or unauthorized action: contain tool credentials/access, revoke or rotate secrets, preserve authorized evidence, determine affected tenants/data/artifacts, notify owners under policy, stop risky workflows, patch and add regression cases. Verify model-generated incident summaries against source evidence.

## Assessment

1. Why isn't prompt injection solved by stronger wording alone?
2. Where should tenant authorization be enforced?
3. Why keep credentials out of context?
4. Why is a tool schema insufficient as a security control?
5. How should generated HTML/SQL be handled?
6. What governance questions apply before sending private data to a provider?
7. Why is de-identification not a guarantee?
8. What should an AI threat model include?
9. What is exact-action approval?
10. What evidence should incident response preserve?

## Key notes

- Map assets, actors, boundaries, entry points and impacts.
- Treat user/retrieved text as untrusted.
- Model instructions are not a security boundary.
- Enforce authorization before access/action.
- Keep secrets out of prompts and logs.
- Minimize tool scope and use allowlists.
- Validate outputs and escape context-specific content.
- Require approval for impactful side effects.
- Apply quotas/deadlines against abuse and cost.
- Review provider retention/data terms.
- De-identification reduces but does not eliminate risk.
- Deletion includes indexes/caches/exports where required.
- Monitor abuse without retaining excess content.
- Preserve evidence and rotate credentials during incidents.
- Re-test after model/tool/data-source changes.

## References and research status

[OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/), [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework), [NIST Privacy Framework](https://www.nist.gov/privacy-framework). External pages could not be fetched due HTTP tunnel 403; no red-team test or provider review was run.

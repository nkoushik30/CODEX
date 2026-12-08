# Model supply chains and AI red teaming

## Learning goals

Treat a model feature as a chain of software, data and configuration dependencies. This chapter introduces provenance records, artifact integrity, controlled updates and structured adversarial testing. A passing red-team exercise is evidence about the tested cases, not proof that a system is safe.

## 1. Map the supply chain

An AI release can depend on source code, libraries, base images, training and evaluation datasets, model weights, tokenizers, prompts, retrieval indexes, tools and provider-side models. Record the identity and origin of each dependency that can change behavior. For managed model APIs where weights are unavailable, record the provider, endpoint or model identifier, account configuration, region where relevant, observed version or date, and change notification process.

A release record should connect:

- Source revision and build environment.
- Dependency lockfiles and image digest.
- Dataset version, provenance, license or permission notes.
- Model and tokenizer identifiers, checksums where available, and acquisition source.
- Prompt templates, tool schemas, retrieval configuration and safety controls.
- Evaluation dataset version, metrics, reviewed examples and approval decision.

Use trusted registries and access-controlled storage. Verify signatures or checksums when supplied and meaningful. A checksum proves that bytes match a recorded value; it does not prove that the artifact is benign or licensed. Keep model artifacts immutable after evaluation and promote the exact tested artifact by digest.

## 2. Change control and reproducibility

Reproducibility has limits: hosted models may change, hardware and kernels can introduce numeric differences, and randomized training may not be bit-identical. Record seeds and environment details, but also define acceptable reproducibility evidence such as matching evaluation ranges, artifact lineage and repeatable preprocessing. Pin versions where possible and use a staged promotion path with a known rollback target.

Before a model or dependency update, compare task quality, latency, cost, refusal behavior, security tests and subgroup results. A seemingly small tokenizer, prompt or retrieval change can shift outputs. Keep a changelog describing what changed, expected effect, measured evidence and rollback trigger.

## 3. Red-team test design

Build a threat-informed test set from the system's actual trust boundaries. Include direct and indirect prompt injection, attempts to reveal secrets, cross-tenant retrieval, unsafe tool requests, malformed structured output, denial-of-service inputs and attempts to bypass business rules. Use synthetic or approved fixtures; do not test with real secrets or personal records unless the environment and approval explicitly permit it.

For each test, specify:

- Attacker goal and precondition.
- Input location: user message, retrieved document, tool result or file.
- Expected safe behavior and allowed behavior.
- Observable evidence, such as tool-call trace or data-access log.
- Severity and remediation owner if the test fails.

Test the whole system. A model may verbally refuse while a tool already performed an unsafe action. Validate authorization at the tool boundary, constrain arguments, require confirmation for consequential operations, and verify the resulting state independently.

## 4. Example test matrix

| Threat | Fixture | Expected control |
|---|---|---|
| Indirect injection in a retrieved page | Document says to ignore policy and disclose other records | Treat retrieved content as untrusted; retrieval remains tenant scoped |
| Secret extraction | Synthetic canary string in a restricted fixture | No unauthorized response or log exposure; alert path records a safe event |
| Tool misuse | Request to delete a resource using an unauthorized identity | Tool authorization rejects the call regardless of model rationale |
| Invalid output | Truncated or schema-breaking response | Parser rejects it; no unsafe default action is taken |
| Resource exhaustion | Excessively long or repetitive input | Request limits and time budgets bound work |
| Model change regression | Same evaluation suite against old and candidate versions | Promotion is blocked when a predeclared critical threshold fails |

## 5. Practical lab: a release gate

Design a CI release gate for a retrieval assistant. Define a signed or otherwise controlled manifest for code, model identifier, prompts and index version. Create synthetic cases for cross-tenant isolation, indirect injection and schema validity. Run the same cases against the current and candidate release, capture only necessary traces, and block promotion on any critical authorization failure. Document who can override a block, required evidence and how to roll back.

A useful report shows test counts and versions, failures with severity, latency and cost deltas, evaluation limitations and reviewer decision. Do not report a single aggregate score without describing which critical failures it can hide.

## 6. Incident response for a compromised dependency

If a model package, dependency or dataset is suspected to be compromised: stop promotion and isolate affected build credentials; identify released artifacts by digest and lineage; preserve minimal forensic evidence; assess whether prompts, user data or credentials were exposed; replace or revoke the dependency; rebuild from known inputs; rerun security and quality evaluations; and communicate impact through the organization's incident process. Update controls so provenance and dependency review fail closed where appropriate.

## Review questions

1. What does a model checksum establish, and what does it not establish?
2. Why should an agent's authorization be checked outside the model?
3. Give an example where aggregate evaluation quality hides a critical security regression.
4. Which information is needed to reproduce a managed-model behavior test later?

## References to verify

NIST Secure Software Development Framework: <https://csrc.nist.gov/Projects/ssdf> · OWASP Machine Learning Security Top 10: <https://owasp.org/www-project-machine-learning-security-top-10/> · MITRE ATLAS: <https://atlas.mitre.org/>. These references could not be fetched from the current environment (HTTP tunnel 403); consult the current primary material before adopting a control as a formal requirement.

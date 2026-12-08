# Phase 13 — AI security, safety and governance

**Focus:** Threat modeling, privacy, prompt injection, data exfiltration, model supply chain, abuse, bias, provenance, red teaming, access control and human oversight.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Threat-model an AI feature, implement mitigations and test with benign adversarial fixtures in an isolated environment.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.

## Detailed chapters

- [Threat modeling and prompt injection](chapters/01-ai-threat-modeling-and-prompt-injection.md)
- [Privacy, data handling and governance](chapters/02-privacy-and-governance.md)
- [Model supply chains and red teaming](chapters/03-model-supply-chain-and-red-teaming.md)
- [Abuse monitoring and incident response](chapters/04-abuse-monitoring-and-incident-response.md)

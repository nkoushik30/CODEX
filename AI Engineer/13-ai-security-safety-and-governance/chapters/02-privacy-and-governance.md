# Privacy, data handling and AI governance

## Learning goals

After this chapter, you should be able to map data flows through an AI feature, reduce exposure of personal or confidential information, define retention and deletion behavior, and maintain evidence that a model and its outputs are used within an approved purpose. Governance is an engineering lifecycle: assign owners, record decisions, test controls, and revisit them when data, models, users or use cases change.

## 1. Map the data lifecycle

A useful inventory follows information from collection to deletion:

1. **Collection:** What is collected, from whom, under what notice and purpose?
2. **Preparation:** What is copied, cleaned, labeled, joined or derived? Can identifiers be removed or generalized?
3. **Training or indexing:** Which dataset version, model, embedding or search index contains the data?
4. **Inference:** What context is sent to a model provider or internal service? Which tools can receive it?
5. **Logging and review:** Are prompts, completions, traces, feedback or evaluation examples retained? Who can see them?
6. **Retention and deletion:** What is the retention period and how does deletion propagate to replicas, caches, indexes, backups and derived artifacts?

The inventory should name system boundaries and owners. An example flow is: user request → application validation → retrieval store → model endpoint → output filter → user. Add logging and human-review paths explicitly; they often become overlooked copies of sensitive content.

## 2. Minimize and protect data

Collect only fields needed for the stated task. Separate account identifiers from content when possible, restrict access by role and environment, encrypt traffic and storage according to the platform, and avoid placing secrets or raw personal data in ordinary logs. Redaction can reduce exposure but is imperfect: test it against realistic formats and adversarial variants, and do not treat pseudonyms as anonymous when they can be re-linked.

For external model services, determine what is transmitted, whether it is retained, which region and subprocessors apply, and what contractual controls exist. Route sensitive workloads only to endpoints and configurations approved for that data. Do not assume that a vendor's general privacy statement covers a particular deployment or account setting.

## 3. Retention, deletion and lineage

Deletion is a workflow, not a database command. Track where a record was copied and identify derived objects that may require rebuilds. A practical deletion record includes a stable internal request ID, affected stores, completion timestamps, exceptions and an auditable outcome. Avoid writing the sensitive value itself into the audit log.

Training data raises additional questions: can the source record be located in dataset manifests, is retraining or unlearning required by the applicable policy, and how will the replacement model be evaluated? State the supported deletion behavior precisely; do not promise removal from a trained model unless the method and evidence support that promise.

## 4. Governance controls and evidence

A lightweight AI system record should include:

- Intended use, prohibited uses, user groups and accountable owner.
- Data sources, licenses or permissions, sensitivity, geography and retention.
- Model/provider, version, configuration, known limitations and change history.
- Evaluations for quality, robustness, privacy, misuse and accessibility where relevant.
- Human review and escalation paths for consequential decisions.
- Monitoring signals, incident contacts, rollback or disable procedure.
- Approval history and the conditions that trigger reassessment.

Risk assessment should be proportionate to impact. A low-impact drafting helper and a system influencing access to essential services need different review depth. Assess foreseeable misuse and unequal error rates across relevant user groups; document what was tested, what was not tested, and why residual risk is accepted.

## 5. Practical exercise: trace a support assistant

**Scenario:** A customer-support assistant retrieves account records, sends a question and selected records to a hosted language model, and stores traces for quality review.

1. Draw the data flow and list every copy, including analytics and reviewer tools.
2. Classify fields and decide which fields are essential to answer a request.
3. Propose controls for access, transport, retention, redaction, provider routing and reviewer permissions.
4. Define deletion behavior for source records, search indexes, caches, logs and backups.
5. Write three acceptance checks that can be tested before release.

**Worked outline:** Send a minimal, authorized account summary rather than the full customer record; enforce tenant scoping before retrieval; use a configured endpoint approved for the data class; keep sensitive values out of general telemetry; use short, documented trace retention with restricted reviewer access; connect deletion requests to index rebuilds and cache invalidation; record a deletion receipt without copying the underlying content. Tests should include cross-tenant retrieval denial, a redaction fixture and verification that expired trace IDs are no longer available through the review interface. Exact controls depend on the service contract and applicable law.

## 6. Failure scenarios

- **A prompt log contains access tokens.** Revoke tokens, restrict and preserve only necessary incident evidence, identify downstream copies, remove or quarantine exposed traces, and add a secret detector test to the logging path.
- **A user requests deletion of indexed content.** Locate source and derived records using lineage, block serving while deletion is pending if required, invalidate caches and verify the index no longer returns the record.
- **A model update changes behavior for a sensitive group.** Stop promotion, compare subgroup metrics and examples, assess data or policy changes, and resume only after the owner accepts documented evidence.
- **An assistant reveals one tenant's record to another.** Disable the affected retrieval path, preserve minimal audit evidence, determine the access-control defect and affected scope, notify the incident owner, then add an isolation regression test.

## 7. Release checklist

- Purpose, owner, data sources, model version and user-facing limits are recorded.
- Data sent to providers is minimized and uses an approved route.
- Retention and deletion cover logs and derived indexes, not only the primary store.
- Access to traces, labels and evaluation data is restricted and audited.
- Risk-relevant evaluations and human escalation have named owners.
- A rollback or disable path was exercised in a non-production environment.

## Key terms

**Data minimization:** limiting collection and use to what the task needs. **Lineage:** records connecting a source to derived datasets and artifacts. **Purpose limitation:** using data within the defined and authorized purpose. **Residual risk:** risk that remains after controls are applied.

## Review questions

1. Why can deleting a row from the source database leave information in a retrieval index?
2. What belongs in an audit record if the prompt itself contains private data?
3. How would you verify a provider's retention setting for the actual deployed endpoint?
4. Which changes should trigger a new governance review?

## References to verify

NIST AI Risk Management Framework: <https://www.nist.gov/itl/ai-risk-management-framework> · NIST Privacy Framework: <https://www.nist.gov/privacy-framework> · OWASP Top 10 for LLM Applications: <https://owasp.org/www-project-top-10-for-large-language-model-applications/>. These links are citations for follow-up reading; external pages could not be retrieved in the current environment (HTTP tunnel 403), so version-specific claims have not been independently checked.

# Abuse monitoring and incident response for AI features

## Learning goals

An AI feature can be misused through ordinary product paths as well as prompt attacks. This chapter turns a threat model into observable controls, an incident workflow and a recovery plan. Monitoring should identify harmful patterns while minimizing collection of sensitive user content.

## 1. Define abuse cases and boundaries

Write down behaviors the product must prevent or limit: unauthorized data retrieval, account enumeration, automated harassment, dangerous instructions outside the product purpose, costly repeated requests, tool actions without authority, or attempts to evade usage limits. Connect each case to a control and an owner. A generic instruction to “use AI responsibly” is not an enforceable control.

Use layered defenses. Authentication and authorization decide who can access a record or action. Rate limits and quotas bound resource use. Retrieval filters enforce tenant and permission boundaries. Tool adapters validate schemas and re-check authorization. Model instructions and output filters can reduce unwanted behavior but should not be the only security boundary.

## 2. Monitoring with privacy in mind

Prefer structured events that describe control outcomes rather than storing full prompts and responses by default. Useful events can include request ID, model/config version, safety-control decision, tool name, authorization result, token or cost band, latency, and a privacy-reviewed risk category. Avoid raw sensitive content, credentials and unnecessary stable identifiers.

Define alert thresholds using a baseline and operational owner. Examples include elevated tool authorization denials, unusually high request rates, repeated retrieval boundary failures, sudden cost increases or an increase in human escalations. A single unusual model response is usually not enough to infer intent; combine signals carefully, preserve uncertainty and avoid punitive decisions based solely on an automated classifier.

Access to abuse telemetry should be restricted, audited and time-limited. If human review requires content, make the access purpose explicit, redact where practical and retain only what the review policy needs. Document how users can report a problem and how reports reach a trained reviewer.

## 3. Incident severity and response

Triage by impact, scope, confidence and ongoing exposure. A low-confidence harmful completion shown to one user differs from confirmed cross-tenant disclosure or unauthorized execution of a destructive tool. Maintain a short response playbook:

1. **Contain:** disable the affected action, route, model version or retrieval path; rate-limit traffic if needed.
2. **Preserve:** retain minimal relevant logs and version metadata under incident access controls.
3. **Scope:** identify affected users, data classes, model/config versions and time window.
4. **Remediate:** fix the boundary or configuration defect; rotate exposed credentials if applicable.
5. **Verify:** run regression tests against the original attack path and adjacent cases.
6. **Communicate:** follow the organization's privacy, security and customer notification process.
7. **Learn:** update the threat model, owner, runbook and monitoring thresholds.

Do not overwrite forensic evidence during an emergency patch. Record which mitigations were applied and when. If the impact is unclear, state the uncertainty and continue investigation rather than reporting an unsupported scope.

## 4. Kill switches and degraded modes

A kill switch should be scoped and testable: disable one tool, model route, retrieval source or feature cohort without requiring a full application outage where feasible. Define the safe degraded mode. For a drafting assistant, this might be a clear “temporarily unavailable” response; for a system with an alternate human workflow, route to that workflow. Do not silently use a weaker model or broaden permissions as a fallback.

Exercise the control in a non-production environment, verify permissions around who can invoke it, and check that telemetry shows the switch state. A control that exists only as undocumented manual database edits is difficult to use safely under pressure.

## 5. Tabletop exercise

**Incident:** An assistant begins making repeated tool calls that export records. The application has per-user rate limiting, but logs show only the final response and do not identify tool authorization decisions.

- Identify immediate containment actions and the smallest safe scope.
- List evidence needed to determine whether records were actually exported.
- Name the teams or roles that own security, privacy, product and customer communications.
- Design three telemetry events that help future triage without recording the records themselves.
- Write a test that proves the tool adapter rejects an unauthorized export even when the model requests it.

**Expected outline:** Disable the export tool or affected feature cohort, preserve tool service audit logs and model/config versions, identify whether the export backend committed work, and use the established incident process to assess impact. Add structured tool-call attempt/result events with authorization outcome and operation ID, plus a bounded risk category. Test authorization at the backend boundary, not only via a prompt-level refusal. Define an approved human workflow for any pending requests.

## 6. Metrics and pitfalls

Track policy and authorization denials, tool invocation rates, report volume, escalations, response time, request cost and kill-switch state. Review false positives and false negatives with representative samples under controlled access. A rising denial rate can mean an attack, a product regression or a change in user behavior; investigate context before expanding restrictions.

Do not optimize a safety metric in isolation. If a refusal rate falls, quality may improve or a safeguard may have regressed. Pair system-level measures with audited examples and known attack fixtures. Document blind spots such as unobserved provider-side changes or incomplete user reporting.

## Review questions

1. Which security decisions must be enforced outside the model?
2. What information is sufficient to investigate tool misuse without logging raw content?
3. What should a kill switch disable, and how will operators know it worked?
4. Why should incident scope include model and prompt configuration versions?

## References to verify

NIST AI Risk Management Framework: <https://www.nist.gov/itl/ai-risk-management-framework> · OWASP GenAI Security Project: <https://genai.owasp.org/> · NIST Computer Security Incident Handling Guide: <https://csrc.nist.gov/pubs/sp/800/61/r2/final>. External pages remain unavailable from this environment (HTTP tunnel 403); confirm current guidance and organizational procedures before operational use.

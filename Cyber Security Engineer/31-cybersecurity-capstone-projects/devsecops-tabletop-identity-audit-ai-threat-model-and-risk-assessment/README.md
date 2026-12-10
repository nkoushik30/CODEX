# DevSecOps, tabletop, identity audit, AI threat model and risk assessment

> Chapter 31: [Cybersecurity Capstone Projects](../README.md)

## Learning objective

Explain devsecops, tabletop, identity audit, ai threat model and risk assessment in your own words, identify its place in a system, and make a defensible security recommendation.

## First principles

DevSecOps, tabletop, identity audit, AI threat model and risk assessment is a security engineering subject within cybersecurity capstone projects. Start by identifying the asset and business purpose involved. Determine which components exchange data or authority, what assumptions they make, and where a failure could affect confidentiality, integrity, availability, privacy or safety. A control is useful when it changes the likelihood or impact of a defined failure and can be operated and monitored.

## How it works

Trace the normal path first: a user or service makes a request; an operating system, application, network or cloud component evaluates state and policy; the system records a result; another component consumes that result. Establish the inputs, trust boundaries, identities, configuration, logs and failure modes. Then ask whether the decision is explicit, least privileged, authenticated, validated and observable. The exact implementation varies by product and protocol, so verify details in the primary documentation linked below.

```mermaid
flowchart LR
  A[Business need / input] --> B[Identity and policy decision]
  B --> C[System or service]
  C --> D[Protected asset]
  C --> E[Logs and monitoring]
  E --> F[Review, response and improvement]
```

## Security analysis

A weakness can arise from unsafe defaults, excessive authority, missing validation, stale software, weak separation, insufficient monitoring or incorrect assumptions about a trusted component. Abuse is modeled here only at a conceptual level: an actor takes advantage of the gap to access, alter, disrupt or disclose an asset. Indicators depend on the system and should be correlated with identity, endpoint, application and network evidence rather than treated as proof in isolation.

**Prevention:** document the intended boundary, apply a secure baseline, minimize permissions, maintain supported versions, validate inputs and configuration, protect secrets, and use layered controls.

**Detection:** collect relevant events with reliable timestamps and identity context; alert on deviations from a defined baseline; preserve evidence and test detections using synthetic data.

**Response and recovery:** scope affected assets, contain using approved procedures, preserve evidence, remediate the underlying cause, restore from a known-good state, rotate exposed credentials when warranted, and record follow-up owners. Controls reduce risk but can fail through blind spots, poor tuning, operational bypass or compromised administrators.

## Worked examples

- **Everyday model:** treat the concept like a library checkout process: establish what is being protected, who may act, what evidence records the decision, and how exceptions are reviewed. The analogy clarifies the control objective but does not reproduce technical details.
- **Fictional enterprise:** a company inventories the systems involved, defines a policy and owner, logs decisions centrally, assigns a responder, and runs a tabletop with fabricated evidence. The team records residual risk and remediation dates.
- **Professional judgment:** choose controls based on the threat model, business impact, operational capacity and applicable requirements. Avoid claiming a control makes a system “unhackable.”

## Tools and evidence

Select a tool only after identifying the question it must answer. Prefer native audit logs, configuration exports and vendor-supported inspection features; record tool version, collection time, scope and limitations. Use only local, owned or explicitly authorized environments. Never paste real credentials or personal data into a learning exercise. Expected evidence should be reproducible and documented; do not interpret a single scanner or alert as a complete assessment.

## Workbook practicals

### Practical A — Map the control boundary

- **Level / time:** Beginner, 35 minutes.
- **Objective:** identify assets, actors, trust boundaries and evidence sources for devsecops, tabletop, identity audit, ai threat model and risk assessment.
- **Environment:** paper, diagramming tool or isolated local lab; no third-party targets.
- **Steps:** (1) draw a five-component data or authority flow; (2) mark inputs, identities and protected assets; (3) label one failure mode per boundary; (4) add one preventive and one detective control; (5) name evidence that would demonstrate operation.
- **Expected result:** a one-page diagram and a short residual-risk note. Check that every control has an owner and observable evidence.
- **Reflection:** which assumption is least supported? What would invalidate the evidence?
- **Cleanup:** delete synthetic data and close the local lab.

### Practical B — Review a fictional control record

- **Level / time:** Intermediate, 50 minutes.
- **Objective:** assess whether a proposed control for devsecops, tabletop, identity audit, ai threat model and risk assessment addresses a stated risk.
- **Scenario:** a fictional service has a control statement but no owner, review date or sample event.
- **Steps:** (1) write the asset and impact; (2) identify the missing policy decision; (3) propose a least-privilege change; (4) specify a synthetic log field and alert condition; (5) write containment and recovery steps; (6) list false positives and limitations.
- **Expected result:** a review note with evidence requirements and a prioritized corrective action. Do not connect to a production service.
- **Questions:** what could the control miss? How would you measure whether risk decreased?
- **Cleanup:** retain only fictional artifacts in the course portfolio.

## Common mistakes

- Memorizing a product name instead of understanding the decision it makes.
- Treating policy configuration as proof of effective operation.
- Relying on one preventive control without detection or recovery.
- Overstating confidence when evidence is incomplete.
- Using a lab exercise against a system without explicit written authorization.

## Check your understanding

1. What asset and security property are in scope?
2. What is the normal decision or data flow?
3. Which trust boundary matters most, and why?
4. Name one preventive, detective and recovery control.
5. What evidence would change your conclusion?

## References

## Source and further reading

Use primary sources and check the current version before making operational decisions. Links below are maintained as starting points; this generated course does not claim live verification of every linked page.

- [NIST Cybersecurity Framework](https://www.nist.gov/cyberframework) and [NIST CSRC publications](https://csrc.nist.gov/publications)
- [MITRE ATT&CK](https://attack.mitre.org/) and [MITRE D3FEND](https://d3fend.mitre.org/)
- [CISA guidance and alerts](https://www.cisa.gov/news-events/cybersecurity-advisories) and [KEV catalog](https://www.cisa.gov/known-exploited-vulnerabilities-catalog)
- [CIS Critical Security Controls](https://www.cisecurity.org/controls)
- [OWASP Top 10](https://owasp.org/www-project-top-ten/), [ASVS](https://owasp.org/www-project-application-security-verification-standard/), and [API Security](https://owasp.org/www-project-api-security/)
- [CVE Program](https://www.cve.org/), [NVD](https://nvd.nist.gov/), [CWE](https://cwe.mitre.org/)
- [CERT-In](https://www.cert-in.org.in/), [MeitY](https://www.meity.gov.in/), [National Cyber Crime Reporting Portal](https://cybercrime.gov.in/)
- Official vendor documentation linked in the relevant tool and platform sections.

**Verification note:** current framework editions, laws, advisories, product names, certification objectives, lab availability and prices change. Verify with the issuing authority before relying on them. Last course link review date: 10 December 2026 (link discovery is not equivalent to content verification).


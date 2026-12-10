# CIA triad, authenticity, accountability and privacy

## Security objectives in context

Confidentiality means information is available only to authorized parties. Integrity means it remains accurate and complete, and changes are authorized. Availability means an authorized user can access a service when needed. Authenticity asks whether an identity, message or artifact is what it claims to be. Accountability makes actions attributable through reliable identities and records; non-repudiation is a stronger property supported by evidence and legal context, not simply “having a log.” Privacy concerns appropriate collection, use, retention and sharing of information.

These goals can conflict. A highly available system may need redundant copies, increasing confidentiality and deletion challenges. Detailed logging can improve accountability but collect sensitive personal data. Security engineering states the desired property and trade-off explicitly.

## Worked example

A clinic portal stores appointment data. Confidentiality requires limiting who can see a patient’s records; integrity requires verified updates; availability requires recovery from outages; authenticity verifies patient and clinician identity; accountability records access; privacy limits collection and retention. A backup helps availability but must be encrypted and access-controlled.

## Risk chain

```mermaid
flowchart LR
  A[Asset: appointment data] --> T[Threat: unauthorized disclosure]
  T --> V[Weakness: broad shared account]
  V --> I[Impact: privacy harm and loss of trust]
  C[Unique identity, least privilege, audit] --> V
```

Controls need owners and evidence. An access policy is preventive; an access log is detective; a response procedure and tested restoration are corrective/recovery measures.

## Practical reasoning

Classify the asset, identify likely failures, estimate business impact and uncertainty, then select controls. Risk is not a universal arithmetic formula; organizations use different scales. Avoid false precision. Review the control’s coverage, operational cost, failure modes and residual risk.

## Revision

For a payroll system, name one confidentiality, integrity, availability, authenticity, accountability and privacy requirement. Give one control and one evidence source for each.

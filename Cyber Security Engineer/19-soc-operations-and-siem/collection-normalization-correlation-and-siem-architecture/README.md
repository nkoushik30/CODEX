# SIEM collection, normalization and correlation

A SIEM commonly receives events from endpoints, identity systems, network devices, cloud audit services and applications. Collectors transport records; parsers map fields to a common schema; enrichment adds context such as asset ownership; storage supports queries and retention; rules or analytics identify patterns; analysts triage and escalate. Collection reliability, clock synchronization and source coverage determine whether a query can answer a question.

```mermaid
flowchart LR
  S[Identity / endpoint / network / cloud sources] --> C[Collectors]
  C --> N[Parse and normalize]
  N --> E[Enrich and correlate]
  E --> A[Alert queue]
  A --> T[Analyst triage]
  T --> R[Response and feedback]
```

Correlation joins events across time and identity, such as repeated authentication failures followed by a successful login from a new device. It produces an investigation lead, not proof. A useful detection has an owner, rationale, required data, query, severity, false-positive notes, response instructions and a review date.

## Operational limits

Missing logs, parsing drift, retention limits, poor timestamps, alert fatigue and excessive data collection can undermine monitoring. Protect the SIEM itself with role separation, encryption, audit logging and resilient ingestion. Measure data-source coverage and investigation outcomes rather than raw alert volume alone.

## Analyst workflow

Validate alert context; identify user, host, time range and source; gather surrounding events; compare baseline and threat hypotheses; document evidence and uncertainty; escalate according to playbook; preserve records; and feed confirmed outcomes back into detection tuning.

## Exercise

Using synthetic sign-in records, propose a detection for repeated failures followed by success. State required fields, a threshold rationale, benign explanations, triage questions and containment decision points.

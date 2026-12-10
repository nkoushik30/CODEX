# Chapter 29 — Advanced Cybersecurity Domains

## Introduction

Apply safety-oriented security methods to infrastructure and specialized systems. This chapter develops transferable reasoning for security engineering: understand normal operation, identify trust and failure boundaries, gather evidence, select proportionate controls and communicate residual risk. Work only in environments you own or have written authorization to assess.

## Learning objectives

By the end, you can explain core mechanisms, identify meaningful failure modes, interpret relevant evidence, propose layered prevention/detection/response controls, and present a bounded recommendation with assumptions.

## Prerequisites

Basic computer literacy and curiosity. Review [Chapter 01](../01-cybersecurity-fundamentals/README.md) for risk language and [Chapter 02](../02-computer-networking/README.md) for network concepts where relevant.

## Topic index

1. [OT, ICS, SCADA, PLC and critical infrastructure](ot-ics-scada-plc-and-critical-infrastructure/README.md)
2. [IoT, embedded systems, firmware and secure boot](iot-embedded-systems-firmware-and-secure-boot/README.md)
3. [Automotive security, CAN, ISO/SAE 21434 and safety](automotive-security-can-iso-sae-21434-and-safety/README.md)
4. [Email, SPF, DKIM, DMARC, routing and DNS protection](email-spf-dkim-dmarc-routing-and-dns-protection/README.md)
5. [Honeypots, deception, resilience and privacy-enhancing technology](honeypots-deception-resilience-and-privacy-enhancing-technology/README.md)

## Chapter workbook

Use the sequence **theory → diagram → worked example → security analysis → practical → revision**. For each topic, keep a notebook with: asset and owner; normal flow; trust boundaries; security properties; failure modes; available evidence; control owner; response path; and remaining uncertainty. Treat each diagram and report as a draft until a peer can reproduce the reasoning.

### Professional workflow

1. Define scope, authority, business purpose and safety constraints.
2. Draw the expected architecture or decision flow before analyzing abnormal events.
3. Map each control to a risk and evidence source.
4. Prioritize by impact, exposure, likelihood, exploit evidence and recovery capacity.
5. Record assumptions, confidence, limitations and next actions.

## Chapter scenarios

### Scenario 1: OT, ICS, SCADA, PLC and critical infrastructure

**Background:** A fictional organization discovers an unexplained change involving ot, ics, scada, plc and critical infrastructure.

**Evidence:** a dated change record, an incomplete event log, an asset owner statement and a business impact estimate. No evidence establishes malicious activity.

**Tasks:** define scope; identify missing facts; describe likely failure paths; rank business risk; recommend one preventive, detective and recovery action; state what must be preserved; and prepare a short executive update.

**Hints:** separate observation from inference; verify timestamps and identities; use least privilege; preserve the original evidence; document uncertainty.

**Model approach:** first establish asset ownership and impact, then correlate evidence from independent sources. Contain only under an authorized change or incident process. Address the root cause and test the control using synthetic or approved evidence. Deliver a timeline, risk rationale, control plan and residual-risk statement.

### Scenario 2: IoT, embedded systems, firmware and secure boot

**Background:** A fictional organization discovers an unexplained change involving iot, embedded systems, firmware and secure boot.

**Evidence:** a dated change record, an incomplete event log, an asset owner statement and a business impact estimate. No evidence establishes malicious activity.

**Tasks:** define scope; identify missing facts; describe likely failure paths; rank business risk; recommend one preventive, detective and recovery action; state what must be preserved; and prepare a short executive update.

**Hints:** separate observation from inference; verify timestamps and identities; use least privilege; preserve the original evidence; document uncertainty.

**Model approach:** first establish asset ownership and impact, then correlate evidence from independent sources. Contain only under an authorized change or incident process. Address the root cause and test the control using synthetic or approved evidence. Deliver a timeline, risk rationale, control plan and residual-risk statement.

### Scenario 3: Automotive security, CAN, ISO/SAE 21434 and safety

**Background:** A fictional organization discovers an unexplained change involving automotive security, can, iso/sae 21434 and safety.

**Evidence:** a dated change record, an incomplete event log, an asset owner statement and a business impact estimate. No evidence establishes malicious activity.

**Tasks:** define scope; identify missing facts; describe likely failure paths; rank business risk; recommend one preventive, detective and recovery action; state what must be preserved; and prepare a short executive update.

**Hints:** separate observation from inference; verify timestamps and identities; use least privilege; preserve the original evidence; document uncertainty.

**Model approach:** first establish asset ownership and impact, then correlate evidence from independent sources. Contain only under an authorized change or incident process. Address the root cause and test the control using synthetic or approved evidence. Deliver a timeline, risk rationale, control plan and residual-risk statement.

### Scenario 4: Email, SPF, DKIM, DMARC, routing and DNS protection

**Background:** A fictional organization discovers an unexplained change involving email, spf, dkim, dmarc, routing and dns protection.

**Evidence:** a dated change record, an incomplete event log, an asset owner statement and a business impact estimate. No evidence establishes malicious activity.

**Tasks:** define scope; identify missing facts; describe likely failure paths; rank business risk; recommend one preventive, detective and recovery action; state what must be preserved; and prepare a short executive update.

**Hints:** separate observation from inference; verify timestamps and identities; use least privilege; preserve the original evidence; document uncertainty.

**Model approach:** first establish asset ownership and impact, then correlate evidence from independent sources. Contain only under an authorized change or incident process. Address the root cause and test the control using synthetic or approved evidence. Deliver a timeline, risk rationale, control plan and residual-risk statement.

### Scenario 5: Honeypots, deception, resilience and privacy-enhancing technology

**Background:** A fictional organization discovers an unexplained change involving honeypots, deception, resilience and privacy-enhancing technology.

**Evidence:** a dated change record, an incomplete event log, an asset owner statement and a business impact estimate. No evidence establishes malicious activity.

**Tasks:** define scope; identify missing facts; describe likely failure paths; rank business risk; recommend one preventive, detective and recovery action; state what must be preserved; and prepare a short executive update.

**Hints:** separate observation from inference; verify timestamps and identities; use least privilege; preserve the original evidence; document uncertainty.

**Model approach:** first establish asset ownership and impact, then correlate evidence from independent sources. Contain only under an authorized change or incident process. Address the root cause and test the control using synthetic or approved evidence. Deliver a timeline, risk rationale, control plan and residual-risk statement.


## Summary

Security decisions are strongest when they start from the business asset and normal system behavior. A single alert or configuration snapshot rarely settles a question. Combine preventive controls with useful telemetry, incident ownership and recovery capability; document uncertainty and validate remediation.

## Recommended resources

Use the official links in each topic notebook and [REFERENCES.md](../REFERENCES.md). For hands-on work, use isolated local systems and explicitly authorized learning platforms.

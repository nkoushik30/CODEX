# Snowflake customer account campaign

**Incident date:** 2024. Dates and disclosure timelines are not interchangeable.

## Summary

Multiple organizations using Snowflake reported data theft through customer account access.

## Background and affected systems

Multiple organizations using Snowflake reported data theft through customer account access. Public reporting should be read in context; exact system scope and downstream consequences vary by source.

## Weakness and conceptual mechanism

Mandiant reported stolen credentials and lack of MFA on affected accounts as factors in investigated cases; do not generalize to every customer. This handbook deliberately omits operational reproduction instructions. A case study is not evidence that the same weakness exists in another organization.

## Timeline and impact

Use the primary source below for documented dates and scope. Known financial or personal-data impacts are not repeated unless that source makes them clear. The public record may be incomplete or revised.

## Response and remediation

**Documented response:** consult the cited primary report or official advisory for actions the affected organization or authority reported.

**Additional engineering recommendations:** maintain an asset inventory; reduce standing privilege; patch exposed services; segment critical functions; preserve centralized audit records; rehearse recovery; and measure control operation. These are course recommendations, not claims about actions taken in this incident.

## Lessons

- Build layered controls around important assets and trust boundaries.
- Preserve evidence and distinguish confirmed observations from attribution or inference.
- Include recovery and business continuity in security architecture.
- Communicate scope and uncertainty clearly and update conclusions when new evidence appears.

## Safe learning exercise

Create a fictional timeline with three confirmed facts, two open questions and one proposed control. Peer-review the confidence labels. Do not reproduce the incident or interact with affected systems.

## Primary reference

Mandiant report: https://cloud.google.com/blog/topics/threat-intelligence/unc2465-snowflake-data-theft

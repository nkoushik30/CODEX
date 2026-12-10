# Capital One breach

**Incident date:** 2019. Dates and disclosure timelines are not interchangeable.

## Summary

US customer data from Capital One was accessed through a cloud-hosted environment.

## Background and affected systems

US customer data from Capital One was accessed through a cloud-hosted environment. Public reporting should be read in context; exact system scope and downstream consequences vary by source.

## Weakness and conceptual mechanism

DOJ described a former cloud service provider employee exploiting a misconfigured firewall; company disclosures and legal records are primary references. This handbook deliberately omits operational reproduction instructions. A case study is not evidence that the same weakness exists in another organization.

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

DOJ release: https://www.justice.gov/usao-wdwa/pr/seattle-tech-worker-arrested-data-theft-capital-one

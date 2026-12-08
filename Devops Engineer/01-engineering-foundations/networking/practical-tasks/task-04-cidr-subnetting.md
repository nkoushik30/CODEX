# Independent task 04 — CIDR allocation and route review

## Scenario

Plan private address ranges for development, staging and production plus a future office VPN. The networks may later connect through transit routing. Prevent overlap, leave expansion room and identify which ranges fit a requested subnet size.

## Requirements

- Allocate a documented parent range and non-overlapping subnets.
- Calculate address counts from prefix lengths.
- Show network start/end and explain usable-host caveats.
- Identify the longest-prefix route for a sample destination with overlapping route entries.
- Explain how platform-specific reservations affect deployable host count.
- Include a change/rollback plan and validation commands for a lab environment.

## Deliverables

Provide an address table, calculation notes, route-selection example, assumptions and constraints. Do not copy the fictional ranges into an actual VPC or office network without ownership review.

## Acceptance criteria

No overlap exists among planned networks or stated existing ranges; all calculations are correct; future expansion is explicit; the learner distinguishes raw addresses from platform-usable addresses and distinguishes route choice from firewall permission.

Hints: for IPv4, a `/n` prefix leaves `32-n` host bits; longest-prefix match chooses the most specific matching route. Consult the platform's current reservation rules.

Review [solution notes](../solutions/task-04-cidr-subnetting.md) after attempting.

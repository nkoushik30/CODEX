# Networking foundations scenario solutions

Compare with the [scenario briefs](../scenarios.md).

## NET-01

Choose distinct private prefixes and show longest-prefix routes. Permit only the required app-to-database protocol port and test denied unrelated traffic.

## NET-02

The /24 is more specific than /16. Inspect route table and interface and test the selected next hop in a scoped synthetic path.

## NET-03

Private addressing/NAT don't provide authentication or authorization. Define route, ingress/egress filter, identity and allowed application flows explicitly.

## NET-04

Check link/interface and neighbor, route and gateway, security rules, NAT state, destination listener and transport tuple. Use scoped connection tests and metadata.

## NET-05

Choose dual-stack or an explicitly operated proxy/translator. Update address allocation, routes, filters and endpoint discovery; test each family independently and cross-family boundary.

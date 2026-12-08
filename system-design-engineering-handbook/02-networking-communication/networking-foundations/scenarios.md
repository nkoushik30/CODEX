# Networking foundations practical scenarios

Attempt the five independent cases before reading [reference solutions](solutions/scenarios.md).

## NET-01

A booking service needs app and database networks with restricted ingress. Allocate non-overlapping synthetic private prefixes, a gateway and explicit permitted ports.

## NET-02

A client reaches 10.24.9.4 through the /16 but traffic to 10.24.8.4 takes another path. Explain and verify route choice.

## NET-03

An operator says private addressing and NAT prove the database is secure. Review the claim and produce an actual boundary diagram.

## NET-04

A service resolves a neighbor but TCP connections fail. Create an evidence sequence that identifies the failing boundary without packet payload exposure.

## NET-05

A service adds IPv6 support while the data network is IPv4 only. Design a transition path and identify explicit translation or dual-stack requirements.

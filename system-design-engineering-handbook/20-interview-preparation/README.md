# System design interviews and evidence

Start by restating the user value and asking about workload and invariants. For a 45-minute HLD interview, use about 5 minutes for requirements, 5 for estimates and interface, 10 for baseline design, 15 for one bottleneck and failure, and 10 for verification and discussion. Adjust when the interviewer steers. Make numbers simple and check units. Labels like exactly-once, global order and high availability require scope and protocol. State what happens on timeout, stale replica or uneven traffic before adding components.

In an LLD interview, write scenarios and transitions first. Choose value types and ports, then implement a core operation and edge tests. In an HLD interview, explain data authority, consistency, API, scaling, security and operational evidence. In a distributed question, use a timeline and explicit participants. Describe which work commits, where the acknowledgment happens and what a retry observes. Practice answering in two layers: a one-sentence conclusion and a worked example.

## Interview and revision

A strong answer distinguishes raw send rate from fanout load, plans an observable retry and makes a falsifiable design choice. Score yourself against those concrete behaviors.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [OpenTelemetry signal overview](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/overview.md)
- [Kafka 3.9.1 consumer API](https://raw.githubusercontent.com/apache/kafka/3.9.1/clients/src/main/java/org/apache/kafka/clients/consumer/KafkaConsumer.java)

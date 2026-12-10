# References

Primary sources are linked from the [module guide](README.md) and [repository source index](../../RESOURCES.md). Check current platform/version guidance before applying commands to a real host.

## Port and network-path review — 2026-12-10

- [IANA service names and ports](https://www.iana.org/assignments/service-names-port-numbers/service-names-port-numbers.xhtml) and [RFC6335](https://www.rfc-editor.org/rfc/rfc6335) distinguish allocation categories from deployment choices.
- [Docker publishing](https://docs.docker.com/engine/network/port-publishing/), [Kubernetes ports](https://kubernetes.io/docs/reference/networking/ports-and-protocols/), [AWS NACLs](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-network-acls.html).
- [Linux IP sysctls](https://docs.kernel.org/networking/ip-sysctl.html), [RFC4861 IPv6 neighbors](https://www.rfc-editor.org/rfc/rfc4861), [RFC9000 QUIC](https://www.rfc-editor.org/rfc/rfc9000) provide further primary references.

Five live source requests were attempted and returned proxy tunnel403; [request receipts](research/network-reference-checks.json) record URLs/date/errors. Other links are reading references, not additional claimed fetches. No fresh external verification or lab pass is claimed.

# Technology versions

| Component | Opening package baseline |
|---|---|
| Java | Full JDK 21, validated on Debian OpenJDK 21.0.13+9 with `--release 21`. Use a current maintenance release from your supported distribution. |
| Build and tests | Standard Java compiler and Bash, with no external Java dependencies. |
| PostgreSQL | Version 17 upstream source consulted for an illustrated transaction alternative. The repository has no active PostgreSQL implementation yet. |
| Mermaid | Markdown fenced context, flow, class and sequence diagrams. Rendering depends on the reader's renderer. |

Spring Boot, Redis, Kafka, Docker and AWS dependency versions will be selected and verified with their implementations. The introductory store is local, so these dependencies would add setup without exercising the cross-process guarantees in the chapter's alternative design. See the [source notes](01-system-design-fundamentals/introduction-to-system-design/references.md) for references and access limitations.

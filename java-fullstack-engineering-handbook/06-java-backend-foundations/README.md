# HTTP, JDBC, Maven and server foundations

HTTP messages have method, target, headers, body and status. Separate request decoding, application decisions and data access for clear tests. A Servlet container dispatches matching requests on managed threads. Servlet instances may serve multiple calls concurrently, so instance fields should hold safe shared dependencies rather than per-request mutable data. JSP is server-side templating with important legacy usage. In one HTTP app, choose one rendering strategy and document which content is escaped by the framework.

JDBC work opens or borrows a connection, prepares parameterized SQL, binds values, executes and closes resources. SQL parameters bind values, while dynamic identifiers need an allowlist. Use try-with-resources and roll back all parts of a failed unit of work. Connection pools provide bounded reusable sessions. Maven defines a lifecycle and resolves dependencies using a project model and dependency management. Gradle uses task graphs and supports dependency locking and toolchains. Either tool must produce a reproducible target, pinned plugin versions and a clear verification command.

## Interview and revision

Explain the difference between `mvn test`, `mvn package` and a Gradle task graph, and distinguish a request connection from a database connection.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [HTTP Semantics specification source](https://raw.githubusercontent.com/httpwg/http-core/main/rfc9110.xml)
- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [Spring Boot Maven release metadata](https://repo.maven.apache.org/maven2/org/springframework/boot/spring-boot-starter-parent/maven-metadata.xml)

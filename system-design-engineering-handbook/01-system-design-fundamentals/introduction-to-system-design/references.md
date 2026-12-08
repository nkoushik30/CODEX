# Research and verification notes

Verified or attempted on 2026-12-08. The diagrams and inventory workload are hypothetical. Research supports the mechanisms and decision practices used to explain them.

| Topic | Source inspected | What it supports |
|---|---|---|
| Architecture decision records | [MADR upstream template](https://github.com/adr/madr/blob/develop/template/adr-template.md) | Document context, decision drivers, options, outcome, consequences and confirmation. |
| Request retry semantics | [HTTP Working Group specification source, Idempotent Methods](https://github.com/httpwg/http-core/blob/main/rfc9110.xml) | Intended idempotent effects, response behavior and caution around retries. The application replay key in this module is a design choice. |
| Java locking | [OpenJDK 21 update branch Lock.java](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/concurrent/locks/Lock.java) | Documents memory synchronization in relation to built-in monitors. Local tests check the adapter's actual state transitions. |
| Java collection interface | [OpenJDK 21 Map.java](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/Map.java) | `Map.copyOf` behavior and null handling used by the implementation. |
| Storage transaction behavior | [PostgreSQL 17 concurrency chapter source](https://github.com/postgres/postgres/blob/REL_17_STABLE/doc/src/sgml/mvcc.sgml), [constraints chapter source](https://github.com/postgres/postgres/blob/REL_17_STABLE/doc/src/sgml/ddl.sgml) | Read Committed snapshots, row concurrency and constraints. The alternative is an architectural sketch with no executed SQL. |
| JDK distribution | [Amazon Corretto 21 upstream information](https://github.com/corretto/corretto-21/blob/develop/README.md) | Java 21 distribution option for learners. Local validation used Debian OpenJDK rather than Corretto. |

The direct RFC Editor URL, C4 Model website, Google SRE books, AWS Well-Architected pages and Little's original publication returned HTTP tunnel 403. The HTTP working source and PostgreSQL version branch were available via GitHub. Little's Law is used as a standard analytical relationship with its stable-window assumptions and an independently checked calculation. The bibliographic record remains further reading. [RFC 9110](https://www.rfc-editor.org/rfc/rfc9110.html) · [Little, 1961](https://doi.org/10.1287/opre.9.3.383)

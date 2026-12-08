# Java runtime engineering scenarios

Use JDK 21, a local shell and a scratch directory. No external services are needed. Write a reproduction, diagnosis, repair and verification record for each scenario. Review [the solutions](../solutions/scenarios.md) after attempting the work.

## SC-01 · feature implementation: inventory export launch contract

Pine Retail distributes its nightly export as a directory of class files. Schedulers launch it from different working directories and use inconsistent classpaths. Build a small Java CLI accepting an optional location label and package it as one runnable JAR. A missing argument should produce `inventory=all`, and `North Hub` must produce `inventory=North Hub` exactly once. Reject extra arguments with a clear usage line on standard error and a nonzero exit. The tool is local, has no dependencies and must work without access to source files. Provide the entry class, packaging commands and a smoke test that invokes the same artifact from two directories including one containing spaces. Measure success by status and exact output. Remove the scratch copies after validation.

## SC-02 · refactoring: stop retaining every report

Blue Ledger's single threaded reconciliation job stores every 4 KiB generated report in a list to compute a final running checksum. Under a small worker heap, the job slows and can fail. Replace storage with constant extra memory while preserving the checksum, including the empty input case. Use a synthetic fixture where each report's first byte is `i & 63`, and keep only the bytes needed by the checksum. Compare output from old and new versions for `n=0` and `n=70`, then exercise `n=40000` with a 32 MiB heap. Do not interpret pause counts as guaranteed across JVM installations. Provide the code, a proof of equivalence for the fixture and any logs taken locally. Remove diagnostic artifacts after analysis.

## SC-03 · production debugging: incompatible class version at startup

Cedar Services compiles on JDK 21 and runs on a Java 17 image. A weekly CLI suddenly fails startup after its compile step stopped passing `--release 17`. The artifact must stay compatible with the old runtime during the rollout. Reproduce both class headers, record the rejection of 65.0 with `ReleaseGate`, fix the build target and run the fixed JAR on Java 17 if it is installed. A pass from a Java 21 JVM with a header gate verifies only the header and smoke behavior on Java 21. Identify which artifact must roll back and which job should enforce the release contract. Keep the class directories separate. Delete the local staging files after the incident note is written.

## SC-04 · security and reliability: safe runtime inventory output

Maple Billing prints every Java system property into startup logs. Ports and heap are useful, but an unreviewed property can include sensitive values. Design a Java diagnostic that prints only runtime feature, VM name and maximum heap bytes, using a fixed allowlist and sanitizing line separators in values before logging. Add a local test that supplies `-Dhandbook.syntheticSecret=fixture-only` and rejects either the key or value appearing in output. Add a test with an artificial newline in the sanitizer input. Do not use real secrets. Deliver the Java source and a shell test. The diagnostic should do one bounded pass over short metadata and produce three stable fields. Clean the fixture outputs from the scratch directory.

## SC-05 · enterprise design: isolate plugin implementations and keep the contract shared

Tern Finance needs two versions of a report renderer in one JVM. Build a local experiment with one parent loaded `Renderer` interface and two plugin directories, each containing a class with the same binary name `plugins.LocalRenderer`. Each implementation returns a different stable label. Use separate `URLClassLoader` instances, omit plugin directories from the host classpath, and close the loaders. Assert that the implementation types differ, both cast to the parent interface, and their outputs are `old` and `candidate`. Provide a design note about how an artifact would be validated before being loaded and how service operators would roll back. The fixture must remain entirely local and use code you wrote. Delete both compiled plugin directories when the exercise ends.

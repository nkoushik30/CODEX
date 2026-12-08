# Maven assessment

Answer each question briefly with assumptions and a failure case. Review the separate [answer key](solutions/assessment.md).

1. What is Maven’s default lifecycle?
2. What does dependency scope affect?
3. How does Maven select conflicting transitive versions?
4. Why pin plugin versions?
5. What is the effective POM useful for?
6. Why can Maven profiles reduce reproducibility?
7. What does the Maven Wrapper provide?
8. Where should repository credentials live?
9. What is the difference between package and install?
10. Why avoid version ranges in release dependencies?
11. What should an SBOM describe?
12. Why use compiler release rather than relying on local defaults?
13. How do you place integration tests?
14. What is SNAPSHOT?
15. When is a dependency exclusion appropriate?
16. How should dependency convergence be handled?
17. What makes a build reproducible?
18. What is a BOM?
19. Why not cache all of ~/.m2 across unrelated projects?
20. What does mvn verify do?
21. What is the reactor?
22. Why avoid committing generated target output?
23. How should release publication work?
24. What information helps diagnose a machine-specific build?
25. What does the included JAR smoke test establish?
26. Give a concrete implementation outline for: Pin the Maven Wrapper distribution and test clean-checkout execution.
27. Give a concrete implementation outline for: Map compile, test, package, verify and install to lifecycle effects.
28. Give a concrete implementation outline for: Inspect a dependency tree with two versions of a library.
29. Give a concrete implementation outline for: Separate unit tests from integration tests in the lifecycle.
30. Give a concrete implementation outline for: Make compiler output independent of an agent machine JDK default.

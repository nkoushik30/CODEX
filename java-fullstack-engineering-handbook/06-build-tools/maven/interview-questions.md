# Maven interview questions and answers

1. **Question:** What is Maven’s default lifecycle?
   **Answer:** Phases are ordered; invoking a later phase runs preceding phases in that lifecycle, with plugin goals bound to phases.

2. **Question:** What does dependency scope affect?
   **Answer:** It affects compile/test/runtime classpaths and transitivity; verify the packaged application contains exactly its runtime needs.

3. **Question:** How does Maven select conflicting transitive versions?
   **Answer:** Nearest definition generally wins; dependencyManagement can manage versions, but compatibility still needs tests.

4. **Question:** Why pin plugin versions?
   **Answer:** Lifecycle behavior must not change silently when Maven or plugin defaults change.

5. **Question:** What is the effective POM useful for?
   **Answer:** It reveals inherited, profile-activated and plugin configuration after Maven combines project and parent settings.

6. **Question:** Why can Maven profiles reduce reproducibility?
   **Answer:** Implicit activation changes effective configuration based on machine/JDK/property state; make intended activation explicit.

7. **Question:** What does the Maven Wrapper provide?
   **Answer:** A project-controlled Maven distribution selection so contributors and CI use a consistent Maven version.

8. **Question:** Where should repository credentials live?
   **Answer:** In managed user/CI settings or secret injection, with rotation and least privilege; never committed in project XML.

9. **Question:** What is the difference between package and install?
   **Answer:** Package creates the project artifact; install also places it into the local Maven repository for dependent local builds.

10. **Question:** Why avoid version ranges in release dependencies?
   **Answer:** Resolution can vary with repository state/time; fixed versions make the dependency graph repeatable.

11. **Question:** What should an SBOM describe?
   **Answer:** The components and versions present in the built artifact, tied to build identity/provenance.

12. **Question:** Why use compiler release rather than relying on local defaults?
   **Answer:** It pins language/API target compatibility and prevents accidental compilation against newer platform APIs.

13. **Question:** How do you place integration tests?
   **Answer:** Bind them to an explicit later lifecycle phase and control external service setup, isolation and cleanup.

14. **Question:** What is SNAPSHOT?
   **Answer:** A mutable development coordinate whose resolved bytes may change; avoid it in immutable releases.

15. **Question:** When is a dependency exclusion appropriate?
   **Answer:** When a specific transitive edge is undesired and a tested replacement or absence is intentional.

16. **Question:** How should dependency convergence be handled?
   **Answer:** Inspect the graph, choose compatible versions deliberately and validate runtime behavior; do not silence conflicts mechanically.

17. **Question:** What makes a build reproducible?
   **Answer:** Pinned toolchain/plugins/dependencies, controlled repositories/settings, stable generated inputs and verified output.

18. **Question:** What is a BOM?
   **Answer:** A POM that centralizes a compatible set of dependency versions, imported through dependencyManagement.

19. **Question:** Why not cache all of ~/.m2 across unrelated projects?
   **Answer:** Stale or corrupted artifacts and hidden repository state can mask missing declarations; use scoped, integrity-aware caches.

20. **Question:** What does mvn verify do?
   **Answer:** Runs preceding lifecycle phases through verify, allowing additional quality/integration checks before installation/publication.

21. **Question:** What is the reactor?
   **Answer:** Maven’s multi-module build ordering and execution over modules in a project, respecting declared dependencies.

22. **Question:** Why avoid committing generated target output?
   **Answer:** It is reproducible build output, can become stale and obscures source review; archive artifacts in CI instead.

23. **Question:** How should release publication work?
   **Answer:** Build once from controlled source, sign/attest as policy requires, then promote the exact immutable artifact.

24. **Question:** What information helps diagnose a machine-specific build?
   **Answer:** Maven/JDK versions, wrapper, effective POM, active profiles, settings/mirror, dependency tree and repository provenance.

25. **Question:** What does the included JAR smoke test establish?
   **Answer:** It establishes local packaging/manifest execution for this fixture, not dependency supply-chain or external repository behavior.

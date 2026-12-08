# Maven assessment answer key

1. **Expected answer:** Phases are ordered; invoking a later phase runs preceding phases in that lifecycle, with plugin goals bound to phases.
2. **Expected answer:** It affects compile/test/runtime classpaths and transitivity; verify the packaged application contains exactly its runtime needs.
3. **Expected answer:** Nearest definition generally wins; dependencyManagement can manage versions, but compatibility still needs tests.
4. **Expected answer:** Lifecycle behavior must not change silently when Maven or plugin defaults change.
5. **Expected answer:** It reveals inherited, profile-activated and plugin configuration after Maven combines project and parent settings.
6. **Expected answer:** Implicit activation changes effective configuration based on machine/JDK/property state; make intended activation explicit.
7. **Expected answer:** A project-controlled Maven distribution selection so contributors and CI use a consistent Maven version.
8. **Expected answer:** In managed user/CI settings or secret injection, with rotation and least privilege; never committed in project XML.
9. **Expected answer:** Package creates the project artifact; install also places it into the local Maven repository for dependent local builds.
10. **Expected answer:** Resolution can vary with repository state/time; fixed versions make the dependency graph repeatable.
11. **Expected answer:** The components and versions present in the built artifact, tied to build identity/provenance.
12. **Expected answer:** It pins language/API target compatibility and prevents accidental compilation against newer platform APIs.
13. **Expected answer:** Bind them to an explicit later lifecycle phase and control external service setup, isolation and cleanup.
14. **Expected answer:** A mutable development coordinate whose resolved bytes may change; avoid it in immutable releases.
15. **Expected answer:** When a specific transitive edge is undesired and a tested replacement or absence is intentional.
16. **Expected answer:** Inspect the graph, choose compatible versions deliberately and validate runtime behavior; do not silence conflicts mechanically.
17. **Expected answer:** Pinned toolchain/plugins/dependencies, controlled repositories/settings, stable generated inputs and verified output.
18. **Expected answer:** A POM that centralizes a compatible set of dependency versions, imported through dependencyManagement.
19. **Expected answer:** Stale or corrupted artifacts and hidden repository state can mask missing declarations; use scoped, integrity-aware caches.
20. **Expected answer:** Runs preceding lifecycle phases through verify, allowing additional quality/integration checks before installation/publication.
21. **Expected answer:** Maven’s multi-module build ordering and execution over modules in a project, respecting declared dependencies.
22. **Expected answer:** It is reproducible build output, can become stale and obscures source review; archive artifacts in CI instead.
23. **Expected answer:** Build once from controlled source, sign/attest as policy requires, then promote the exact immutable artifact.
24. **Expected answer:** Maven/JDK versions, wrapper, effective POM, active profiles, settings/mirror, dependency tree and repository provenance.
25. **Expected answer:** It establishes local packaging/manifest execution for this fixture, not dependency supply-chain or external repository behavior.
26. **Expected answer:** Commit wrapper scripts/properties with a verified distribution checksum; run it from a clean checkout on the pinned JDK and record the artifact hash.
27. **Expected answer:** Document each phase and invoke a later phase in CI; verify that tests and quality checks run before packaging and that install only writes to the local repository.
28. **Expected answer:** Use dependency:tree and effective POM; understand nearest-definition mediation, then choose a tested compatible version or exclusion and rerun integration checks.
29. **Expected answer:** Bind fast isolated tests to test and service/database integration checks to a later verify phase; make prerequisites and cleanup deterministic.
30. **Expected answer:** Pin Maven/compiler plugin and set release explicitly; execute on the intended JDK in a clean CI image.

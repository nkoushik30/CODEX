# Repeatable validation

From the repository root:

```bash
bash DSA/scripts/verify.sh
python3 DSA/scripts/audit.py
python3 DSA/scripts/build_problem_views.py
python3 DSA/scripts/build_alternate_schedules.py
python3 DSA/scripts/update_coverage_matrix.py
```

`verify.sh` compiles uniquely named examples/checks together and judge wrappers in isolated folders in a temporary directory, executes all example mains and discovered tests/*Checks.java suites, then checks relative links and curriculum metadata. It probes `--release 17` first. If the runtime is stripped of release signatures it reports a fallback to Java 17 source/bytecode targeting against the installed JDK APIs. That fallback does **not** certify Java 17 platform API compatibility.

`audit.py` checks the 00–26 chapter sequence, 677 distinct topic IDs, existing lesson/solution paths, unique problem IDs, declared difficulty categories, official-verification receipt requirements, all 120 day headings and Markdown file/heading references. It does not decide whether prose is substantive or an algorithm explanation is correct; those require editorial review and executable checks.

`build_problem_views.py` regenerates the 400-problem index, eight collection views, chapter problem tables and 120-day schedule from the attributed secondary-source metadata pool. It keeps the metadata officially unverified. It rewrites authored curriculum views, so personal progress belongs in `PROGRESS_TRACKER.md` or a personal file, not manually edited generated tables.

## Mermaid syntax

Install parser tools outside the repository, then pass their prefix:

```bash
npm install --prefix /tmp/dsa-mermaid-tools --cache /tmp/dsa-npm-cache --no-audit --no-fund mermaid@11.12.2 jsdom@27.2.0
node DSA/scripts/verify_diagrams.mjs /tmp/dsa-mermaid-tools
```

This parses every authored Mermaid block under DSA, excluding the preserved original brief. It checks syntax using Mermaid 11.12.2, not a screenshot of GitHub's deployed renderer. Keep diagrams within GitHub-supported core graph syntax even when the local parser supports more.

## Explicit Java17 runtime

Set `DSA_JAVA_HOME` to a local Java17 JDK home to select both its compiler and runtime:

```bash
DSA_JAVA_HOME=/path/to/jdk17 bash DSA/scripts/verify.sh
```

The actual Temurin17 release used for the current validation is recorded with its checked archive SHA-256 in [runtime provenance](../research/java17-runtime.json). The runtime binary is not committed. Full `--release 17` compilation and Java17 execution succeeded; older fallback reports are retained as history.

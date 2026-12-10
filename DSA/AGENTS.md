# Latest user override — 2026-12-10

The user explicitly instructed: “no need for testing just generate the hand book; skip testing,” followed by “after generation just push it to github.” Continue generating all remaining content, then push the finished handbook to nkoushik30/CODEX as nkoushik30. Do not run compilers, test suites, interface checks, diagram parsers or structural audits. Existing test files/results may be retained, but do not label new examples as tested. Content/index generation and read-only Git inspection are permitted. This overrides the original brief's execution requirement; it does not waive substantive lessons/examples/proofs/worked traces or preservation of other handbooks.

# DSA Handbook Authoring Rules

- Java examples target Java 17 and must be standalone or have explicit compile instructions.
- Never label LeetCode metadata verified without an actual accessible official-source check and date.
- Keep exercises and complete solutions in separate files.
- Every completed lesson explains assumptions, invariant/correctness, normal and edge dry runs, complexity and failure modes.
- Tests must be executed before recording a pass. Report the exact command and count.
- Do not mark learner tracker items complete.
- Prefer GitHub-supported Mermaid, ASCII or committed local SVG; never imply README JavaScript runs interactively.
- Preserve all non-DSA handbook directories.

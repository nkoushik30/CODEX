# Running a mock interview and scoring evidence

## A — Purpose and contract

A mock simulates clarification, collaboration, reasoning, code and review. Use an interviewer rubric and preserve observations rather than a vague pass/fail feeling.

## B — Why this matters

Score each dimension0–3:0absent,1heavy prompting,2mostly independent,3clear independent reasoning. Dimensions: requirements, baseline/optimization, proof, Java correctness, edge reasoning, complexity and collaboration. Score evidence separately; total is a learning aid, not a company hiring prediction.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Watching a solution is not a mock. Peer assessment has calibration noise, so compare repeated evidence and specific improvements rather than one numerical score.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Normal: candidate solves two-sum then is asked for every matching pair; they identify index-list storage and output cost rather than claiming the same one-index witness map suffices. Second case cache capacity changes to0; candidate states no storage. Boundary: an unsolved problem can still show strong clarification/proof; score code completion honestly.

## G — Approaches and tradeoffs

Use45minutes with a10-minute debrief. Interviewer answers contract questions but does not reveal the approach immediately. Introduce one justified follow-up, such as memory constraint or changed output. Candidate states how the invariant changes.

## H — Complexity / measurement

Rubric total0–21; track trends per dimension across sessions. A score is not an algorithmic performance guarantee.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Score each dimension0–3:0absent,1heavy prompting,2mostly independent,3clear independent reasoning. Dimensions: requirements, baseline/optimization, proof, Java correctness, edge reasoning, complexity and collaboration. Score evidence separately; total is a learning aid, not a company hiring prediction.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Use LC1, LC146 or LC200 as practice prompts, not an official company question set. Metadata/access unverified; Not Started.

## L — Worked response

Approach understanding may earn partial credit, but implementation/edge dimensions lose credit because [3],6 returns an invalid self-pair. Debrief the invariant and require a corrected independent trace.

## M — Exercises

Exercise: score a candidate who states a correct O(n) map approach but inserts before lookup and misses the singleton case. [Separate answers](../SOLUTIONS.md#14-mock-interviews).

## N — Interview checks

Use45minutes with a10-minute debrief. Interviewer answers contract questions but does not reveal the approach immediately. Introduce one justified follow-up, such as memory constraint or changed output. Candidate states how the invariant changes.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../13-timed-practice/README.md) · [Next lesson](../15-mixed-patterns/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

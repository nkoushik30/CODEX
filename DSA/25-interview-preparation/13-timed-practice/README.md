# Timed practice with measurable feedback

## A — Purpose and contract

Practice a full reasoning/code/review cycle under a realistic limit. Record the bottleneck category and next remediation, not only whether the final answer was seen.

## B — Why this matters

A useful timer separates comprehension, approach, coding and review. If most time is lost choosing state, another syntax drill will not fix it. Reattempt after spacing and require an independent invariant explanation before viewing an old solution.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Untimed exploration builds concepts; timed drills measure retrieval and communication. Alternate both instead of turning every new advanced algorithm into a speed task.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Normal first attempt: approach12min, code20, review8, debrief5 reveals implementation rather than modeling cost. Second attempt: state chosen4min but overflow missed; remediation is numeric-bound practice. Boundary: unsolved by deadline remains Not Started/In Progress according to learner tracking, not falsely completed because the answer was read.

## G — Approaches and tradeoffs

Use a45-minute session:0–5 clarify/examples,5–12 baseline and proof,12–32 code,32–40 manual cases,40–45 complexity/debrief. Stop and record actual progress at the deadline. Reattempt on days1,3,7,14 with a smaller cue budget.

## H — Complexity / measurement

Compare time breakdowns on similar difficulty/pattern problems; raw solve times across unrelated tasks are not interchangeable performance metrics.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

A useful timer separates comprehension, approach, coding and review. If most time is lost choosing state, another syntax drill will not fix it. Reattempt after spacing and require an independent invariant explanation before viewing an old solution.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Choose one Easy, one Medium and one Hard from the master index over separate sessions. Metadata/access unverified; learner chooses and records progress.

## L — Worked response

Preserve the correct reasoning, record the10-minute overrun, identify the slow phase and choose a targeted drill. Do not mark a faster future attempt successful merely because it repeats memorized code without explaining the invariant.

## M — Exercises

Exercise: write a debrief for a correct but55-minute solution in a45-minute practice slot. [Separate answers](../SOLUTIONS.md#13-timed-practice).

## N — Interview checks

Use a45-minute session:0–5 clarify/examples,5–12 baseline and proof,12–32 code,32–40 manual cases,40–45 complexity/debrief. Stop and record actual progress at the deadline. Reattempt on days1,3,7,14 with a smaller cue budget.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../12-online-assessment/README.md) · [Next lesson](../14-mock-interviews/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

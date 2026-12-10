# Online assessment planning and submission discipline

## A — Purpose and contract

Allocate a fixed assessment window across reading, solving and final submission review. Follow the platform’s actual input/output/signature requirements. Strategies must respect its rules; use only permitted resources.

## B — Why this matters

Expected score depends on solved correctness and remaining time, not the prestige of the hardest question. Triage using contract clarity, likely pattern and implementation risk. An incomplete complex solution can be worse than a complete simpler one, but never misrepresent a heuristic as exact.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

One-task-at-a-time tunnel vision risks missing easy points. Triage is a planning policy, not an algorithm guarantee. Platform sample runs are limited evidence; this handbook’s generation has no new executions.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Normal: first task two-sum, second graph BFS, third advanced DP; complete first two before investing all time in the DP. A second scenario has an easy task with unfamiliar parsing: resolve the format early. Boundary: if stuck10minutes without a valid state/invariant, write the baseline and switch according to score/time rather than repeatedly rewriting.

## G — Approaches and tradeoffs

For a90-minute three-task assessment, spend0–8 reading/triage,8–30 on the clearest task,30–60 on the next,60–80 on the remaining feasible work,80–90 reviewing submissions/interfaces. Adapt if tasks carry different weights. Preserve working versions when revising.

## H — Complexity / measurement

Budget includes parsing O(input size), algorithm, output formatting and any repeated test cases. Efficient math cannot compensate for reading the wrong input contract.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Expected score depends on solved correctness and remaining time, not the prestige of the hardest question. Triage using contract clarity, likely pattern and implementation risk. An incomplete complex solution can be worse than a complete simpler one, but never misrepresent a heuristic as exact.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Create an original three-task mock from LC1, LC200 and LC416 without implying an official company assessment. Metadata/access unverified; Not Started.

## L — Worked response

One reasonable allocation is8minutes triage,22on the first,30on the second,20on the third and10review. Stop based on evidence of solvability and task weights; estimates are planning inputs, not guarantees.

## M — Exercises

Exercise: allocate90minutes for25/35/60minute estimated tasks and reserve review time. [Separate answers](../SOLUTIONS.md#12-online-assessment).

## N — Interview checks

For a90-minute three-task assessment, spend0–8 reading/triage,8–30 on the clearest task,30–60 on the next,60–80 on the remaining feasible work,80–90 reviewing submissions/interfaces. Adapt if tasks carry different weights. Preserve working versions when revising.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../11-complexity/README.md) · [Next lesson](../13-timed-practice/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

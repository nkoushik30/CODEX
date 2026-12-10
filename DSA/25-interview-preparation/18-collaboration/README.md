# Behavior and collaboration during coding interviews

## A — Purpose and contract

Communicate assumptions, uncertainty and tradeoffs candidly. Treat feedback as information, maintain a shared problem definition and never claim checks or completion that did not occur.

## B — Why this matters

An interviewer needs evidence of decision quality. Explain why a change is warranted by a counterexample or new constraint. If stuck, state the specific missing property and work from a correct baseline. Accept a useful hint while explaining how it changes the state/invariant.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Continuous narration of syntax can obscure reasoning; silent coding can obscure decisions. Use concise invariant and milestone explanations that invite correction.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Normal feedback: interviewer asks about[3],6; candidate finds self-reuse and moves lookup before insertion, then traces[3,3],6. Second situation: memory cap rules out a map, candidate discusses sorting/index copies or a baseline instead of hiding the tradeoff. Boundary: a time-expired incomplete solution is described honestly with the remaining step, not labeled complete.

## G — Approaches and tradeoffs

Use short checkpoints: “I need to know whether positions may repeat”; “The current invariant fails for signed values”; “I can give a quadratic baseline while deriving the improvement.” At the end state known limitations and what was manually reasoned versus executed.

## H — Complexity / measurement

Collaboration is evaluated by observable behavior, not runtime notation. Technical claims must still include accurate bounds and qualifications.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

An interviewer needs evidence of decision quality. Explain why a change is warranted by a counterexample or new constraint. If stuck, state the specific missing property and work from a correct baseline. Accept a useful hint while explaining how it changes the state/invariant.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Role-play a changed requirement and a hint during any original mock; no fabricated company attribution. Learner status Not Started.

## L — Worked response

State the implemented approach and invariant, the one example manually traced, the unreviewed boundaries and the next review step. Do not say tests passed or all requirements were checked.

## M — Exercises

Exercise: give a brief handoff when a45-minute mock ends with code written but only one manual example reviewed. [Separate answers](../SOLUTIONS.md#18-collaboration).

## N — Interview checks

Use short checkpoints: “I need to know whether positions may repeat”; “The current invariant fails for signed values”; “I can give a quadratic baseline while deriving the improvement.” At the end state known limitations and what was manually reasoned versus executed.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../17-debugging/README.md) · [Next lesson](../../26-revision/01-algorithm-cheats/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)

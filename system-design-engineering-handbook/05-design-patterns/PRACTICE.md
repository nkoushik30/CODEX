# Phase 5 practice

Read the [phase chapter](README.md).

## Guided exercise

Write two price strategies, fixed discount and no discount. Use one constructor argument to select strategy. Add a decorator that records duration but preserves return values and exceptions. Verify both policies under the same tests and assert a failed operation is still visibly failed.

## Independent exercise

An order handler sends notifications, updates audit and reserves inventory. Draw two variants: sequential direct calls and an outbox. Decide what to keep in the same transaction and how to recover duplicate callbacks.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

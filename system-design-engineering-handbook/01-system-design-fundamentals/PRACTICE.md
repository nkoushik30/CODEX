# Phase 1 practice

Read the [phase chapter](phase-study.md).

## Guided exercise

Use the existing Java reservation and traffic verifier. Replace the capacity inputs with 1,080,000 daily attempts and a 12× peak factor in a scratch copy. Assert 150 peak requests/s. Add a failure budget calculation for 10 million requests at 99.95% success. Verify the result before grouping errors by cause.

## Independent exercise

Groups A and B produce 990 successful calls out of 1,000 and 7 out of 10. Calculate the aggregate and separate success rates. Write an acceptance criterion that preserves both global quality and visibility for the small group. Explain why averaging rates without weights fails.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

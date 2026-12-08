# Distributed Identifiers scenario solutions

## Scenario 1

Worker allocation must be unique; otherwise worker/sequence collision can occur.

## Scenario 2

Reject or wait until prior timestamp boundary; document availability tradeoff.

## Scenario 3

Wait for next timestamp or report bounded exhaustion, not wrap silently.

## Scenario 4

Expose separate opaque public IDs and keep internal ordering id private.

## Scenario 5

Persist state/coordinate worker epoch or use collision-safe independent scheme.

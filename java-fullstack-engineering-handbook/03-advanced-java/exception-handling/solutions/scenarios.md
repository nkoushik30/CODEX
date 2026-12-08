# Java exception handling scenario solutions

Compare with [the scenarios](../scenarios.md).

## EXC-01

Return a row-two domain exception with preserved cause. The import boundary reports failure and does not claim full acceptance.

## EXC-02

Keep the read exception primary and inspect close failure through getSuppressed().

## EXC-03

Propagate IOException or translate it with path context, then map safely at process boundary.

## EXC-04

Narrow the catches and preserve unexpected failures.

## EXC-05

Remove the return because it overrides earlier result/throw.

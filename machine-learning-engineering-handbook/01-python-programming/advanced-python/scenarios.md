# Advanced Python practical scenarios

Attempt the five independent cases before reading [reference solutions](solutions/scenarios.md).

## PY-01

An ML job processes a synthetic 10-million-row JSON source but materializes every intermediate list. Stream positive values and compute a checksum, then measure peak traced allocations.

## PY-02

A preprocessing team has several CPU-heavy pure-Python transforms and assumes threads will scale across cores. Design a measured comparison and appropriate alternatives.

## PY-03

An async feature service becomes unresponsive while a synchronous file parser runs. Reproduce and move blocking work off the loop under bounded concurrency.

## PY-04

A decorator adds retry behavior but loses function names and retries validation errors. Refactor and test both metadata and retry policy.

## PY-05

A generator stops midway after an upstream exception and leaves a temporary resource open. Design a close-safe iterator and context-manager usage.

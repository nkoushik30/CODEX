# Phase 15 practice

Read the [phase chapter](README.md).

## Guided exercise

Run a local retrieval-only example over synthetic documents. Report top-k scores, tie behavior and misses. Add an unauthorized record with a perfect text match and verify it never becomes a candidate for the requesting tenant. No model invocation is needed for this boundary check.

## Independent exercise

A support assistant cites correct documents but gives wrong answers. Design an experiment distinguishing retrieval, context assembly and synthesis issues. Include an adversarial instruction embedded in a synthetic page and a refusal or safe fallback policy.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.

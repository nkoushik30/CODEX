# Retrieval-Augmented Generation scenario solutions

## Scenario 1

Evaluate claim-to-span entailment and citation validity, fix retrieval/packing/prompt and abstain if unsupported.

## Scenario 2

Treat corpus as untrusted content; no authority/tool permissions originate from it, and test injection defense.

## Scenario 3

Apply authorization before retrieval and before citation rendering; audit cache key and cross-tenant paths.

## Scenario 4

Rerank/compress evidence with provenance, select budget by measured quality and report omitted sources.

## Scenario 5

Propagate deletion to caches and derived stores, invalidate by version and verify deletion end to end.

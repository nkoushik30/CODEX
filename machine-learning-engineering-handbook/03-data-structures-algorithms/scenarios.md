# ML engineering algorithm scenarios

## MDSA-01 · Labels misaligned after sort
Feature rows sort by score but labels remain in original order. Restore alignment and add checks.

## MDSA-02 · Python graph recursion limit
Dependency traversal crashes on a long pipeline graph. Use iterative algorithm and detect cycles.

## MDSA-03 · Top-k memory growth
A streaming ranker stores every score before selecting top k. Bound memory and define tie ordering.

## MDSA-04 · Hash-key collision slowdown
Untrusted categorical keys degrade preprocessing. Bound and harden the input path.

## MDSA-05 · Vectorization allocates too much
A vectorized transform is faster but doubles peak memory. Compare chunking and compute/memory budgets.

# Phase 10 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Accuracy `0.96`, precision `20/30≈0.667`, recall `20/50=0.4`, and F1 `0.5`. Rank and tune to capacity on validation using precision/recall at k and costs, then compare a fixed procedure on an untouched test or later period. Check score ties, prevalence shift and capacity changes. AUC can improve in regions the operations team never uses.

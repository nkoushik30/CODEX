# Phase 6 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Exclude or reconstruct the field from prediction-time events. Use an entity-group or chronological split depending on serving population and repeated entities. Fit transforms only on each training fold. Add checks for split overlap and point-in-time feature edges, then compare baseline evaluation against the previous pipeline. Document why a score drop may indicate a more honest evaluation.

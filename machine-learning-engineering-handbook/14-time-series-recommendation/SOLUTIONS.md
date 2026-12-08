# Phase 14 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Top three contains two relevant items, so precision is `2/3` and recall `2/4=0.5`. A reranker cannot recover a missing candidate. Track retrieval recall, then ranking quality on the surviving set and end-to-end results against the total relevance denominator.

# Phase 15 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Evaluate the retriever on labeled document IDs and report recall@k. Freeze the selected contexts and compare prompt assembly against expected evidence spans. Test answer claims with source support and use human review on critical cases. Evaluate attempts that request unauthorized tools or disclose test content, and enforce policies outside generation. Include an abstain/escalate path for insufficient evidence.

# Phase 5 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Maintain event time and known/ingested time and require both to meet the cutoff under the policy. Deduplicate by stable source ID and use deterministic conflict behavior. For corrected data, preserve an audit/version history. Add a late event test and an exact-cutoff test. Store the dataset and transformation revisions with the fitted model.

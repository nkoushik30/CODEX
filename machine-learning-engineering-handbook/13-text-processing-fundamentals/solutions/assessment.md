# Text Processing Fundamentals assessment answer key

1. **Expected answer:** Mapping text into discrete model input units.
2. **Expected answer:** Canonical transformation making equivalent text encodings consistent.
3. **Expected answer:** Canonical composition normalization form.
4. **Expected answer:** No, byte encoding, code points and grapheme clusters differ.
5. **Expected answer:** Subword segmentation built by iteratively merging frequent symbol pairs.
6. **Expected answer:** Subword tokenizer using learned vocabulary and segmentation objective.
7. **Expected answer:** Term frequency weighted by inverse document frequency.
8. **Expected answer:** Prevent test corpus distribution/vocabulary leakage.
9. **Expected answer:** Contiguous sequence of n tokens or characters.
10. **Expected answer:** Heuristic reduction of word forms to stem.
11. **Expected answer:** Mapping inflected forms to dictionary lemma.
12. **Expected answer:** Function words can be task signal and language-dependent.
13. **Expected answer:** Dropping tokens beyond configured input length.
14. **Expected answer:** Adding placeholder tokens to align sequence lengths.
15. **Expected answer:** Indicates real versus padded token positions.
16. **Expected answer:** Token IDs and preprocessing behavior must match trained model.
17. **Expected answer:** Test text contributes to fitted token vocabulary/weights.
18. **Expected answer:** Group by author, document lineage, thread or time as task requires.
19. **Expected answer:** Capture morphology and misspellings without full word vocabulary.
20. **Expected answer:** Can preserve proper noun signal or collapse variants; task dependent.
21. **Expected answer:** Marker for input not represented by tokenizer vocabulary.
22. **Expected answer:** High clipping can remove relevant content and alter deployment behavior.
23. **Expected answer:** Apply governed collection, access, retention, redaction and audit policy.
24. **Expected answer:** Hostile text attempting to alter model instructions/behavior.
25. **Expected answer:** No, text display and model input controls are separate.
26. **Expected answer:** Choose canonical form and preserve raw data/policy; test equivalent forms and task-relevant distinctions.
27. **Expected answer:** Use tokenizer supporting scripts/languages and inspect boundary errors rather than whitespace split.
28. **Expected answer:** Fit vocabulary/IDF on training split only and apply frozen transform to validation/test.
29. **Expected answer:** Inspect train-only length distribution, truncation rates and downstream cost.
30. **Expected answer:** Compare semantic vocabulary features with character robustness on same grouped split.

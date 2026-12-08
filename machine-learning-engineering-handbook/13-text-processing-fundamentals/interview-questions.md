# Text Processing Fundamentals interview questions and answers

1. **Question:** What is tokenization?
   **Answer:** Mapping text into discrete model input units.

2. **Question:** What is Unicode normalization?
   **Answer:** Canonical transformation making equivalent text encodings consistent.

3. **Question:** What is NFC?
   **Answer:** Canonical composition normalization form.

4. **Question:** Are bytes and characters same?
   **Answer:** No, byte encoding, code points and grapheme clusters differ.

5. **Question:** What is BPE?
   **Answer:** Subword segmentation built by iteratively merging frequent symbol pairs.

6. **Question:** What is WordPiece?
   **Answer:** Subword tokenizer using learned vocabulary and segmentation objective.

7. **Question:** What is TF-IDF?
   **Answer:** Term frequency weighted by inverse document frequency.

8. **Question:** Why fit vectorizer on train only?
   **Answer:** Prevent test corpus distribution/vocabulary leakage.

9. **Question:** What is n-gram?
   **Answer:** Contiguous sequence of n tokens or characters.

10. **Question:** What is stemming?
   **Answer:** Heuristic reduction of word forms to stem.

11. **Question:** What is lemmatization?
   **Answer:** Mapping inflected forms to dictionary lemma.

12. **Question:** Why avoid universal stopword removal?
   **Answer:** Function words can be task signal and language-dependent.

13. **Question:** What is truncation?
   **Answer:** Dropping tokens beyond configured input length.

14. **Question:** What is padding?
   **Answer:** Adding placeholder tokens to align sequence lengths.

15. **Question:** What is attention mask?
   **Answer:** Indicates real versus padded token positions.

16. **Question:** Why version tokenizer?
   **Answer:** Token IDs and preprocessing behavior must match trained model.

17. **Question:** What is vocabulary leakage?
   **Answer:** Test text contributes to fitted token vocabulary/weights.

18. **Question:** How split text corpus?
   **Answer:** Group by author, document lineage, thread or time as task requires.

19. **Question:** What is character n-gram benefit?
   **Answer:** Capture morphology and misspellings without full word vocabulary.

20. **Question:** What does casing do?
   **Answer:** Can preserve proper noun signal or collapse variants; task dependent.

21. **Question:** What is unknown token?
   **Answer:** Marker for input not represented by tokenizer vocabulary.

22. **Question:** Why inspect truncation rate?
   **Answer:** High clipping can remove relevant content and alter deployment behavior.

23. **Question:** How handle PII?
   **Answer:** Apply governed collection, access, retention, redaction and audit policy.

24. **Question:** What is prompt injection?
   **Answer:** Hostile text attempting to alter model instructions/behavior.

25. **Question:** Does cleaning guarantee safety?
   **Answer:** No, text display and model input controls are separate.

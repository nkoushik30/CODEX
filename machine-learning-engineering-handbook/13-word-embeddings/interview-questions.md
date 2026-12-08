# Word Embeddings interview questions and answers

1. **Question:** What is word embedding?
   **Answer:** Dense vector representation for token.

2. **Question:** What is skip-gram?
   **Answer:** Predict context tokens from center word.

3. **Question:** What is CBOW?
   **Answer:** Predict center word from surrounding context.

4. **Question:** What is negative sampling?
   **Answer:** Contrast observed pairs with sampled noise pairs.

5. **Question:** What is GloVe?
   **Answer:** Embedding method using global word co-occurrence statistics.

6. **Question:** What is static embedding?
   **Answer:** One fixed vector per token independent of sentence context.

7. **Question:** What is OOV?
   **Answer:** Out-of-vocabulary token.

8. **Question:** What is cosine similarity?
   **Answer:** Normalized dot product comparing vector directions.

9. **Question:** Why cosine can mislead?
   **Answer:** Vector geometry may be anisotropic/frequency-biased and task-irrelevant.

10. **Question:** What does window size control?
   **Answer:** Context distance contributing to training pairs.

11. **Question:** What is subsampling frequent words?
   **Answer:** Downweight common tokens to focus learning and reduce frequent pair dominance.

12. **Question:** What determines table memory?
   **Answer:** Vocabulary size, dimension, value precision plus training overhead.

13. **Question:** What is embedding alignment?
   **Answer:** Mapping independently trained spaces into comparable coordinates.

14. **Question:** Why analogy tests weak?
   **Answer:** May be unstable, biased and unrelated to downstream task.

15. **Question:** What is subword embedding?
   **Answer:** Representation incorporating character/subword units for token forms.

16. **Question:** How evaluate embeddings?
   **Answer:** Downstream tasks, coverage, intrinsic probes and representative error analysis.

17. **Question:** Why group split corpus?
   **Answer:** Prevent related texts/author/time leakage.

18. **Question:** What is contextual embedding?
   **Answer:** Representation depends on surrounding input context.

19. **Question:** What should pretrained provenance include?
   **Answer:** Source corpus, tokenization, license, training config and release.

20. **Question:** What is dynamic context window?
   **Answer:** Randomized window radius around center during training.

21. **Question:** How mitigate OOV?
   **Answer:** Subword composition, fallback vector or domain retraining.

22. **Question:** Does cosine mean semantic equivalence?
   **Answer:** No, only geometric similarity under trained space.

23. **Question:** What is embedding bias?
   **Answer:** Encoded associations that may reflect harmful corpus or model relationships.

24. **Question:** Why version tokenizer with vectors?
   **Answer:** Token IDs must map to intended embedding rows.

25. **Question:** What does toy lab prove?
   **Answer:** Vector arithmetic only, not learned semantic quality.

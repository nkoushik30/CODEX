# Text Processing Fundamentals for ML

Text processing turns raw strings into structured representations while making assumptions about language, Unicode, token boundaries and privacy. Preserve raw input for governed audit when appropriate, but keep derived features versioned and reproducible. Do not treat tokenization as neutral: it changes what the model can observe.

## Unicode, normalization and tokens

Unicode strings can encode visually equivalent text in different code-point sequences. Normalize consistently (for example NFC for canonical composition where justified), preserve meaningful case/diacritics when needed, and avoid destructive punctuation/whitespace rules. Byte length, code points, grapheme clusters and tokens differ. Word tokenization is language-specific; whitespace splitting fails for scripts without spaces and domain text. Sentence boundaries, emoji, URLs, mentions, code, contractions and mixed language require explicit policy.

Subword tokenizers (BPE, WordPiece, unigram) balance vocabulary size and sequence length, but token IDs only have meaning with a specific tokenizer/model version. Record special tokens, casing, normalization, truncation, padding, max length and offset mapping. Fit vocabulary only on training data where applicable; never leak test text through tokenizer training or dedup shortcuts. Preserve document/author/time groups in splits.

## Cleaning and vectorization

HTML stripping, lowercasing, stopword removal, stemming and lemmatization can remove semantics. Apply preprocessing based on the task and evaluate ablations. Bag-of-words/TF-IDF capture token occurrence/frequency but lose order and semantics. N-grams restore local order at vocabulary/memory cost. Character n-grams can help typos and morphology. Sparse vectors need controlled vocabulary, minimum document frequency and train-only fitting.

## Data quality and safety

Deduplicate near-identical documents before split, detect language and encoding, handle empty/long/adversarial inputs, and separate PII redaction/storage policy from model feature policy. Track truncation rate, unknown-token rate, sequence length and source mix. Version preprocessing alongside weights; changes require regression evaluation. Text may contain prompt injection or hostile content; sanitization for display and model behavior are separate controls.

## References

- [Unicode normalization](https://unicode.org/reports/tr15/)
- [scikit-learn text feature extraction](https://scikit-learn.org/stable/modules/feature_extraction.html#text-feature-extraction)
- [Hugging Face tokenizer summary](https://huggingface.co/docs/transformers/main/en/tokenizer_summary)

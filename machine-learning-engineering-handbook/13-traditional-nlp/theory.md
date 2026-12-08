# Traditional Natural Language Processing

Traditional NLP uses deterministic linguistic rules and statistical feature models such as bag-of-words, TF-IDF, n-grams, Naive Bayes, logistic regression and CRFs. It can be efficient, interpretable and strong on modest labeled datasets. Its performance depends on tokenization, feature leakage, label quality and domain shift.

## Features and models

A bag-of-words vector represents token counts; TF-IDF downweights corpus-common terms. Word/character n-grams add local patterns but grow sparse. Vocabulary and IDF must be fit on training data only. Naive Bayes estimates class-conditional token likelihoods under simplifying independence assumptions; multinomial NB suits counts, Bernoulli NB suits binary presence. Logistic regression learns linear decision boundaries over sparse features, often with regularization. Linear SVM optimizes margin and can be competitive; calibrate scores if probabilities are required. CRFs model structured sequence labels with dependencies between adjacent outputs; evaluation must respect entity/span boundaries.

## Evaluation and errors

Use group/time-aware splits and compare against a simple majority/keyword baseline. For classification report confusion matrix, macro/weighted F1, precision/recall, calibration and threshold. For sequence tagging report entity-level exact span F1 and per-type errors. Inspect errors by language, source, length, label and time. Tune vocabulary size, n-gram range, regularization and class weighting with validation/cross-validation inside training only. Avoid using test results for feature selection. Preserve pipeline fit/transform boundary so production receives identical preprocessing.

## Operations and limits

Sparse matrices save memory but vocabulary can explode; control min/max document frequency, max features and dtype. Track unknown/rare terms, input length, source mix, drift and latency. Rule systems are transparent but brittle under linguistic variation. Traditional models lose broader context and struggle with long-range semantics compared with contextual representations, but can be a cost-effective baseline or production solution.

## References

- [scikit-learn text classification tutorial](https://scikit-learn.org/stable/tutorial/text_analytics/working_with_text_data.html)
- [scikit-learn Naive Bayes](https://scikit-learn.org/stable/modules/naive_bayes.html)
- [CoNLL-2003 NER](https://www.clips.uantwerpen.be/conll2003/ner/)

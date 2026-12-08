# Machine Learning Algorithm Comparison

Algorithm comparison is a controlled experiment, not a leaderboard assembled from incompatible splits. Compare model families against the same baseline, feature pipeline, split strategy, metric and tuning budget. Include compute, latency, calibration, interpretability and maintenance in the decision. This chapter contrasts linear/logistic models, trees/ensembles, SVMs, nearest neighbors, Naive Bayes and neural methods.

## Match assumptions to data

Linear models provide simple baselines and scale to many features but need feature design for nonlinear patterns. Trees capture interactions with limited preprocessing; ensembles improve stability/fit but cost more and reduce transparency. SVMs depend on scaling and can be expensive at large sample sizes. Nearest neighbors are simple but prediction cost/memory grow with data. Naive Bayes is fast and assumption-heavy. Neural models often need more data/compute and careful tuning. These are tendencies, not universal rankings.

## Fair evaluation

Use identical group/time-aware holdouts; fit preprocessing within folds; tune only on validation/nested CV. Compare uncertainty, subgroup metrics, calibration and thresholded costs. Record training/inference time, memory, model size, operational complexity and failure behavior. Avoid choosing by one score when decisions have asymmetric costs. A candidate that wins on one random split may be unstable. The fixture runs cross-validated scores for a small synthetic binary dataset; it is an illustration, not a general benchmark.

References: [scikit-learn estimator map](https://scikit-learn.org/stable/tutorial/machine_learning_map/index.html), [model evaluation](https://scikit-learn.org/stable/modules/model_evaluation.html), [Google ML Rules of Thumb](https://developers.google.com/machine-learning/guides/rules-of-ml).

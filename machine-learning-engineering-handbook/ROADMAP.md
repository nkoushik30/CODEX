# Machine Learning Engineering curriculum

Full syllabus from the brief. Start with the [handbook](README.md) and review actual coverage in the [content ledger](CONTENT-GENERATION-STATUS.md).

## PHASE 1 — Python Programming for Machine Learning

### Python fundamentals

Cover:

- Python architecture.
- Python interpreter.
- CPython.
- Python execution model.
- Variables.
- Identifiers.
- Keywords.
- Primitive data types.
- Dynamic typing.
- Type conversion.
- Operators.
- Conditional statements.
- Loops.
- Functions.
- Arguments and parameters.
- Default arguments.
- Positional arguments.
- Keyword arguments.
- Variable-length arguments.
- Scope.
- LEGB rule.
- Strings.
- Lists.
- Tuples.
- Sets.
- Dictionaries.
- List comprehensions.
- Dictionary comprehensions.
- Set comprehensions.
- Slicing.
- Unpacking.
- Mutability and immutability.
- Shallow copy.
- Deep copy.
- Exception handling.
- File handling.
- Modules.
- Packages.
- Imports.

### Object-oriented programming

Cover:

- Classes.
- Objects.
- Constructors.
- Instance attributes.
- Class attributes.
- Instance methods.
- Class methods.
- Static methods.
- Encapsulation.
- Inheritance.
- Multiple inheritance.
- Method resolution order.
- Polymorphism.
- Abstraction.
- Abstract base classes.
- Composition.
- Magic methods.
- Data classes.
- SOLID principles.

### Advanced Python

Cover:

- Lambda functions.
- Map.
- Filter.
- Reduce.
- Iterators.
- Generators.
- Yield.
- Decorators.
- Closures.
- Context managers.
- Regular expressions.
- Type hints.
- Generic types.
- Python memory management.
- Reference counting in CPython.
- Garbage collection.
- Global Interpreter Lock and implementation differences.
- Multithreading.
- Multiprocessing.
- Asynchronous programming.
- Concurrent futures.
- Functional programming.
- Logging.
- Debugging.
- Profiling.
- Performance optimization.

### Professional Python development

Cover:

- Virtual environments.
- pip.
- Conda.
- Dependency management.
- pyproject.toml.
- requirements.txt.
- Python packaging.
- Project structure.
- Unit testing.
- pytest.
- Mocking.
- Code formatting.
- Ruff or relevant linting tools.
- Git workflows.
- Environment variables.
- Configuration management.
- Reproducible experiments.

Provide complete Python code, execution explanations and representative outputs.

---

## PHASE 2 — Mathematics for Machine Learning

Treat mathematics as a complete foundational course, not merely a formula reference.

### Linear algebra

Cover:

- Scalars.
- Vectors.
- Matrices.
- Tensors.
- Vector spaces.
- Subspaces.
- Linear combinations.
- Basis.
- Dimension.
- Linear independence.
- Vector addition.
- Scalar multiplication.
- Dot product.
- Cross product where applicable.
- Matrix addition.
- Matrix multiplication.
- Matrix transpose.
- Identity matrix.
- Inverse matrix.
- Determinants.
- Matrix rank.
- Trace.
- Orthogonality.
- Orthogonal matrices.
- Projection.
- Norms.
- L1 norm.
- L2 norm.
- Frobenius norm.
- Distance metrics.
- Euclidean distance.
- Manhattan distance.
- Cosine similarity.
- Eigenvalues.
- Eigenvectors.
- Eigendecomposition.
- Singular Value Decomposition.
- Positive definite matrices.
- Covariance matrices.
- Numerical stability.
- Broadcasting.
- Tensor operations.

Explain applications in linear regression, PCA, embeddings, neural networks and attention mechanisms.

### Calculus

Cover:

- Functions.
- Limits.
- Continuity.
- Differentiation.
- Derivatives.
- Partial derivatives.
- Higher-order derivatives.
- Product rule.
- Quotient rule.
- Chain rule.
- Multivariable calculus.
- Gradient.
- Jacobian matrix.
- Hessian matrix.
- Directional derivatives.
- Taylor series.
- Local minima.
- Local maxima.
- Saddle points.
- Convex functions.
- Non-convex functions.
- Integration fundamentals.
- Matrix calculus.
- Automatic differentiation.

Explain how differentiation is used in model training and neural network backpropagation.

### Probability

Cover:

- Sample space.
- Events.
- Probability axioms.
- Conditional probability.
- Joint probability.
- Marginal probability.
- Independence.
- Bayes' theorem.
- Random variables.
- Discrete random variables.
- Continuous random variables.
- Probability mass functions.
- Probability density functions.
- Cumulative distribution functions.
- Expected value.
- Variance.
- Standard deviation.
- Covariance.
- Correlation.
- Conditional expectation.
- Law of total probability.
- Law of large numbers.
- Central limit theorem.

### Probability distributions

Cover:

- Bernoulli distribution.
- Binomial distribution.
- Uniform distribution.
- Normal distribution.
- Standard normal distribution.
- Poisson distribution.
- Exponential distribution.
- Beta distribution.
- Gamma distribution.
- Multinomial distribution.
- Multivariate Gaussian distribution.
- Student's t-distribution.
- Chi-square distribution.

For every distribution, explain its parameters, mathematical formula, shape, assumptions and machine learning applications.

### Statistics

Cover:

- Descriptive statistics.
- Inferential statistics.
- Population.
- Sample.
- Mean.
- Median.
- Mode.
- Quantiles.
- Percentiles.
- Variance.
- Standard deviation.
- Interquartile range.
- Skewness.
- Kurtosis.
- Sampling techniques.
- Sampling bias.
- Estimation.
- Point estimation.
- Interval estimation.
- Confidence intervals.
- Hypothesis testing.
- Null hypothesis.
- Alternative hypothesis.
- P-values.
- Significance levels.
- Type I errors.
- Type II errors.
- Statistical power.
- Z-test.
- T-test.
- Chi-square test.
- ANOVA.
- Correlation analysis.
- Pearson correlation.
- Spearman correlation.
- A/B testing.
- Effect size.
- Multiple testing.
- Bootstrap sampling.
- Maximum likelihood estimation.
- Maximum a posteriori estimation.
- Bayesian inference.

Clearly explain common statistical misconceptions.

Explain that correlation does not establish causation and that statistical significance does not necessarily imply practical significance.

### Optimization

Cover:

- Objective functions.
- Loss functions.
- Cost functions.
- Constraints.
- Convex optimization.
- Non-convex optimization.
- Gradient descent.
- Batch gradient descent.
- Stochastic gradient descent.
- Mini-batch gradient descent.
- Learning rate.
- Momentum.
- Nesterov momentum.
- AdaGrad.
- RMSProp.
- Adam.
- AdamW.
- Newton's method.
- Quasi-Newton methods.
- Lagrange multipliers.
- Constrained optimization.
- Optimization convergence.
- Numerical overflow.
- Numerical underflow.
- Floating-point precision.
- Gradient clipping.

### Information theory

Cover:

- Information content.
- Entropy.
- Conditional entropy.
- Cross-entropy.
- KL divergence.
- Jensen-Shannon divergence.
- Mutual information.
- Information gain.
- Perplexity.

For every mathematical concept, provide:

- Formal definition.
- Intuitive explanation.
- Formula.
- Explanation of every mathematical symbol.
- Step-by-step derivation where applicable.
- Numerical example.
- Geometric interpretation where applicable.
- Python implementation.
- Visualization.
- Machine learning application.
- Two practical exercises.
- Common mathematical mistakes.

Do not assume advanced mathematical knowledge without introducing prerequisite concepts.

---

## PHASE 3 — Data Structures and Algorithms Using Python

Cover:

- Time complexity.
- Space complexity.
- Big-O notation.
- Big-Theta notation.
- Big-Omega notation.
- Amortized analysis.
- Arrays.
- Strings.
- Hash maps.
- Sets.
- Prefix sums.
- Two pointers.
- Sliding window.
- Sorting algorithms.
- Binary search.
- Recursion.
- Backtracking.
- Linked lists.
- Stacks.
- Queues.
- Heaps.
- Priority queues.
- Binary trees.
- Binary search trees.
- Tries.
- Graphs.
- Breadth-first search.
- Depth-first search.
- Topological sorting.
- Shortest path algorithms.
- Disjoint Set Union.
- Greedy algorithms.
- Dynamic programming.
- Memoization.
- Tabulation.
- Bit manipulation.

For every algorithm, provide:

- Problem-solving intuition.
- Brute-force solution.
- Optimized solution.
- Complete Python code.
- Detailed dry run.
- Execution visualization.
- Time complexity derivation.
- Space complexity derivation.
- Edge cases.
- Unit tests.
- Common interview mistakes.

Provide at least five verified coding problems per major algorithmic pattern.

Explain how data structures are used in machine learning systems, feature pipelines, nearest-neighbor search and large-scale data processing.

---

## PHASE 4 — Data Analysis and Visualization

### NumPy

Cover:

- NumPy architecture.
- ndarray.
- Array creation.
- Shape.
- Dimensions.
- Data types.
- Memory layout.
- Indexing.
- Slicing.
- Boolean indexing.
- Fancy indexing.
- Reshaping.
- Flattening.
- Transposing.
- Broadcasting.
- Vectorization.
- Universal functions.
- Aggregation.
- Axis operations.
- Matrix multiplication.
- Linear algebra functions.
- Random number generation.
- Random seeds.
- Copies versus views.
- Strides.
- Numerical precision.
- Performance optimization.

### Pandas

Cover:

- Series.
- DataFrame.
- Index.
- Data loading.
- CSV.
- Excel.
- JSON.
- Parquet.
- Data inspection.
- Data types.
- loc.
- iloc.
- Filtering.
- Sorting.
- GroupBy.
- Aggregation.
- Transform.
- Apply.
- Merge.
- Join.
- Concatenation.
- Pivot tables.
- Reshaping.
- MultiIndex.
- Missing value analysis.
- Duplicate records.
- Time series operations.
- Rolling windows.
- Data type optimization.
- Memory management.
- Vectorized operations.
- Data export.
- Performance considerations.

### Polars

Cover:

- DataFrame fundamentals.
- Expressions.
- Lazy execution.
- Query optimization.
- Parallel processing.
- Pandas versus Polars.

### Exploratory data analysis

Cover:

- Understanding dataset structure.
- Data quality assessment.
- Univariate analysis.
- Bivariate analysis.
- Multivariate analysis.
- Distribution analysis.
- Correlation analysis.
- Outlier detection.
- Missing value analysis.
- Class imbalance.
- Data leakage investigation.
- Statistical summaries.
- Feature relationships.

### Visualization

Cover:

- Matplotlib.
- Seaborn.
- Plotly.
- Line charts.
- Bar charts.
- Histograms.
- Box plots.
- Violin plots.
- Scatter plots.
- Heatmaps.
- Pair plots.
- Density plots.
- Correlation matrices.
- Learning curves.
- Validation curves.
- Confusion matrix visualization.
- ROC curves.
- Precision-recall curves.

Explain when to choose each visualization and how to interpret it correctly.

Use real or reproducibly generated datasets.

---

## PHASE 5 — SQL and Data Engineering for Machine Learning

### SQL

Cover:

- Relational database fundamentals.
- Tables and schemas.
- Primary keys.
- Foreign keys.
- Database normalization.
- DDL.
- DML.
- SELECT.
- WHERE.
- ORDER BY.
- GROUP BY.
- HAVING.
- Aggregate functions.
- Joins.
- Subqueries.
- Correlated subqueries.
- Common Table Expressions.
- Window functions.
- Ranking functions.
- Date operations.
- Views.
- Transactions.
- ACID properties.
- Indexes.
- Query execution plans.
- Query optimization.

### Data engineering

Cover:

- Structured data.
- Semi-structured data.
- Unstructured data.
- Batch processing.
- Stream processing.
- ETL.
- ELT.
- Data ingestion.
- Data validation.
- Data transformation.
- Data pipelines.
- Data quality checks.
- Schema evolution.
- Data lineage.
- Data versioning.
- Data warehouses.
- Data lakes.
- Lakehouse concepts.
- Apache Parquet.
- Apache Arrow.
- Apache Spark.
- PySpark.
- Distributed data processing.
- Spark DataFrames.
- Spark transformations.
- Spark actions.
- Spark SQL.
- Partitioning.
- Apache Airflow.
- Workflow orchestration.
- Data pipeline monitoring.

### AWS data engineering integration

Cover:

- Amazon S3.
- AWS Glue.
- Amazon Athena.
- AWS Lake Formation concepts.
- Amazon Redshift.
- Amazon RDS.
- Amazon EMR fundamentals.
- AWS Lambda.
- Amazon Kinesis fundamentals.
- AWS Step Functions.

Explain how raw data moves through ingestion, storage, transformation, validation, feature engineering and model training.

---

## PHASE 6 — Data Preprocessing and Feature Engineering

Cover:

- Data cleaning.
- Missing data mechanisms.
- Missing completely at random.
- Missing at random.
- Missing not at random.
- Mean imputation.
- Median imputation.
- Mode imputation.
- KNN imputation.
- Model-based imputation.
- Duplicate handling.
- Inconsistent data correction.
- Outlier detection.
- Z-score.
- Interquartile range.
- Winsorization.
- Outlier treatment trade-offs.
- Categorical variables.
- Ordinal encoding.
- One-hot encoding.
- Target encoding.
- Frequency encoding.
- Label encoding and appropriate use.
- Feature scaling.
- Standardization.
- Min-max normalization.
- Robust scaling.
- Log transformation.
- Power transformations.
- Box-Cox transformation.
- Yeo-Johnson transformation.
- Binning.
- Discretization.
- Feature interaction.
- Polynomial features.
- Date and time feature extraction.
- Text feature extraction.
- Image feature extraction.
- Feature construction.
- Feature extraction.
- Feature selection.
- Filter methods.
- Wrapper methods.
- Embedded methods.
- Recursive feature elimination.
- Mutual information.
- Variance threshold.
- Multicollinearity.
- Variance inflation factor.
- Class imbalance.
- Random oversampling.
- Random undersampling.
- SMOTE.
- Class weighting.
- Cost-sensitive learning.
- Data augmentation.
- Scikit-learn Pipeline.
- ColumnTransformer.
- Custom transformers.
- Training-serving skew.
- Data leakage.
- Target leakage.
- Feature leakage.
- Temporal leakage.

For every preprocessing technique, explain:

- Mathematical behavior.
- Applicable data types.
- Model compatibility.
- When to use it.
- When not to use it.
- Effects on model performance.
- Potential leakage risks.
- Production implementation.

Fit preprocessing transformations only on appropriate training data and demonstrate correct validation procedures.

---

## PHASE 7 — Machine Learning Fundamentals

Cover:

- Artificial intelligence.
- Machine learning.
- Deep learning.
- Data science.
- Statistical learning.
- Features.
- Labels.
- Targets.
- Samples.
- Parameters.
- Hyperparameters.
- Model training.
- Model inference.
- Supervised learning.
- Unsupervised learning.
- Semi-supervised learning.
- Self-supervised learning.
- Reinforcement learning.
- Regression.
- Classification.
- Clustering.
- Anomaly detection.
- Training datasets.
- Validation datasets.
- Test datasets.
- Training and inference distributions.
- Generalization.
- Inductive bias.
- Underfitting.
- Overfitting.
- Bias-variance trade-off.
- Model complexity.
- Loss functions.
- Empirical risk minimization.
- Regularization.
- L1 regularization.
- L2 regularization.
- Elastic Net.
- Data leakage.
- Cross-validation fundamentals.
- Baseline models.
- No Free Lunch theorem.
- Curse of dimensionality.
- Interpretability.
- Explainability.
- Reproducibility.
- Model lifecycle.
- Offline evaluation.
- Online evaluation.

Explain the complete machine learning workflow:

Business problem → Data collection → Data analysis → Preprocessing → Feature engineering → Baseline model → Model training → Evaluation → Optimization → Deployment → Monitoring → Retraining.

Explain why machine learning is not always the appropriate solution.

Compare rule-based systems, statistical methods and machine learning approaches.

---

## PHASE 8 — Supervised Machine Learning

For EVERY major algorithm, generate complete mathematical explanations, training mechanisms, from-scratch implementations, library implementations, visualizations and practical exercises.

### Regression algorithms

Cover:

- Simple linear regression.
- Multiple linear regression.
- Polynomial regression.
- Ordinary least squares.
- Gradient descent-based regression.
- Ridge regression.
- Lasso regression.
- Elastic Net regression.
- Bayesian regression fundamentals.
- Robust regression.
- Huber regression.
- Quantile regression.
- KNN regression.
- Decision tree regression.
- Random forest regression.
- Support vector regression.
- Gradient boosting regression.
- XGBoost regression.
- LightGBM regression.
- CatBoost regression.

### Classification algorithms

Cover:

- Binary classification.
- Multiclass classification.
- Multilabel classification.
- Logistic regression.
- Sigmoid function.
- Softmax regression.
- Decision boundaries.
- K-nearest neighbors.
- Gaussian Naive Bayes.
- Multinomial Naive Bayes.
- Bernoulli Naive Bayes.
- Complement Naive Bayes.
- Linear Discriminant Analysis.
- Quadratic Discriminant Analysis.
- Decision tree classification.
- Support Vector Machines.
- Hard-margin SVM.
- Soft-margin SVM.
- Kernel trick.
- Linear kernel.
- Polynomial kernel.
- Radial basis function kernel.
- Random forest classification.
- Extra Trees.
- AdaBoost.
- Gradient boosting.
- XGBoost.
- LightGBM.
- CatBoost.

### Ensemble learning

Cover:

- Ensemble fundamentals.
- Bagging.
- Bootstrapping.
- Random feature selection.
- Boosting.
- Sequential learning.
- Weak learners.
- Voting classifiers.
- Hard voting.
- Soft voting.
- Stacking.
- Blending.
- Out-of-bag evaluation.
- Ensemble diversity.
- Bias and variance in ensembles.

### Decision tree internals

Explain:

- Root nodes.
- Internal nodes.
- Leaf nodes.
- Recursive partitioning.
- Entropy.
- Information gain.
- Gini impurity.
- Variance reduction.
- Split selection.
- Greedy tree construction.
- Maximum depth.
- Minimum samples per split.
- Minimum samples per leaf.
- Pre-pruning.
- Post-pruning.
- Cost-complexity pruning.
- Missing value handling differences.
- Feature importance limitations.

### Gradient boosting internals

Explain:

- Additive models.
- Residual fitting.
- Negative gradients.
- Weak learner construction.
- Learning rate.
- Shrinkage.
- Tree depth.
- Regularized objectives.
- First-order derivatives.
- Second-order derivatives.
- Histogram-based splitting.
- Early stopping.
- Overfitting control.

Explain the mathematical and implementation differences between XGBoost, LightGBM and CatBoost.

Do not describe every gradient boosting implementation as identical.

### Algorithm comparison

For every supervised algorithm, compare:

- Training complexity.
- Inference complexity.
- Memory usage.
- Interpretability.
- Scalability.
- Sensitivity to scaling.
- Sensitivity to outliers.
- Handling of missing values.
- Handling of categorical data.
- Hyperparameter sensitivity.
- Data assumptions.
- Suitable dataset size.
- Appropriate production use cases.

---

## PHASE 9 — Unsupervised Machine Learning

### Clustering

Cover:

- Clustering fundamentals.
- Distance-based clustering.
- Density-based clustering.
- Hierarchical clustering.
- K-means.
- K-means++.
- Centroid initialization.
- K-medoids.
- Mini-batch K-means.
- Hierarchical agglomerative clustering.
- Divisive clustering.
- Single linkage.
- Complete linkage.
- Average linkage.
- Ward linkage.
- Dendrograms.
- DBSCAN.
- HDBSCAN.
- OPTICS.
- Mean Shift.
- Gaussian Mixture Models.
- Expectation-Maximization.
- Soft clustering.
- Spectral clustering.

### Dimensionality reduction

Cover:

- Curse of dimensionality.
- Principal Component Analysis.
- Covariance matrix.
- Eigenvectors.
- Explained variance.
- Singular Value Decomposition.
- Truncated SVD.
- Kernel PCA.
- Incremental PCA.
- Independent Component Analysis.
- Non-negative Matrix Factorization.
- t-SNE.
- UMAP.
- Autoencoder-based dimensionality reduction.

Explain that t-SNE and UMAP visualizations must not automatically be interpreted as evidence of true clusters.

### Anomaly detection

Cover:

- Statistical anomaly detection.
- Z-score-based methods.
- Isolation Forest.
- Local Outlier Factor.
- One-Class SVM.
- Robust covariance.
- Reconstruction-error methods.
- Autoencoder anomaly detection.
- Multivariate anomaly detection.
- Time series anomaly detection.
- Threshold selection.

### Association rule learning

Cover:

- Market basket analysis.
- Support.
- Confidence.
- Lift.
- Apriori algorithm.
- FP-Growth.

Provide mathematical derivations, visualizations, from-scratch implementations where educationally useful and real-world applications.

---

## PHASE 10 — Model Evaluation, Optimization and Explainability

### Regression metrics

Cover:

- Mean Absolute Error.
- Mean Squared Error.
- Root Mean Squared Error.
- Mean Squared Logarithmic Error.
- Mean Absolute Percentage Error.
- R-squared.
- Adjusted R-squared.
- Explained variance.
- Residual analysis.
- Metric limitations.

### Classification metrics

Cover:

- Confusion matrix.
- True positives.
- True negatives.
- False positives.
- False negatives.
- Accuracy.
- Balanced accuracy.
- Precision.
- Recall.
- Specificity.
- Sensitivity.
- F1-score.
- F-beta score.
- Macro averaging.
- Micro averaging.
- Weighted averaging.
- ROC curve.
- ROC-AUC.
- Precision-recall curve.
- Average precision.
- Log loss.
- Brier score.
- Matthews correlation coefficient.
- Cohen's kappa.
- Probability calibration.
- Threshold optimization.
- Cost-sensitive evaluation.

### Clustering metrics

Cover:

- Inertia.
- Silhouette score.
- Davies-Bouldin index.
- Calinski-Harabasz index.
- Adjusted Rand Index.
- Normalized Mutual Information.
- External versus internal evaluation.

### Validation techniques

Cover:

- Holdout validation.
- Random train-test split.
- Stratified sampling.
- K-fold cross-validation.
- Stratified K-fold.
- Group K-fold.
- Repeated cross-validation.
- Leave-one-out validation.
- Nested cross-validation.
- Time series cross-validation.
- Walk-forward validation.
- Bootstrapping.
- Confidence intervals for model performance.
- Dataset shift.
- Out-of-distribution evaluation.

### Hyperparameter optimization

Cover:

- Manual tuning.
- Grid search.
- Random search.
- Bayesian optimization.
- Sequential model-based optimization.
- Tree-structured Parzen Estimator.
- Optuna.
- Successive halving.
- Hyperband fundamentals.
- Early stopping.
- Learning curves.
- Validation curves.
- Resource-aware experimentation.

### Model interpretability

Cover:

- Global interpretability.
- Local interpretability.
- Model coefficients.
- Tree feature importance.
- Permutation importance.
- Partial dependence plots.
- Individual conditional expectation.
- SHAP.
- LIME.
- Counterfactual explanations.
- Feature attribution limitations.
- Correlated feature effects.
- Model transparency.

For every metric, provide its mathematical formula, worked numerical example, interpretation and appropriate usage.

Explain why accuracy alone can be misleading for imbalanced classification.

Explain how to select metrics based on actual business costs and requirements.

Never use the test set repeatedly for hyperparameter tuning.

---

## PHASE 11 — Deep Learning

### Neural network fundamentals

Cover:

- Biological inspiration and limitations.
- Artificial neurons.
- Perceptron.
- Multilayer perceptron.
- Inputs.
- Weights.
- Biases.
- Hidden layers.
- Output layers.
- Activation functions.
- Forward propagation.
- Loss calculation.
- Backpropagation.
- Chain rule.
- Gradient computation.
- Computational graphs.
- Automatic differentiation.
- Weight updates.
- Batch training.
- Epochs.
- Iterations.
- Learning rates.
- Training convergence.

### Activation functions

Cover:

- Step function.
- Sigmoid.
- Tanh.
- ReLU.
- Leaky ReLU.
- PReLU.
- ELU.
- GELU.
- SiLU.
- Softmax.

For every activation function, explain:

- Formula.
- Derivative.
- Output range.
- Graph.
- Advantages.
- Disadvantages.
- Gradient behavior.
- Appropriate layer selection.

### Loss functions

Cover:

- Mean squared error.
- Mean absolute error.
- Huber loss.
- Binary cross-entropy.
- Categorical cross-entropy.
- Sparse categorical cross-entropy.
- Negative log-likelihood.
- Hinge loss.
- Focal loss.
- Contrastive loss.
- Triplet loss.
- Dice loss.
- KL divergence-based objectives.

### Neural network optimization

Cover:

- Batch gradient descent.
- SGD.
- Mini-batch gradient descent.
- Momentum.
- RMSProp.
- Adam.
- AdamW.
- Learning rate schedules.
- Warmup.
- Cosine annealing.
- Weight decay.
- Gradient clipping.
- Gradient accumulation.
- Vanishing gradients.
- Exploding gradients.
- Weight initialization.
- Xavier initialization.
- He initialization.
- Batch normalization.
- Layer normalization.
- Group normalization.
- Dropout.
- Early stopping.
- Regularization.

### PyTorch

Cover:

- Tensor creation.
- Tensor operations.
- CPU tensors.
- GPU tensors.
- Device management.
- Autograd.
- Computational graphs.
- torch.nn.
- nn.Module.
- Custom neural network classes.
- Forward method.
- Loss functions.
- Optimizers.
- Dataset.
- DataLoader.
- Training loops.
- Validation loops.
- Evaluation mode.
- no_grad.
- inference mode.
- Model checkpointing.
- Model serialization.
- Mixed precision training.
- GPU memory management.
- Transfer learning.
- Fine-tuning.
- Hooks.
- Profiling.
- Distributed training fundamentals.
- Distributed Data Parallel.
- Fully Sharded Data Parallel concepts.
- Model compilation where supported.

### TensorFlow and Keras

Cover:

- TensorFlow tensors.
- Computational graphs.
- Automatic differentiation.
- GradientTape.
- Sequential API.
- Functional API.
- Model subclassing.
- Layers.
- Losses.
- Optimizers.
- Callbacks.
- tf.data.
- Custom training loops.
- Model checkpointing.
- Transfer learning.
- Model export.
- TensorBoard.
- Distributed training fundamentals.

### Advanced deep learning

Cover:

- Residual connections.
- Skip connections.
- Attention mechanisms.
- Autoencoders.
- Denoising autoencoders.
- Variational autoencoders.
- Generative adversarial networks.
- Generator.
- Discriminator.
- GAN training instability.
- Mode collapse.
- Diffusion model fundamentals.
- Self-supervised learning.
- Contrastive learning.
- Representation learning.
- Knowledge distillation.
- Model pruning.
- Quantization.
- Neural network compression.

Generate implementations from scratch using NumPy for foundational neural networks and gradient calculations.

Then implement equivalent models using PyTorch and TensorFlow where educationally useful.

---

## PHASE 12 — Computer Vision

### Image processing fundamentals

Cover:

- Digital images.
- Pixels.
- Image dimensions.
- RGB.
- Grayscale.
- HSV.
- Color spaces.
- Image normalization.
- Image resizing.
- Interpolation.
- Image transformations.
- Histograms.
- Histogram equalization.
- Thresholding.
- Image filtering.
- Convolution.
- Gaussian blur.
- Median filtering.
- Edge detection.
- Sobel operator.
- Canny edge detection.
- Morphological operations.
- Erosion.
- Dilation.
- Contours.
- Feature detection.
- SIFT and ORB fundamentals.
- OpenCV.
- Pillow.

### Convolutional Neural Networks

Cover:

- Convolution operations.
- Kernels.
- Filters.
- Feature maps.
- Stride.
- Padding.
- Dilation.
- Channels.
- Output dimension calculations.
- Pooling.
- Max pooling.
- Average pooling.
- Receptive fields.
- Flattening.
- Fully connected layers.
- CNN feature hierarchies.
- Depthwise separable convolutions.

### CNN architectures

Cover:

- LeNet.
- AlexNet.
- VGG.
- GoogLeNet.
- Inception.
- ResNet.
- DenseNet.
- MobileNet.
- EfficientNet.
- Modern CNN architectures.

Explain the architectural improvements, parameter counts where verified, computational trade-offs and suitable use cases.

### Image classification

Cover:

- Image datasets.
- Data augmentation.
- Transfer learning.
- Feature extraction.
- Fine-tuning.
- Class imbalance.
- Classification evaluation.
- Error analysis.
- Grad-CAM.

### Object detection

Cover:

- Bounding boxes.
- Intersection over Union.
- Non-maximum suppression.
- Mean Average Precision.
- Region-based CNN architectures.
- R-CNN.
- Fast R-CNN.
- Faster R-CNN.
- SSD.
- YOLO architecture families.
- Anchor-based detection.
- Anchor-free detection.
- DETR.
- Object detection training.
- Annotation formats.
- Dataset preparation.

### Image segmentation

Cover:

- Semantic segmentation.
- Instance segmentation.
- Panoptic segmentation.
- Fully convolutional networks.
- U-Net.
- Mask R-CNN.
- DeepLab fundamentals.
- Dice coefficient.
- Intersection over Union.
- Segmentation losses.

### Advanced computer vision

Cover:

- Vision Transformers.
- Image patch embeddings.
- Self-attention for images.
- Multimodal learning.
- CLIP fundamentals.
- Optical character recognition.
- Object tracking.
- Video analysis.
- Pose estimation.
- Image retrieval.
- Vision-language model fundamentals.
- Image generation.
- Diffusion model applications.

Provide mathematical calculations for convolution output shapes, receptive fields, parameter counts and model evaluation.

Use appropriately licensed datasets and pretrained models.

---

## PHASE 13 — Natural Language Processing

### Text processing fundamentals

Cover:

- Natural language characteristics.
- Text normalization.
- Sentence segmentation.
- Word tokenization.
- Character tokenization.
- Subword tokenization.
- Stopwords.
- Stemming.
- Lemmatization.
- Regular expressions.
- Part-of-speech tagging.
- Named entity recognition.
- Syntax.
- Semantics.
- Language ambiguity.
- Unicode.
- Multilingual text processing.

Explain why preprocessing choices depend on the model and language.

Do not blindly remove punctuation, stopwords or case information.

### Traditional NLP

Cover:

- Bag of Words.
- Count vectorization.
- N-grams.
- TF-IDF.
- Sparse text representations.
- Text classification.
- Sentiment analysis.
- Spam detection.
- Topic modeling.
- Latent Dirichlet Allocation.
- Latent Semantic Analysis.
- Text similarity.
- Cosine similarity.
- Information retrieval fundamentals.

### Word embeddings

Cover:

- Distributed representations.
- Word2Vec.
- CBOW.
- Skip-gram.
- Negative sampling.
- GloVe.
- FastText.
- Static embeddings.
- Contextual embeddings.
- Sentence embeddings.
- Embedding similarity.
- Embedding bias.

### Sequence modeling

Cover:

- Sequential data.
- Recurrent neural networks.
- Hidden states.
- Backpropagation through time.
- Vanishing gradients.
- Exploding gradients.
- Long Short-Term Memory.
- LSTM cell state.
- Forget gate.
- Input gate.
- Candidate memory.
- Output gate.
- Gated Recurrent Units.
- Reset gate.
- Update gate.
- Bidirectional RNNs.
- Bidirectional LSTMs.
- Sequence-to-sequence models.
- Encoder-decoder architecture.
- Teacher forcing.
- Sequence padding.
- Sequence masking.
- Variable-length inputs.

For LSTM and GRU, derive every gate equation and demonstrate a numerical forward-pass example.

### Attention and Transformers

Cover:

- Problems with recurrent architectures.
- Attention mechanisms.
- Query.
- Key.
- Value.
- Scaled dot-product attention.
- Self-attention.
- Cross-attention.
- Multi-head attention.
- Attention masks.
- Causal masking.
- Positional encoding.
- Learned position embeddings.
- Rotary positional embeddings.
- Residual connections.
- Layer normalization.
- Feed-forward networks.
- Encoder architecture.
- Decoder architecture.
- Encoder-decoder architecture.
- Transformer training.
- Transformer inference.
- Attention complexity.
- Efficient attention concepts.

Study the original Attention Is All You Need paper and explain its architecture in detail.

### Transformer-based NLP models

Cover:

- BERT.
- Masked language modeling.
- GPT-style decoder models.
- Autoregressive language modeling.
- T5.
- RoBERTa.
- DistilBERT.
- Multilingual models.
- Sentence Transformers.
- Transfer learning.
- Fine-tuning.
- Token classification.
- Sequence classification.
- Question answering.
- Summarization.
- Translation.

### NLP projects

Include:

- Sentiment analysis.
- Spam detection.
- News classification.
- Language identification.
- Character-level LSTM language identification.
- Named entity recognition.
- Text summarization.
- Semantic search.
- Multilingual document classification.

For language identification, cover multiple writing systems, character-level tokenization, data imbalance, near-duplicate leakage, sequence lengths, unknown characters and low-confidence predictions.

---

## PHASE 14 — Time Series Forecasting and Recommendation Systems

### Time series fundamentals

Cover:

- Temporal data.
- Time indexing.
- Trend.
- Seasonality.
- Cyclic behavior.
- Noise.
- Stationarity.
- Autocorrelation.
- Partial autocorrelation.
- Time series decomposition.
- Differencing.
- Lag features.
- Rolling statistics.
- Expanding windows.
- Temporal feature engineering.
- Temporal data leakage.

### Classical forecasting

Cover:

- Naive forecasting.
- Seasonal naive forecasting.
- Moving averages.
- Exponential smoothing.
- Holt's method.
- Holt-Winters method.
- AR models.
- MA models.
- ARMA.
- ARIMA.
- SARIMA.
- SARIMAX.
- Prophet fundamentals.
- Forecast uncertainty.
- Prediction intervals.

### Machine learning forecasting

Cover:

- Lag-based regression.
- Tree-based forecasting.
- Gradient boosting for forecasting.
- Multi-step forecasting.
- Direct forecasting.
- Recursive forecasting.
- Multi-output forecasting.

### Deep learning forecasting

Cover:

- RNN forecasting.
- LSTM forecasting.
- GRU forecasting.
- Temporal convolutional networks.
- Attention-based forecasting.
- Transformer forecasting models.

Explain appropriate walk-forward validation, rolling-origin evaluation and forecasting metrics.

### Recommendation systems

Cover:

- Popularity-based recommendations.
- Content-based filtering.
- Collaborative filtering.
- User-user similarity.
- Item-item similarity.
- Matrix factorization.
- Singular Value Decomposition.
- Implicit feedback.
- Explicit feedback.
- Alternating Least Squares.
- Cold-start problem.
- Hybrid recommenders.
- Candidate generation.
- Ranking.
- Two-tower architectures.
- Embedding-based retrieval.
- Approximate nearest-neighbor search.
- Recommendation diversity.
- Novelty.
- Coverage.
- Precision at K.
- Recall at K.
- Mean Average Precision.
- Mean Reciprocal Rank.
- NDCG.
- Offline and online recommendation evaluation.

Generate realistic forecasting and recommendation projects with correctly separated evaluation datasets.

---

## PHASE 15 — Generative AI and Large Language Models

### Generative AI fundamentals

Cover:

- Discriminative models.
- Generative models.
- Language modeling.
- Autoregressive generation.
- Encoder models.
- Decoder models.
- Encoder-decoder models.
- Foundation models.
- Pretraining.
- Transfer learning.
- Instruction tuning.
- Alignment fundamentals.

### LLM internals

Cover:

- Tokenization.
- Byte Pair Encoding.
- WordPiece.
- Unigram tokenization.
- Vocabulary.
- Token embeddings.
- Context windows.
- Transformer blocks.
- Attention heads.
- Feed-forward networks.
- Normalization.
- Positional representations.
- Model parameters.
- Parameter count.
- Logits.
- Probability distributions.
- Next-token prediction.
- Cross-entropy loss.
- KV cache.
- Prefill phase.
- Decode phase.
- Autoregressive inference.
- Memory consumption.
- Inference latency.
- Throughput.

### Text generation

Cover:

- Greedy decoding.
- Beam search.
- Temperature.
- Top-K sampling.
- Top-P sampling.
- Repetition penalties.
- Stop sequences.
- Structured generation.
- Constrained decoding.
- Output validation.
- Hallucinations.
- Calibration.
- Generation trade-offs.

### Prompt engineering

Cover:

- Instruction design.
- Zero-shot prompting.
- Few-shot prompting.
- Context construction.
- Structured output.
- Prompt templates.
- Task decomposition.
- Tool-use prompting.
- Prompt evaluation.
- Prompt injection.
- Input validation.
- Safe handling of untrusted retrieved text.

Explain when prompting is sufficient and when fine-tuning or retrieval is necessary.

### LLM fine-tuning

Cover:

- Full fine-tuning.
- Supervised fine-tuning.
- Instruction datasets.
- Dataset formatting.
- Parameter-efficient fine-tuning.
- LoRA.
- QLoRA.
- Adapter methods.
- Quantization fundamentals.
- Mixed precision training.
- Gradient accumulation.
- Catastrophic forgetting.
- RLHF fundamentals.
- Direct Preference Optimization.
- Preference datasets.
- Fine-tuning evaluation.
- Training cost estimation.
- GPU memory requirements.

### Embeddings and vector databases

Cover:

- Text embeddings.
- Sentence embeddings.
- Document embeddings.
- Image embeddings.
- Dense vectors.
- Sparse vectors.
- Cosine similarity.
- Dot-product similarity.
- Euclidean distance.
- Vector indexing.
- Exact nearest-neighbor search.
- Approximate nearest-neighbor search.
- HNSW.
- IVF.
- Product quantization.
- FAISS.
- pgvector.
- Vector database architecture.
- Metadata filtering.
- Hybrid search.
- Reranking.

### Retrieval-Augmented Generation

Cover:

- RAG architecture.
- Document ingestion.
- Document parsing.
- Text extraction.
- Chunking.
- Chunk size.
- Chunk overlap.
- Embedding generation.
- Indexing.
- Query processing.
- Semantic retrieval.
- Keyword retrieval.
- Hybrid retrieval.
- Reranking.
- Context construction.
- Prompt assembly.
- Response generation.
- Source attribution.
- Retrieval evaluation.
- Answer evaluation.
- Groundedness.
- Faithfulness.
- Context relevance.
- Retrieval recall.
- Knowledge freshness.
- Access-controlled retrieval.
- RAG security.
- Multi-document reasoning.
- Advanced retrieval strategies.

### AI agents

Cover:

- Tool calling.
- Structured tool arguments.
- Agent workflows.
- State management.
- Workflow graphs.
- Planning fundamentals.
- Memory design.
- Retrieval integration.
- Human-in-the-loop approval.
- Multi-step execution.
- Error recovery.
- Tool permission boundaries.
- Idempotent actions.
- Agent observability.
- Agent evaluation.
- LangGraph.
- LangChain.
- LlamaIndex.

Distinguish deterministic workflows from autonomous agents.

Explain when simpler software architecture is preferable.

### LLM serving and optimization

Cover:

- Local inference.
- Hosted model APIs.
- Model quantization.
- 8-bit quantization.
- 4-bit quantization.
- Batch inference.
- Continuous batching.
- KV cache optimization.
- Model parallelism fundamentals.
- GPU utilization.
- Tokens per second.
- Time to first token.
- Inference cost.
- Model routing.
- Caching.
- vLLM or relevant supported serving frameworks.
- Model deployment on AWS.
- Amazon Bedrock.

### LLM evaluation

Cover:

- Exact match.
- BLEU.
- ROUGE.
- BERTScore.
- Task-specific evaluation.
- Human evaluation.
- Pairwise comparison.
- LLM-as-judge limitations.
- Retrieval evaluation.
- Hallucination detection.
- Adversarial evaluation.
- Regression testing.
- Latency measurement.
- Cost measurement.
- Safety evaluation.

Clearly distinguish research claims, actual experiment results and hypothetical examples.

Do not treat generative AI as a replacement for learning classical machine learning.

---

## PHASE 16 — Reinforcement Learning

Cover:

- Agent.
- Environment.
- State.
- Action.
- Reward.
- Policy.
- Return.
- Discount factor.
- Value functions.
- State-value functions.
- Action-value functions.
- Markov property.
- Markov Decision Processes.
- Bellman equations.
- Exploration.
- Exploitation.
- Epsilon-greedy strategies.
- Multi-armed bandits.
- Dynamic programming.
- Policy iteration.
- Value iteration.
- Monte Carlo methods.
- Temporal difference learning.
- SARSA.
- Q-learning.
- Deep Q-Network.
- Experience replay.
- Target networks.
- Double DQN.
- Policy gradient methods.
- REINFORCE.
- Actor-critic methods.
- Advantage estimation.
- PPO fundamentals.
- Offline reinforcement learning.
- Reward shaping.
- Reward hacking.
- Sample efficiency.
- Simulation environments.
- Gymnasium.
- Reinforcement learning evaluation.

For every major algorithm, provide:

- Mathematical foundations.
- Bellman equation derivations where relevant.
- Policy behavior.
- Numerical worked examples.
- Python implementation.
- Training visualizations.
- Limitations.
- Practical environments.
- Reproducible experiments.

Clearly mark reinforcement learning as an advanced specialization rather than an entry-level requirement for all ML Engineers.

---

## PHASE 17 — Model Deployment and Software Engineering

### Machine learning software architecture

Cover:

- Research notebooks versus production applications.
- Modular Python project structure.
- Configuration management.
- Dependency injection fundamentals.
- Separation of concerns.
- Training modules.
- Inference modules.
- Data processing modules.
- Feature transformation modules.
- Model interfaces.
- Error handling.
- Logging.
- Automated testing.
- Reproducible environments.

### Model serialization

Cover:

- Pickle.
- Joblib.
- Framework-native model serialization.
- PyTorch checkpoints.
- Safe model loading.
- ONNX.
- Model portability.
- Model version compatibility.
- Serialization security risks.

Never load untrusted pickle or other executable serialized artifacts.

### API development

Cover:

- HTTP.
- REST APIs.
- JSON.
- FastAPI.
- Flask fundamentals.
- Pydantic.
- Request validation.
- Response validation.
- Prediction endpoints.
- Batch prediction endpoints.
- File upload endpoints.
- Error handling.
- Authentication.
- Authorization.
- API documentation.
- API versioning.
- Health endpoints.
- Readiness endpoints.
- Asynchronous API considerations.
- Rate limiting.

### Model-serving patterns

Cover:

- Online inference.
- Batch inference.
- Streaming inference.
- Real-time inference.
- Asynchronous inference.
- Edge inference.
- CPU inference.
- GPU inference.
- Serverless inference.
- Model servers.
- Request batching.
- Model warmup.
- Cold starts.
- Autoscaling.
- Latency optimization.
- Throughput optimization.
- Model caching.
- Dynamic batching.

### Containerization

Cover:

- Docker fundamentals.
- Dockerfiles.
- Containerizing ML applications.
- Multi-stage builds.
- Docker networking.
- Docker volumes.
- Docker Compose.
- CPU containers.
- GPU containers.
- NVIDIA container runtime concepts.
- Container registries.
- Amazon ECR.
- Image security.
- Kubernetes fundamentals.
- Model deployment on Kubernetes.

### User interfaces

Cover:

- Streamlit.
- Gradio.
- Model demonstration interfaces.
- Prediction forms.
- Result visualization.
- Interactive dashboards.
- Model explanation dashboards.

Generate complete deployment projects including actual model-training code, saved artifacts, inference APIs, tests, Dockerfiles and deployment documentation.

---

## PHASE 18 — MLOps and AWS Machine Learning Engineering

### MLOps fundamentals

Cover:

- ML lifecycle.
- MLOps versus DevOps.
- Experimental ML versus production ML.
- Reproducibility.
- Data versioning.
- Code versioning.
- Model versioning.
- Experiment tracking.
- Model registry.
- Feature stores.
- Model governance.
- Dataset lineage.
- Training pipelines.
- Inference pipelines.
- Continuous integration.
- Continuous delivery.
- Continuous training.
- Automated model validation.

### Experiment tracking

Cover:

- MLflow Tracking.
- Experiments.
- Runs.
- Parameters.
- Metrics.
- Artifacts.
- Model signatures.
- Model registry.
- Model aliases and supported lifecycle mechanisms.
- Model comparison.
- Reproducible experiments.

### Data and model versioning

Cover:

- DVC.
- Dataset tracking.
- Remote storage.
- Pipeline definitions.
- Experiment versioning.
- Dependency tracking.
- Dataset reproducibility.
- Artifact management.
- Model provenance.

### Pipeline orchestration

Cover:

- Apache Airflow.
- DAGs.
- Task dependencies.
- Scheduling.
- Retries.
- Backfills.
- Data validation.
- Pipeline failures.
- Kubeflow fundamentals.
- Managed ML pipelines.
- Automated training workflows.
- Automated evaluation workflows.

### Feature stores

Cover:

- Feature store architecture.
- Offline stores.
- Online stores.
- Feature definitions.
- Feature reuse.
- Point-in-time correctness.
- Feature freshness.
- Feature consistency.
- Training-serving skew.
- Feast fundamentals.
- SageMaker Feature Store.

### Model monitoring

Cover:

- Data drift.
- Covariate shift.
- Label shift.
- Concept drift.
- Prediction drift.
- Model performance degradation.
- Data quality monitoring.
- Missing feature monitoring.
- Feature distribution monitoring.
- Prediction monitoring.
- Statistical drift tests.
- Population Stability Index and limitations.
- Kolmogorov-Smirnov test.
- Ground-truth delay.
- Monitoring without immediate labels.
- False-positive alert handling.
- Prometheus.
- Grafana.
- Evidently or supported alternatives.
- Alerting.
- Retraining triggers.
- Model rollback.
- Shadow deployment.
- Canary deployment.
- A/B testing.
- Champion-challenger evaluation.

### AWS fundamentals

Cover:

- AWS global infrastructure.
- IAM.
- IAM roles.
- Least privilege.
- AWS CLI.
- AWS SDK for Python.
- Boto3.
- Amazon EC2.
- GPU instances.
- Amazon S3.
- Amazon EBS.
- Amazon EFS.
- Amazon VPC.
- Security groups.
- Private subnets.
- Load balancers.
- AWS Lambda.
- API Gateway.
- Amazon ECR.
- Amazon ECS.
- Amazon EKS.
- AWS CloudWatch.
- AWS CloudTrail.
- AWS KMS.
- AWS Secrets Manager.
- AWS Budgets.

### Amazon SageMaker AI

Cover:

- SageMaker AI architecture.
- Development environments.
- Processing jobs.
- Training jobs.
- Built-in algorithms where supported.
- Custom training containers.
- Distributed training.
- Hyperparameter tuning.
- Model packaging.
- Model deployment.
- Real-time endpoints.
- Serverless inference.
- Asynchronous inference.
- Batch transformation.
- Model Registry.
- Feature Store.
- SageMaker Pipelines.
- Model monitoring capabilities.
- Clarify capabilities.
- Model evaluation.
- Endpoint autoscaling.
- GPU instance selection.
- Training cost optimization.
- Endpoint cost optimization.

Verify the current AWS service names, availability and lifecycle status before generating documentation.

### Amazon Bedrock

Cover:

- Foundation model access.
- Model selection.
- API integration.
- Embeddings.
- Knowledge bases.
- Retrieval-augmented generation.
- Agents and workflows where supported.
- Guardrails.
- Model evaluation.
- Model customization capabilities.
- IAM security.
- Data privacy considerations.
- Inference cost estimation.

### Production MLOps projects

Generate complete tutorials for:

- Automated model training pipelines.
- Data versioning with DVC and Amazon S3.
- Experiment tracking using MLflow.
- Model deployment using FastAPI and Docker.
- Automated testing using GitHub Actions.
- Model registry-based deployment.
- Model monitoring and drift detection.
- Automated retraining with validation gates.
- SageMaker AI training pipelines.
- AWS-hosted inference endpoints.
- Secure RAG deployment using AWS.

Clearly distinguish local learning environments from production architectures.

---

## PHASE 19 — ML System Design and Responsible AI

### ML system design fundamentals

Cover:

- Business problem formulation.
- Converting business problems into ML objectives.
- Functional requirements.
- Non-functional requirements.
- Data requirements.
- Label acquisition.
- Label quality.
- Feature design.
- Baseline selection.
- Model selection.
- Offline evaluation.
- Online evaluation.
- Deployment architecture.
- Feedback loops.
- Monitoring.
- Retraining.
- Model governance.

### Scalable ML architecture

Cover:

- Data ingestion.
- Batch pipelines.
- Streaming pipelines.
- Distributed feature processing.
- Distributed training.
- Data parallelism.
- Model parallelism.
- GPU infrastructure.
- Model compression.
- Inference optimization.
- Feature stores.
- Model registries.
- Load balancing.
- Caching.
- Request routing.
- Autoscaling.
- Fault tolerance.
- High availability.
- Model fallback strategies.
- Training-serving consistency.

### System design case studies

Generate complete ML system designs for:

1. Fraud detection.
2. Recommendation system.
3. Search ranking.
4. Spam classification.
5. Content moderation.
6. Customer churn prediction.
7. Demand forecasting.
8. Dynamic pricing research system.
9. Predictive maintenance.
10. Real-time object detection.
11. Document classification.
12. Multilingual language identification.
13. Semantic search.
14. Enterprise RAG application.
15. Personalization system.
16. Image similarity search.
17. Real-time anomaly detection.
18. Large-scale LLM inference system.

For every case study, include:

- Business objectives.
- Data requirements.
- Feature engineering.
- Model selection.
- Baseline models.
- Training architecture.
- Evaluation metrics.
- Deployment architecture.
- Infrastructure requirements.
- Monitoring.
- Retraining.
- Security.
- Scalability.
- Cost estimation.
- Failure handling.
- Architecture diagrams.
- Engineering trade-offs.

### Responsible AI

Cover:

- Bias.
- Fairness.
- Representation bias.
- Measurement bias.
- Historical bias.
- Selection bias.
- Label bias.
- Fairness metrics.
- Demographic parity.
- Equalized odds.
- Equal opportunity.
- Trade-offs between fairness definitions.
- Model interpretability.
- Transparency.
- Model cards.
- Dataset documentation.
- Privacy.
- Personally identifiable information.
- Differential privacy fundamentals.
- Federated learning fundamentals.
- Data retention.
- Consent.
- Model security.
- Data poisoning.
- Adversarial examples.
- Prompt injection.
- Model extraction risks.
- Memorization risks.
- Human oversight.
- Governance.
- Model risk management.
- Responsible model deployment.

Do not recommend deploying experimental models for high-stakes decisions without appropriate domain validation and human oversight.

---

## PHASE 20 — Capstone Projects and Interview Preparation

Generate at least 25 complete end-to-end machine learning projects.

### Beginner projects

1. House price prediction.
2. Student performance prediction.
3. Customer churn classification.
4. Spam email detection.
5. Customer segmentation.
6. Loan default modeling using an appropriately documented research dataset.

### Intermediate projects

7. Retail demand forecasting.
8. Credit card fraud detection.
9. Product recommendation system.
10. Predictive maintenance system.
11. News article classification.
12. Sentiment analysis system.
13. Character-level multilingual language identification using LSTM.
14. Image classification using CNNs.
15. Document classification using Transformers.

### Advanced projects

16. Real-time object detection.
17. Image segmentation.
18. Semantic document search.
19. Multilingual question answering.
20. Transformer fine-tuning.
21. Enterprise document RAG application.
22. Recommendation system with candidate generation and ranking.
23. Automated MLOps training and deployment pipeline.
24. Model monitoring and retraining platform.
25. Production-oriented ML system deployed using AWS.

Every project must include:

- Business problem.
- Project objectives.
- Dataset sources.
- Dataset licensing.
- Data dictionary.
- Data acquisition.
- Exploratory data analysis.
- Statistical analysis.
- Data cleaning.
- Feature engineering.
- Data splitting strategy.
- Leakage prevention.
- Baseline models.
- Algorithm selection.
- Mathematical foundations.
- Model training.
- Hyperparameter optimization.
- Model evaluation.
- Error analysis.
- Model comparison.
- Explainability.
- Fairness considerations where applicable.
- Reproducibility configuration.
- Complete Python source code.
- Jupyter notebooks.
- Automated tests.
- Model serialization.
- Inference API.
- Architecture diagrams.
- Docker configuration.
- CI/CD pipeline.
- Monitoring configuration.
- Deployment instructions.
- AWS deployment where appropriate.
- Cost considerations.
- Resource cleanup.
- Limitations.
- Future improvements.
- Resume-ready project description.
- Project-specific interview questions.

Do not fabricate accuracy, business impact, performance improvements or production experience.

Use actual experiment results when execution is possible.

Clearly label hypothetical or illustrative results.

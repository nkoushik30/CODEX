# Linear algebra for machine learning

**Priority:** P0 · **Prerequisites:** algebra and functions. **Goal:** understand the shapes and operations used in datasets, neural networks and embeddings so dimension errors and modeling assumptions are visible.

## Scalars, vectors and matrices

A scalar is one number. A vector is an ordered list of numbers with a defined dimension. A matrix is a rectangular array; its shape records rows and columns. In machine learning, a feature vector may represent one example, while a design matrix commonly stores examples by rows and features by columns. Libraries may use different conventions, so write down shape and axis meaning before transforming data.

A vector space provides operations such as addition and scalar multiplication while satisfying algebraic rules. The span of vectors is the set of their linear combinations. Linear independence means no vector in a set can be constructed from the others. These ideas explain rank: rank measures the number of independent directions in a matrix and helps identify redundant features or underdetermined systems.

## Vector operations and geometry

For vectors `x` and `y` of equal dimension, addition is componentwise. The dot product is `x·y = Σ xᵢyᵢ`; it is a scalar that combines magnitude and alignment. If both vectors are nonzero, cosine similarity is `(x·y)/(||x||₂ ||y||₂)`. It compares direction and is widely used for embeddings, but discards magnitude and is not automatically a probability of semantic relevance.

The L2 norm `||x||₂ = sqrt(Σxᵢ²)` measures Euclidean length; L1 norm is `Σ|xᵢ|`. Norm choice affects regularization, distance and optimization. Feature scale matters: a large-scale feature can dominate distance-based methods unless preprocessing is appropriate. Fit scaling parameters on training data only to avoid evaluation leakage.

## Matrices as transformations

Multiplying an `m×n` matrix `A` by an `n`-dimensional vector `x` produces an `m`-dimensional vector `y=Ax`. Each row forms a dot product with `x`. This operation can represent a linear transformation: rotation, projection, scaling, or a learned feature map. Matrix multiplication `A(m×n)B(n×p)` is defined when inner dimensions match and produces `m×p`. It is associative but generally not commutative: `AB` need not equal `BA`.

In a dense neural layer, inputs `X` with shape `(batch, input_features)` multiply weights `W` with a compatible orientation, then add bias and apply a nonlinear activation. Frameworks choose a parameter storage convention; check shapes rather than relying on a memorized orientation. Without nonlinearities, stacked linear layers collapse to one linear transformation, limiting representational power.

```mermaid
flowchart LR
  X[Batch X: B by D] -->|matrix multiply| W[Weights W: D by H]
  W --> Z[Linear outputs Z: B by H]
  X --> Z
  Z --> A[Activation and next layer]
```

The diagram assumes weights shaped `(D,H)` and a bias added per output column. Other libraries may store transposed weights. Batch `B` is not a feature dimension; preserve it through the computation.

## Transpose, inverse and least squares

Transpose swaps matrix axes. A square matrix is invertible only when it has full rank; many useful ML systems are rectangular or singular, so explicitly computing an inverse is usually unnecessary and can be numerically unstable. Linear regression can be framed as minimizing `||Xw-y||₂²`; robust implementations solve a least-squares problem with QR/SVD or iterative methods rather than forming `(XᵀX)⁻¹Xᵀy` directly. Singular Value Decomposition (SVD) decomposes a matrix into orthogonal directions and singular values; it helps reason about rank, compression and ill-conditioning.

Condition number describes sensitivity of a linear system to small input changes. Poorly scaled or nearly dependent columns can produce unstable coefficients. Centering/scaling, regularization, feature redesign or a stable solver may help; the correct choice depends on data and model assumptions.

## Tensors, batches and broadcasting

A tensor generalizes arrays to multiple axes. A color image batch might have axes for batch, height, width and channels; a text batch may include batch, sequence length and embedding width. Axis names are conceptual labels, not encoded in a basic tensor; frameworks often rely on position. Broadcasting allows operations across compatible shapes, but can silently create an unintended result. Inspect shape after every reshape, transpose, stack or broadcast.

For attention, tensors often include batch, heads, sequence positions and head dimension. A shape error may indicate the wrong axes were transposed or mask broadcast incorrectly, not merely a syntax problem. Avoid materializing enormous pairwise matrices when memory grows quadratically with sequence length.

## Practical implementation

A dependency-free example is provided in `../examples/vector_ops.py`. It validates vector dimensions and computes dot products, norms and cosine similarity. Run it with `python vector_ops.py` from its directory. Its tests are in the same example directory. These examples were executed in the available environment, but they are not a substitute for optimized numerical libraries in production.

### Guided task

Implement a matrix-vector product using nested loops. Validate empty/ragged matrices and dimension mismatch; compare to a known tiny answer. Write down shapes before calculating.

### Independent challenge

Given a feature matrix and target vector, explain whether each row is an example or feature, calculate expected shapes for a dense layer and identify a rank-deficient feature case. Propose an evaluation-safe scaling strategy; do not fit the scaler on the test partition.

## Troubleshooting shape and numerical errors

- **Dimension mismatch:** annotate each axis and check the inner matrix dimensions.
- **Unexpected broadcast:** print exact shapes and add explicit reshape/unsqueeze only after defining intended axis semantics.
- **NaN/Inf:** inspect input ranges, division by zero, log of nonpositive values, overflow, mixed precision and exploding gradients.
- **Unstable regression weights:** inspect feature scales/rank/condition; use stable least-squares or regularization.
- **Cosine similarity seems meaningless:** verify embedding version, normalization, domain fit, chunking and retrieval labels; similarity is only a ranking signal.

## Assessment

1. What shape results from multiplying `(32, 10)` by `(10, 4)`?
2. Why is matrix multiplication order important?
3. What information does rank reveal?
4. Why can computing a matrix inverse be unstable?
5. What does cosine similarity ignore?
6. Why must a scaler be fit only on training data?
7. How can broadcasting introduce a silent bug?
8. What is a tensor axis in a batch-sequence-embedding representation?
9. Why do stacked linear layers without nonlinearities remain linear?
10. What does poor conditioning imply?

Solutions: `(32,4)`; multiplication is shape-dependent/noncommutative; rank counts independent directions; inverse amplifies numerical error and may not exist; cosine ignores vector magnitude; test statistics would leak; compatible axes can align unexpectedly; axes label batch, token and feature dimensions; composition of linear maps is linear; small perturbations can cause large solution changes.

## Key revision notes

- Write shape and axis semantics next to every operation.
- Vector dimensions must match for dot products.
- Matrix product inner dimensions must match; output uses outer dimensions.
- Transpose swaps axes; it does not change data values themselves.
- Rank indicates independent directions, not matrix size.
- Norms encode different geometric assumptions.
- Cosine similarity is not a calibrated relevance probability.
- Scaling is learned preprocessing and belongs inside the training pipeline.
- Broadcasting follows shape rules and can be semantically wrong while valid.
- A tensor can encode batch, sequence, channel, head and feature axes.
- Linear layers require nonlinear activations for nonlinear function composition.
- Use stable solvers rather than explicit inverse for least squares.
- Poor conditioning makes solutions sensitive to noise.
- Pairwise attention-like operations can require quadratic memory.
- Validate numerical ranges and finite values, not just shape.

## References and research status

[NumPy linear algebra](https://numpy.org/doc/stable/reference/routines.linalg.html), [PyTorch tensors](https://pytorch.org/docs/stable/tensors.html), and [Dive into Deep Learning linear algebra](https://d2l.ai/chapter_preliminaries/linear-algebra.html). External pages could not be fetched in this pass due to HTTP tunnel 403; versions and claims remain unverified.

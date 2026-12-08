# NumPy fundamentals for Machine Learning

NumPy provides homogeneous n-dimensional arrays and vectorized numerical operations. Array shape and dtype are part of program correctness; broadcasting can be powerful but can also silently create unintended shapes. This chapter covers array construction, indexing, views/copies, broadcasting, reductions, dtype, random generators and numerical validation. The fixture uses NumPy on small arrays and does not benchmark large-scale kernels.

## Shape, dtype and indexing

An ndarray has dimensions, shape, dtype and strides. A batch of N examples with F features often has shape (N,F), but axis meaning is a contract that must be stated. Integer indexing may drop an axis; slicing generally preserves it. Basic slices often produce views sharing memory, while advanced indexing commonly returns copies. Mutating a view can change the original. Use `np.shares_memory` and explicit `.copy()` where ownership matters.

## Broadcasting and reductions

Broadcasting aligns dimensions from the right: dimensions match or one equals 1. A (N,F) matrix plus a (F,) vector broadcasts across rows. Keep dimensions explicit with `keepdims=True` when later operations depend on axes. Reductions should name `axis`; a global mean may leak across samples in preprocessing. Test shapes alongside values. Boolean masks and fancy indexing can allocate arrays.

## Dtypes and numerics

Dtype controls precision, range, memory and operation behavior. Integer arithmetic may overflow; float32 can lose precision relative to float64. Cast intentionally and inspect output dtype. NaN and infinity propagate through many operations; validate with `isfinite`. Avoid exact float equality except exact fixtures; use tolerances and scale-aware comparisons. Do not form large intermediate arrays when chunked/streamed computation fits memory better.

## Randomness and reproducibility

Prefer `numpy.random.default_rng(seed)` and pass Generator explicitly. A fixed seed supports repeatable draws for a given NumPy/algorithm path; it does not guarantee identical behavior across every version, device or parallel execution. Store seeds and package versions. Separate data split randomness from model initialization and augmentation.

The lab verifies broadcasting, axis reductions, view/copy behavior, dtype and deterministic generator use. Tests use a few small exact arrays; they do not establish large-array speed or model correctness. [NumPy ndarray guide](https://numpy.org/doc/stable/user/basics.ndarray.html), [Broadcasting](https://numpy.org/doc/stable/user/basics.broadcasting.html), [Copies and views](https://numpy.org/doc/stable/user/basics.copies.html), [Random Generator](https://numpy.org/doc/stable/reference/random/generator.html).

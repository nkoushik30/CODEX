# TensorFlow and Keras

TensorFlow provides tensor operations, autodiff, device placement and data pipelines. Keras offers model/layer/training APIs; the exact backend, version and execution mode matter. Pin versions and verify behavior on the target accelerator/runtime.

## Model construction and training

A Functional or Sequential model declares layers and tensor shapes. Compile with optimizer, task-aligned loss and metrics; metrics are reported and do not necessarily drive gradients. `fit` handles batching/validation and callbacks, while custom loops provide control at the cost of more responsibility. Keras losses may reduce per-example values differently; check sample weights, masks and distributed reductions. Use logits/loss combinations consistently.

## Data and deployment

`tf.data` pipelines can shuffle, batch, map and prefetch; deterministic ordering and cache placement affect reproducibility and data freshness. Avoid Python callbacks in performance-critical input paths. Track seeds, TensorFlow/CUDA/cuDNN versions, device and nondeterminism. Save model/config/optimizer state needed for resume, and test serialization/version compatibility. Export serving signatures with explicit input schemas; validate input bounds at the serving boundary.

## Evaluation and operations

Separate training and inference modes/behavior; evaluate on data matching deployment, keep the final test untouched, and compare a simple baseline. Monitor latency, memory, numerical errors and input drift in serving. References: [TensorFlow guide](https://www.tensorflow.org/guide), [Keras training with built-in methods](https://keras.io/guides/training_with_built_in_methods/), [tf.data performance](https://www.tensorflow.org/guide/data_performance), [TensorFlow determinism](https://www.tensorflow.org/api_docs/python/tf/config/experimental/enable_op_determinism).

The example defines a compact Keras binary classifier with explicit logits/loss. TensorFlow is not installed in this environment; source syntax is checked, but API execution/training is not claimed.

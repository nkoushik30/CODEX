# Loss Functions for Machine Learning

A loss maps model outputs and targets to an optimization objective. Choose it to match the prediction task and decision costs, and distinguish training loss from evaluation metric. A lower loss is meaningful only under the same data, target, reduction and scale.

## Regression losses

Mean squared error penalizes squared residuals and emphasizes large errors; mean absolute error is more robust to outliers but has a kink at zero. Huber loss is quadratic near zero and linear beyond a chosen delta. Quantile/pinball loss is asymmetric and targets a conditional quantile; it is useful for intervals/forecasting but does not create calibrated coverage automatically. Reduction (sum/mean/weighted) changes gradient scale.

## Classification losses

Binary cross-entropy measures Bernoulli negative log likelihood; use a logits-based stable implementation when available. Multiclass cross-entropy applies negative log likelihood to the target class after softmax in mathematical form, but optimized APIs accept logits. Class weights or focal loss alter the training objective and need validation; they do not automatically yield calibrated probabilities. Label smoothing changes target distributions and can affect calibration.

## Optimization and interpretation

Loss scale affects gradient magnitude, learning rate interactions and comparisons across batches/tasks. Mask missing targets deliberately and normalize by valid elements. Do not optimize a metric using leaked validation labels. Compare loss curves with task metrics and inspect error slices. References: [PyTorch loss functions](https://pytorch.org/docs/stable/nn.html#loss-functions), [scikit-learn model evaluation](https://scikit-learn.org/stable/modules/model_evaluation.html), [Huber 1964](https://doi.org/10.1214/aoms/1177703732), [Pinball loss overview](https://scikit-learn.org/stable/modules/linear_model.html#quantile-regression).

The lab implements stable binary cross-entropy from logits and Huber loss for scalar arrays. Tests check known values, shape mismatch and finiteness; it is not a training loop.

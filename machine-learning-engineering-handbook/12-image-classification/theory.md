# Image classification

Image classification maps an image or image crop to one or more labels. A single-label task commonly trains logits with softmax cross-entropy; a multi-label task uses independent sigmoid probabilities and per-label binary losses. These objectives are not interchangeable: mutually exclusive classes should sum to one probability distribution, while multi-label examples may have several true labels.

## Data and split design

Define label ontology, unknown/ambiguous policy, class hierarchy and annotation instructions before model selection. Split by the strongest dependency unit—patient, video, subject, site or acquisition session—before generating crops or augmentation. Near-duplicate leakage inflates performance. Fit normalization, class weights and threshold selection using training/validation only; freeze the test set until final evaluation. Preserve label prevalence and report counts per split.

## Training and evaluation

Use pretrained backbone only after checking source, license, input normalization, domain gap and pretraining overlap. A common staged procedure trains a new classifier head, then unfreezes selected backbone blocks at lower learning rate. Control seed, sampler, augmentation, optimizer, scheduler, checkpoint selection and early stopping. Evaluate top-1/top-k, per-class precision/recall/F1, confusion matrix and calibration; use macro averages for imbalanced classes and bootstrap confidence intervals at the independent sampling unit. Choose decision thresholds on validation data for the operational cost, then lock them.

## Imbalance, calibration, and operations

Class-weighted loss, balanced sampling and focal loss can change optimization and calibration. Compare them on the same split and report per-class outcomes rather than accuracy alone. Temperature scaling or other calibration is fitted on held-out validation logits. At inference, define resize/crop/color/normalization exactly, batch and timeout behavior, abstention policy, model/version metadata, and drift signals. Low-confidence predictions should route to review or an explicit unknown class when required; they should not silently become confident labels.

## References

- [scikit-learn classification metrics](https://scikit-learn.org/stable/modules/model_evaluation.html#classification-metrics)
- [PyTorch transfer learning tutorial](https://pytorch.org/tutorials/beginner/transfer_learning_tutorial.html)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)


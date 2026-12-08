# Image Segmentation

Segmentation assigns a class to pixels or regions. Semantic segmentation labels every pixel by category; instance segmentation separates individual objects of the same class; panoptic segmentation combines semantic stuff and object instances. Choose the annotation ontology and ignore/void semantics before training; ambiguous boundaries and label policy strongly affect metrics.

## Data and architectures

Masks must align with image geometry through crop/resize/flip and preserve discrete class IDs (nearest-neighbor interpolation for label maps). Split by source subject, scene, slide or video before tiles/crops to prevent leakage. Encoder-decoder models such as U-Net combine downsampled context with high-resolution skip features; DeepLab-style atrous context and transformer-based designs offer alternatives with different memory/latency demands. Output logits are per-pixel/per-class; softmax CE, Dice, focal or combinations address different class imbalance and overlap behavior. Document ignore masks and class weights.

## Metrics and evaluation

Intersection over Union per class = TP/(TP+FP+FN); mean IoU averages specified classes and must disclose absent-class handling. Dice = 2TP/(2TP+FP+FN). Pixel accuracy can conceal small structures; boundary metrics capture contour alignment. Evaluate per class, object size, site and subject, and use group-level confidence intervals. Tile overlap and stitching policy, postprocessing, thresholds and connected-component rules belong to the evaluator/deployment contract.

## Deployment

Measure full-resolution memory, tiling overhead, overlap, stitching seams, throughput and tail latency. Validate coordinate transforms and orientation. Apply calibration/thresholds on validation only; monitor class prevalence, boundary quality, site drift and human-reviewed misses. For medical/scientific settings, distinguish model output from expert decision and document intended use and uncertainty.

## References

- [Torchvision segmentation models](https://pytorch.org/vision/stable/models.html#semantic-segmentation)
- [MONAI metrics](https://monai.readthedocs.io/en/stable/metrics.html)
- [U-Net paper](https://arxiv.org/abs/1505.04597)

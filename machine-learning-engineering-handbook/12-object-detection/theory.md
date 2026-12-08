# Object detection

Object detection predicts a set of classes and localized boxes per image. An annotation is usually `(class, x_min, y_min, x_max, y_max)` in a documented coordinate convention. Validate finite coordinates, image bounds, positive area, class vocabulary, and transform consistency. Split by source subject/site/video before extracting frames or crops to prevent leakage.

## Model families and matching

Two-stage detectors first propose regions then classify/refine boxes (for example, Faster R-CNN). One-stage dense detectors predict classes and boxes over locations/anchors in one path (for example, RetinaNet or YOLO families); anchor-free variants predict centers/distances. Designs trade latency, recall, small-object sensitivity, memory and post-processing cost. Training matches predictions to ground truth using IoU/assignment rules; losses commonly combine classification, box regression and sometimes objectness/centerness. Class imbalance in dense negatives motivates focal-style objectives. Details are implementation/version-specific; compare measured systems rather than paper names alone.

## Evaluation

For boxes A and B, IoU = intersection area / union area. Average precision integrates precision-recall after score sorting and one-to-one matching; report IoU threshold(s), class-wise AP, AP across thresholds (such as AP@[.50:.95]), size bins, max-detections, ignored/crowd handling and evaluator implementation. NMS suppresses overlapping lower-score candidates within class (or according to configured class-aware policy); threshold and candidate limits affect recall/latency. Evaluate on group-held-out data and report confidence intervals at the independent scene/video level.

## Deployment and safety

Track end-to-end preprocessing, resize/letterbox transform inversion, color order, score threshold, NMS, max detections and coordinate rounding. Benchmark device, batch, precision, warmup and p50/p95 latency. Monitor object-size and class distributions, missed-object audits, site/device slices, calibration proxies and drift. For safety use human escalation/coverage limits where recall failures are costly; aggregate metrics do not guarantee critical-object recall.

## References

- [COCO evaluation](https://cocodataset.org/#detection-eval)
- [Torchvision object detection models](https://pytorch.org/vision/stable/models.html#object-detection)
- [Focal Loss paper](https://arxiv.org/abs/1708.02002)

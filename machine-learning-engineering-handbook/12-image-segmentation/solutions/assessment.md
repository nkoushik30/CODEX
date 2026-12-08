# Image Segmentation assessment answer key

1. **Expected answer:** Assigns a category label to each pixel.
2. **Expected answer:** Separates individual object instances and their masks.
3. **Expected answer:** Combines instance objects with semantic stuff regions.
4. **Expected answer:** Intersection over union of predicted and target regions.
5. **Expected answer:** Overlap score equal to twice intersection divided by total predicted plus target size.
6. **Expected answer:** Dominant background class can overwhelm rare object errors.
7. **Expected answer:** Combines high-resolution encoder features with decoder features.
8. **Expected answer:** Preserves discrete label IDs.
9. **Expected answer:** Pixels excluded from loss/metric under defined policy.
10. **Expected answer:** Per-class IoU over specified evaluated classes.
11. **Expected answer:** Prevents correlated crops of same source appearing across train/test.
12. **Expected answer:** Overlap-oriented differentiable objective.
13. **Expected answer:** Measures contour agreement rather than only region overlap.
14. **Expected answer:** Insufficient overlap, inconsistent context or incorrect stitching/blending.
15. **Expected answer:** Per-size/class recall and boundary measures at group held-out level.
16. **Expected answer:** Unequal pixel/class frequency affecting learning and aggregate metrics.
17. **Expected answer:** Dilated convolution expanding receptive field without same stride reduction.
18. **Expected answer:** Same spatial transform and discrete class semantics as image.
19. **Expected answer:** Pixels within image/subject are not independent samples.
20. **Expected answer:** Explicit choice for undefined IoU when a class has no target pixels.
21. **Expected answer:** Measure full-resolution preprocessing, memory, tiling, inference and stitching.
22. **Expected answer:** On validation using operating costs, then lock before test.
23. **Expected answer:** Metric combining recognition and segmentation quality under panoptic matching.
24. **Expected answer:** Pixel count arithmetic only, not learned model performance.
25. **Expected answer:** Population, inputs, output role, limits, human oversight and failure handling.
26. **Expected answer:** Semantic for category pixels, instance for object identities, panoptic for both stuff and instances.
27. **Expected answer:** Apply same geometry to image/mask and use nearest-neighbor for categorical labels.
28. **Expected answer:** Split source patients/scenes before tile generation.
29. **Expected answer:** Compare CE, Dice/focal or combination on class imbalance and boundary behavior; specify ignore mask.
30. **Expected answer:** State class set, absent class handling and averaging.

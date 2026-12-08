# Image Segmentation interview questions and answers

1. **Question:** What is semantic segmentation?
   **Answer:** Assigns a category label to each pixel.

2. **Question:** What is instance segmentation?
   **Answer:** Separates individual object instances and their masks.

3. **Question:** What is panoptic segmentation?
   **Answer:** Combines instance objects with semantic stuff regions.

4. **Question:** What is IoU?
   **Answer:** Intersection over union of predicted and target regions.

5. **Question:** What is Dice?
   **Answer:** Overlap score equal to twice intersection divided by total predicted plus target size.

6. **Question:** Why pixel accuracy misleading?
   **Answer:** Dominant background class can overwhelm rare object errors.

7. **Question:** What is U-Net skip connection for?
   **Answer:** Combines high-resolution encoder features with decoder features.

8. **Question:** Why nearest-neighbor mask resize?
   **Answer:** Preserves discrete label IDs.

9. **Question:** What is ignore mask?
   **Answer:** Pixels excluded from loss/metric under defined policy.

10. **Question:** What does mean IoU average?
   **Answer:** Per-class IoU over specified evaluated classes.

11. **Question:** Why split before tiles?
   **Answer:** Prevents correlated crops of same source appearing across train/test.

12. **Question:** What is Dice loss?
   **Answer:** Overlap-oriented differentiable objective.

13. **Question:** What is boundary metric?
   **Answer:** Measures contour agreement rather than only region overlap.

14. **Question:** What causes tile seams?
   **Answer:** Insufficient overlap, inconsistent context or incorrect stitching/blending.

15. **Question:** How evaluate small structures?
   **Answer:** Per-size/class recall and boundary measures at group held-out level.

16. **Question:** What is class imbalance?
   **Answer:** Unequal pixel/class frequency affecting learning and aggregate metrics.

17. **Question:** What is atrous convolution?
   **Answer:** Dilated convolution expanding receptive field without same stride reduction.

18. **Question:** What must mask augmentation preserve?
   **Answer:** Same spatial transform and discrete class semantics as image.

19. **Question:** Why group confidence interval?
   **Answer:** Pixels within image/subject are not independent samples.

20. **Question:** What is absent-class policy?
   **Answer:** Explicit choice for undefined IoU when a class has no target pixels.

21. **Question:** How profile segmentation?
   **Answer:** Measure full-resolution preprocessing, memory, tiling, inference and stitching.

22. **Question:** When choose threshold?
   **Answer:** On validation using operating costs, then lock before test.

23. **Question:** What is panoptic quality?
   **Answer:** Metric combining recognition and segmentation quality under panoptic matching.

24. **Question:** What does synthetic metric lab establish?
   **Answer:** Pixel count arithmetic only, not learned model performance.

25. **Question:** What should intended use specify?
   **Answer:** Population, inputs, output role, limits, human oversight and failure handling.

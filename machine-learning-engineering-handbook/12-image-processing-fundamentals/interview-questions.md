# Image Processing Fundamentals interview questions and answers

1. **Question:** What is HWC?
   **Answer:** Height, width, channels layout.

2. **Question:** What is CHW?
   **Answer:** Channels, height, width layout.

3. **Question:** What is BGR vs RGB issue?
   **Answer:** Different channel ordering changes color semantics.

4. **Question:** Why normalize pixels?
   **Answer:** Match numerical range/scale expected by model.

5. **Question:** What is center crop?
   **Answer:** Select spatial crop around image center.

6. **Question:** Why split before augmentation?
   **Answer:** Related crops/variants must not leak across evaluation boundaries.

7. **Question:** What is data leakage in images?
   **Answer:** Near duplicate/source group appears in train and validation/test.

8. **Question:** Why note interpolation?
   **Answer:** Resampling changes image content and model input.

9. **Question:** What does EXIF orientation affect?
   **Answer:** Displayed orientation versus stored pixel array orientation.

10. **Question:** What is antialiasing for resize?
   **Answer:** Reduce artifacts when downsampling.

11. **Question:** Why deterministic validation transforms?
   **Answer:** Stable comparable evaluation.

12. **Question:** What is label-preserving augmentation?
   **Answer:** Transformation that keeps target meaning valid.

13. **Question:** Why track alpha channel?
   **Answer:** Transparency must be composited/dropped consistently.

14. **Question:** What dtype commonly stores source pixels?
   **Answer:** uint8.

15. **Question:** What does [0,1] scaling do?
   **Answer:** Divides 0-255 channel values by 255 into float range.

16. **Question:** What is a perceptual hash?
   **Answer:** Compact representation to find visually similar images.

17. **Question:** Why benchmark data pipeline?
   **Answer:** Slow decode/augmentation can starve accelerator.

18. **Question:** What does cache placement affect?
   **Answer:** Whether decoded/random transforms are recomputed or frozen.

19. **Question:** Why keep train/inference transforms aligned?
   **Answer:** Avoid preprocessing distribution mismatch.

20. **Question:** What does lab test?
   **Answer:** Array shape/dtype, crop dimensions and normalized range.

21. **Question:** Does helper decode JPEG?
   **Answer:** No.

22. **Question:** Does it resize with bilinear?
   **Answer:** No.

23. **Question:** What are channel statistics?
   **Answer:** Per-channel mean/scale used for normalization.

24. **Question:** Why split by patient?
   **Answer:** Prevent person-specific near-duplicate leakage.

25. **Question:** What is source provenance?
   **Answer:** Where/when/how image was collected and permitted for use.

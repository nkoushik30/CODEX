# Image Processing Fundamentals assessment answer key

1. **Expected answer:** Height, width, channels layout.
2. **Expected answer:** Channels, height, width layout.
3. **Expected answer:** Different channel ordering changes color semantics.
4. **Expected answer:** Match numerical range/scale expected by model.
5. **Expected answer:** Select spatial crop around image center.
6. **Expected answer:** Related crops/variants must not leak across evaluation boundaries.
7. **Expected answer:** Near duplicate/source group appears in train and validation/test.
8. **Expected answer:** Resampling changes image content and model input.
9. **Expected answer:** Displayed orientation versus stored pixel array orientation.
10. **Expected answer:** Reduce artifacts when downsampling.
11. **Expected answer:** Stable comparable evaluation.
12. **Expected answer:** Transformation that keeps target meaning valid.
13. **Expected answer:** Transparency must be composited/dropped consistently.
14. **Expected answer:** uint8.
15. **Expected answer:** Divides 0-255 channel values by 255 into float range.
16. **Expected answer:** Compact representation to find visually similar images.
17. **Expected answer:** Slow decode/augmentation can starve accelerator.
18. **Expected answer:** Whether decoded/random transforms are recomputed or frozen.
19. **Expected answer:** Avoid preprocessing distribution mismatch.
20. **Expected answer:** Array shape/dtype, crop dimensions and normalized range.
21. **Expected answer:** No.
22. **Expected answer:** No.
23. **Expected answer:** Per-channel mean/scale used for normalization.
24. **Expected answer:** Prevent person-specific near-duplicate leakage.
25. **Expected answer:** Where/when/how image was collected and permitted for use.
26. **Expected answer:** Check rank 3, channel count 3, uint8 dtype and nonempty dimensions.
27. **Expected answer:** Convert uint8 [0,255] to expected float range and apply train/inference same transform.
28. **Expected answer:** Split by original source/patient/video before generating crops or augmentations.
29. **Expected answer:** Define explicit channel conversion/compositing policy before model input.
30. **Expected answer:** Match scale/task tradeoff and document interpolation/antialiasing.

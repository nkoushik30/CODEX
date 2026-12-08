# Convolutional Neural Networks interview questions and answers

1. **Question:** What does convolution weight sharing mean?
   **Answer:** Same kernel weights apply across spatial positions.

2. **Question:** What is kernel size?
   **Answer:** Spatial extent of filter.

3. **Question:** What does stride do?
   **Answer:** Moves filter by larger step, often downsampling.

4. **Question:** What does padding do?
   **Answer:** Adds border values to control output dimensions/boundaries.

5. **Question:** What is dilation?
   **Answer:** Spacing between kernel elements to enlarge receptive field.

6. **Question:** What is receptive field?
   **Answer:** Input spatial area influencing a feature.

7. **Question:** What does pooling do?
   **Answer:** Aggregates/downsamples local feature values.

8. **Question:** What is NCHW?
   **Answer:** Batch, channels, height, width layout.

9. **Question:** What is NHWC?
   **Answer:** Batch, height, width, channels layout.

10. **Question:** Why use adaptive average pooling?
   **Answer:** Produces fixed spatial output size for varying input dimensions.

11. **Question:** What is translation bias?
   **Answer:** Convolution shares local filters across positions.

12. **Question:** Why track feature map shape?
   **Answer:** Spatial sizes/channels determine compute and classifier input.

13. **Question:** What is border effect?
   **Answer:** Padding changes convolution behavior at image edges.

14. **Question:** Why can pooling hurt localization?
   **Answer:** It discards spatial resolution/detail.

15. **Question:** What does BatchNorm do at eval?
   **Answer:** Uses running statistics rather than current batch stats.

16. **Question:** How augment image data?
   **Answer:** Apply plausible label-preserving transforms on training only.

17. **Question:** What is depthwise convolution?
   **Answer:** Spatial convolution per channel followed by mixing strategy.

18. **Question:** What is global average pooling?
   **Answer:** Average each channel across spatial positions.

19. **Question:** Why compare image split sources?
   **Answer:** Avoid near-duplicate/patient/video leakage.

20. **Question:** What does PyTorch Conv2d expect by default?
   **Answer:** NCHW tensors.

21. **Question:** Does syntax compile prove output shape?
   **Answer:** No.

22. **Question:** What does the lab classifier output?
   **Answer:** One logit per class.

23. **Question:** Why use logits?
   **Answer:** Pair with stable cross-entropy loss.

24. **Question:** What is FLOP estimate useful for?
   **Answer:** Rough compute comparison, not latency guarantee.

25. **Question:** What remains unvalidated?
   **Answer:** Runtime tensor shape/gradient and training performance.

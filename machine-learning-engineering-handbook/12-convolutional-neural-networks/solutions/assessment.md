# Convolutional Neural Networks assessment answer key

1. **Expected answer:** Same kernel weights apply across spatial positions.
2. **Expected answer:** Spatial extent of filter.
3. **Expected answer:** Moves filter by larger step, often downsampling.
4. **Expected answer:** Adds border values to control output dimensions/boundaries.
5. **Expected answer:** Spacing between kernel elements to enlarge receptive field.
6. **Expected answer:** Input spatial area influencing a feature.
7. **Expected answer:** Aggregates/downsamples local feature values.
8. **Expected answer:** Batch, channels, height, width layout.
9. **Expected answer:** Batch, height, width, channels layout.
10. **Expected answer:** Produces fixed spatial output size for varying input dimensions.
11. **Expected answer:** Convolution shares local filters across positions.
12. **Expected answer:** Spatial sizes/channels determine compute and classifier input.
13. **Expected answer:** Padding changes convolution behavior at image edges.
14. **Expected answer:** It discards spatial resolution/detail.
15. **Expected answer:** Uses running statistics rather than current batch stats.
16. **Expected answer:** Apply plausible label-preserving transforms on training only.
17. **Expected answer:** Spatial convolution per channel followed by mixing strategy.
18. **Expected answer:** Average each channel across spatial positions.
19. **Expected answer:** Avoid near-duplicate/patient/video leakage.
20. **Expected answer:** NCHW tensors.
21. **Expected answer:** No.
22. **Expected answer:** One logit per class.
23. **Expected answer:** Pair with stable cross-entropy loss.
24. **Expected answer:** Rough compute comparison, not latency guarantee.
25. **Expected answer:** Runtime tensor shape/gradient and training performance.
26. **Expected answer:** Use floor((input+2*padding-dilation*(kernel-1)-1)/stride+1) per spatial axis.
27. **Expected answer:** Preserve or reduce dimensions intentionally and inspect border behavior.
28. **Expected answer:** Transpose axes explicitly and validate framework input convention.
29. **Expected answer:** Stack layers, increase kernel/stride or use dilation while tracking resolution/cost.
30. **Expected answer:** Preserve resolution/use suitable stride or multiscale features and evaluate by size.

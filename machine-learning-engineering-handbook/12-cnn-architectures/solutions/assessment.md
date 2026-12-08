# CNN Architectures assessment answer key

1. **Expected answer:** Early compact CNN for digit recognition.
2. **Expected answer:** Deeper GPU-trained ReLU CNN with augmentation/dropout on large-scale vision.
3. **Expected answer:** Repeated small 3x3 convolutions in simple stages.
4. **Expected answer:** Parallel branches with bottlenecks for multiple receptive-field scales.
5. **Expected answer:** Identity shortcut enables residual learning and gradient paths.
6. **Expected answer:** Each layer receives concatenated prior features.
7. **Expected answer:** Depthwise spatial filter followed by pointwise channel mixing.
8. **Expected answer:** Depth, width and input resolution together.
9. **Expected answer:** Modernized convolutional architecture incorporating recent design practices.
10. **Expected answer:** Classifier head, input channels, variant and implementation.
11. **Expected answer:** Approximate arithmetic operation count.
12. **Expected answer:** No, hardware/kernel/memory effects matter.
13. **Expected answer:** Initialization/provenance affects performance and reproducibility.
14. **Expected answer:** Network portion producing representations before task head.
15. **Expected answer:** Reuse pretrained model and adapt to new task.
16. **Expected answer:** Control adaptation and avoid destroying useful representations.
17. **Expected answer:** Device, batch, precision, warmup, synchronization and input size.
18. **Expected answer:** Lower arithmetic but may have poorer hardware utilization.
19. **Expected answer:** Capture objects/features at differing spatial sizes.
20. **Expected answer:** Final layers mapping features to class outputs.
21. **Expected answer:** Architecture score confounded by training budget otherwise.
22. **Expected answer:** No; report variant/head assumptions.
23. **Expected answer:** Torchvision constructors with changed class head.
24. **Expected answer:** No.
25. **Expected answer:** Runtime construction, parameter totals, latency and accuracy.
26. **Expected answer:** VGG stacks small filters simply but is parameter heavy; ResNet adds identity skips for depth.
27. **Expected answer:** Benchmark target device latency/memory; depthwise separable layers reduce compute but hardware kernels matter.
28. **Expected answer:** Parallel receptive fields with bottleneck projections combine multiscale features.
29. **Expected answer:** DenseNet concatenates all prior features (reuse/memory); ResNet sums shortcut (lower activation growth).
30. **Expected answer:** Match compound-scaled model size and resolution to compute/memory budget.

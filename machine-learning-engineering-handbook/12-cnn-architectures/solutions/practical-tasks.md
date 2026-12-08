# CNN Architectures practical task solutions

1. **Expected approach:** VGG stacks small filters simply but is parameter heavy; ResNet adds identity skips for depth.
2. **Expected approach:** Benchmark target device latency/memory; depthwise separable layers reduce compute but hardware kernels matter.
3. **Expected approach:** Parallel receptive fields with bottleneck projections combine multiscale features.
4. **Expected approach:** DenseNet concatenates all prior features (reuse/memory); ResNet sums shortcut (lower activation growth).
5. **Expected approach:** Match compound-scaled model size and resolution to compute/memory budget.
6. **Expected approach:** Specify exact model variant, classifier head, input channels and source/version.
7. **Expected approach:** Run warmup/repeated benchmark on deployment hardware with batch/precision and percentile.
8. **Expected approach:** Review domain gap, license, weights, normalization and contamination.
9. **Expected approach:** Replace final layer and train under held-out validation with controlled unfreeze schedule.
10. **Expected approach:** Measure accuracy/cost as higher resolution changes FLOPs/memory and object detail.
11. **Expected approach:** Same dataset/split/augmentation/epochs or compute budget and inference target.
12. **Expected approach:** PyTorch/torchvision missing; syntax check only, no counts or performance verification.

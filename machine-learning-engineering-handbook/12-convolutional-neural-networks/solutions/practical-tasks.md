# Convolutional Neural Networks practical task solutions

1. **Expected approach:** Use floor((input+2*padding-dilation*(kernel-1)-1)/stride+1) per spatial axis.
2. **Expected approach:** Preserve or reduce dimensions intentionally and inspect border behavior.
3. **Expected approach:** Transpose axes explicitly and validate framework input convention.
4. **Expected approach:** Stack layers, increase kernel/stride or use dilation while tracking resolution/cost.
5. **Expected approach:** Preserve resolution/use suitable stride or multiscale features and evaluate by size.
6. **Expected approach:** Aggregate spatial features with fewer dense parameters when spatial localization output is unnecessary.
7. **Expected approach:** Use same channel/range/mean/std in train and inference.
8. **Expected approach:** Pass representative odd/even dimensions and assert output/feature shapes.
9. **Expected approach:** Use transformations plausible for deployment and label preserving.
10. **Expected approach:** Profile feature map sizes, batch, activations and precision on target hardware.
11. **Expected approach:** Hold split/data/metric constant and include simple reference.
12. **Expected approach:** PyTorch absent; syntax validation only for model and test code.

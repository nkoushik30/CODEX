# Computer vision, convolutions and evaluation

Pixels represent intensity or color channels, with shape and dtype tied to decoding. RGB and BGR, channels first and channels last, and numeric scales must match across training and serving. Image resizing changes spatial scale; for categorical segmentation masks use a policy such as nearest-neighbor label preservation. Augmentation should preserve the task label and be learned or applied within the training pipeline. Splitting randomly across frames from the same video or images of the same item can leak scene identity.

A discrete convolution-like operation applies a kernel to local patches. Many neural libraries compute cross-correlation rather than flipping the kernel. For dilation 1 and symmetric padding p, output length is `floor((L+2p−K)/S)+1`. Convolution shares weights spatially. Classification labels whole images. Detection outputs regions and categories with localization metrics such as IoU and AP over thresholds. Segmentation predicts pixel labels or instances. Track class imbalance and preprocessing edge cases. Larger detectors and segmentation networks trade latency, memory and labeling cost against detail.

## Interview and revision

Explain why common image augmentations can invalidate boxes or masks if coordinates and labels are not transformed consistently.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [PyTorch 2.8 autograd mechanics](https://raw.githubusercontent.com/pytorch/pytorch/v2.8.0/docs/source/notes/autograd.rst)

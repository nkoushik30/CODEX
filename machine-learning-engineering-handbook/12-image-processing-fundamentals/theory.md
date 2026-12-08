# Image Processing Fundamentals for Machine Learning

Images are arrays whose meaning depends on layout, dtype, color space, value range and provenance. A model pipeline must preserve those conventions identically at training and inference.

## Representation and transforms

Common layouts are HWC and CHW; RGB and BGR channel order differ across libraries. Integer pixels often use [0,255], while models may expect normalized float ranges or channel-wise mean/std. Verify dtype, shape and finite values. Resize interpolation (nearest, bilinear, bicubic) changes detail; aspect-ratio policy and crop location can change labels. Grayscale, alpha channels, EXIF orientation and color profiles need explicit treatment.

## Augmentation and leakage

Augmentation should preserve label semantics and reflect plausible deployment variation. Apply stochastic augmentation only to training data; validation/test preprocessing must be deterministic and representative. Split by source image, patient, video, session or near-duplicate group before creating crops/augmentations to prevent leakage. For medical/sensitive images, track consent, provenance and retention.

## Quality and performance

Inspect corrupt files, dimensions, class/source imbalance and duplicate content. Cache deterministic transforms only when storage/freshness tradeoffs make sense. Decode and augment efficiently without changing sample distribution. References: [Pillow concepts](https://pillow.readthedocs.io/en/stable/handbook/concepts.html), [torchvision transforms](https://pytorch.org/vision/stable/transforms.html), [scikit-image resize](https://scikit-image.org/docs/stable/api/skimage.transform.html), [TensorFlow image](https://www.tensorflow.org/api_docs/python/tf/image).

The lab validates RGB array shape/dtype/range and performs center crop plus [0,1] scaling with NumPy. It does not decode file formats or evaluate resize interpolation.

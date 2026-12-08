# Convolutional Neural Networks

A convolutional neural network exploits local spatial structure through shared filters. Input convention, padding, stride, dilation and channel count determine output shape and receptive field; verify these explicitly.

## Convolution and pooling

A 2D convolution applies learned kernels over height/width and sums across input channels. Weight sharing reduces parameters relative to dense connectivity but imposes translation-related inductive bias. Padding controls border treatment; stride downsamples; dilation expands spacing/receptive field. Pooling or strided convolution reduces spatial resolution, potentially discarding detail. Depth grows receptive field and representation while increasing compute/memory.

## Training and architecture

Batch/channel/spatial axis order differs across libraries (NCHW vs NHWC). Track shapes through every block. BatchNorm behavior differs between train/eval; residual connections can aid optimization. Augmentation and normalization must match training/inference. Receptive-field design should fit object scale and task resolution. Global average pooling can reduce dense parameter count. References: [CS231n CNN notes](https://cs231n.github.io/convolutional-networks/), [PyTorch Conv2d](https://pytorch.org/docs/stable/generated/torch.nn.Conv2d.html), [TensorFlow Conv2D](https://www.tensorflow.org/api_docs/python/tf/keras/layers/Conv2D), [ResNet](https://arxiv.org/abs/1512.03385).

The lab sketches a PyTorch CNN with explicit NCHW input and adaptive pooling. PyTorch is absent, so syntax is checked but tensor shapes/gradients are not runtime-validated.

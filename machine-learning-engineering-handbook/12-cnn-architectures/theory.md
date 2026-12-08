# CNN Architectures

CNN architectures evolved by improving depth, gradient flow, feature reuse, compute efficiency and multiscale representation. Parameter counts vary by implementation, class head, input channels and classifier inclusion; treat reported figures as approximate and cite the exact variant.

| Family | Architectural idea | Typical tradeoff/use |
|---|---|---|
| LeNet-5 | Early conv/pooling stack | Small digit recognition; compact historical baseline |
| AlexNet | Deeper GPU-trained ReLU CNN, augmentation/dropout | Landmark large-scale image classification; large dense head |
| VGG-16/19 | Repeated 3x3 convolutions | Simple and transferable, but high parameter/memory cost |
| GoogLeNet/Inception | Parallel multi-scale branches with bottlenecks | Efficient feature diversity; more complex topology |
| ResNet | Identity skip connections | Enables deep optimization; common classification/backbone baseline |
| DenseNet | Dense feature concatenation | Feature reuse/gradient flow; activation-memory cost can be high |
| MobileNet | Depthwise-separable convolution | Lower compute/parameters for mobile/edge, accuracy/latency tradeoffs |
| EfficientNet | Compound depth/width/resolution scaling | Balanced scaling under stated compute budget |
| Modern ConvNeXt | Modernized conv design informed by transformer-era practices | Strong general-purpose vision backbone; implementation-size variants differ |

Select architecture against input resolution, latency, memory, data size, deployment hardware and baseline. FLOPs and parameter count do not predict latency alone: kernel support, batch size and memory traffic matter. Report exact weights/pretraining source, classifier head, precision and benchmark conditions. References: [AlexNet](https://papers.nips.cc/paper_files/paper/2012/hash/c399862d3b9d6b76c8436e924a68c45b-Abstract.html), [VGG](https://arxiv.org/abs/1409.1556), [Inception](https://arxiv.org/abs/1409.4842), [ResNet](https://arxiv.org/abs/1512.03385), [DenseNet](https://arxiv.org/abs/1608.06993), [MobileNet](https://arxiv.org/abs/1704.04861), [EfficientNet](https://arxiv.org/abs/1905.11946), [ConvNeXt](https://arxiv.org/abs/2201.03545).

The code sketch uses standard PyTorch model components and selects ResNet-18/50 and MobileNetV3-Large by name. PyTorch/torchvision are absent here, so architecture construction, parameter counts and latency were not executed or independently benchmarked.

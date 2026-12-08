# CNN Architectures interview questions and answers

1. **Question:** What is LeNet associated with?
   **Answer:** Early compact CNN for digit recognition.

2. **Question:** What innovation made AlexNet notable?
   **Answer:** Deeper GPU-trained ReLU CNN with augmentation/dropout on large-scale vision.

3. **Question:** What is VGG design style?
   **Answer:** Repeated small 3x3 convolutions in simple stages.

4. **Question:** What is Inception module?
   **Answer:** Parallel branches with bottlenecks for multiple receptive-field scales.

5. **Question:** What does ResNet skip do?
   **Answer:** Identity shortcut enables residual learning and gradient paths.

6. **Question:** What is DenseNet connection?
   **Answer:** Each layer receives concatenated prior features.

7. **Question:** What does MobileNet depthwise separable mean?
   **Answer:** Depthwise spatial filter followed by pointwise channel mixing.

8. **Question:** What does EfficientNet compound scaling vary?
   **Answer:** Depth, width and input resolution together.

9. **Question:** What is ConvNeXt?
   **Answer:** Modernized convolutional architecture incorporating recent design practices.

10. **Question:** Why parameter count vary?
   **Answer:** Classifier head, input channels, variant and implementation.

11. **Question:** What is FLOPs?
   **Answer:** Approximate arithmetic operation count.

12. **Question:** Does low FLOPs imply low latency?
   **Answer:** No, hardware/kernel/memory effects matter.

13. **Question:** Why specify pretrained weights?
   **Answer:** Initialization/provenance affects performance and reproducibility.

14. **Question:** What is feature backbone?
   **Answer:** Network portion producing representations before task head.

15. **Question:** What is transfer learning?
   **Answer:** Reuse pretrained model and adapt to new task.

16. **Question:** Why fine-tune layers gradually?
   **Answer:** Control adaptation and avoid destroying useful representations.

17. **Question:** What is inference benchmark condition?
   **Answer:** Device, batch, precision, warmup, synchronization and input size.

18. **Question:** What are depthwise conv tradeoffs?
   **Answer:** Lower arithmetic but may have poorer hardware utilization.

19. **Question:** Why use multiscale architecture?
   **Answer:** Capture objects/features at differing spatial sizes.

20. **Question:** What is classifier head?
   **Answer:** Final layers mapping features to class outputs.

21. **Question:** Why compare equal compute?
   **Answer:** Architecture score confounded by training budget otherwise.

22. **Question:** Can literature parameter figures be copied unqualified?
   **Answer:** No; report variant/head assumptions.

23. **Question:** What does lab factory provide?
   **Answer:** Torchvision constructors with changed class head.

24. **Question:** Is PyTorch installed here?
   **Answer:** No.

25. **Question:** What remains unverified?
   **Answer:** Runtime construction, parameter totals, latency and accuracy.

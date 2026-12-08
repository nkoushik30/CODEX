# Object Detection interview questions and answers

1. **Question:** What is object detection?
   **Answer:** Predict object classes and locations, typically bounding boxes.

2. **Question:** What is IoU?
   **Answer:** Intersection area divided by union area for two boxes.

3. **Question:** What is one-stage detector?
   **Answer:** Predicts boxes/classes densely in a single network path.

4. **Question:** What is two-stage detector?
   **Answer:** Generates region proposals then classifies/refines them.

5. **Question:** What does NMS do?
   **Answer:** Suppresses overlapping lower-score detections according to policy.

6. **Question:** What is AP?
   **Answer:** Area/summary of precision-recall under a specified evaluator and matching protocol.

7. **Question:** What is AP50?
   **Answer:** AP using IoU matching threshold 0.50.

8. **Question:** Why report AP@[.50:.95]?
   **Answer:** Summarizes localization quality over multiple IoU thresholds.

9. **Question:** What is focal loss for?
   **Answer:** Reducing domination of easy negatives in dense detection.

10. **Question:** What is anchor matching?
   **Answer:** Assigning predictions/anchors to ground-truth boxes by configured rules.

11. **Question:** What is letterboxing?
   **Answer:** Resize preserving aspect ratio with padding.

12. **Question:** Why invert resize transform?
   **Answer:** Return predicted coordinates to original image system.

13. **Question:** What is class-aware NMS?
   **Answer:** Suppress overlap separately per class.

14. **Question:** How avoid video leakage?
   **Answer:** Split by complete source sequence/camera before frames.

15. **Question:** Why report size bins?
   **Answer:** Aggregate AP hides small-object failure.

16. **Question:** What is max detections setting?
   **Answer:** Cap on predicted candidates retained per image.

17. **Question:** What affects detector latency?
   **Answer:** Network, image size, preprocessing, NMS, device, batch and precision.

18. **Question:** What is box regression loss?
   **Answer:** Objective encouraging predicted coordinates/geometry to match ground truth.

19. **Question:** Why inspect crowd annotations?
   **Answer:** Overlapping objects complicate one-to-one match and ignore rules.

20. **Question:** How handle critical miss cost?
   **Answer:** Set class-specific recall objective, human escalation and risk controls.

21. **Question:** What is score threshold?
   **Answer:** Minimum confidence retained before postprocessing.

22. **Question:** What does AP not establish?
   **Answer:** Reliable subgroup/critical-object recall in deployment.

23. **Question:** Why group confidence intervals?
   **Answer:** Frames or objects within one scene are correlated.

24. **Question:** What is the lab scope?
   **Answer:** Geometry and evaluation arithmetic only; no trained detector.

25. **Question:** What should benchmark record?
   **Answer:** Model/checkpoint, dataset, evaluator, device, precision, input, batch and latency protocol.

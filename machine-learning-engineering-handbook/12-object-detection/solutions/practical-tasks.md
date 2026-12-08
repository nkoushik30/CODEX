# Object Detection practical task solutions

1. **Solution:** Check vocabulary, finite ordered bounds, image size and coordinate convention.
2. **Solution:** Use max-zero intersection and area union; reject degenerate boxes.
3. **Solution:** Compare proposal-based and dense prediction on latency, small-object recall, memory and data scale.
4. **Solution:** Document IoU thresholds, assignment, ignored regions and class handling.
5. **Solution:** State score sorting, one-to-one matching, IoU thresholds, interpolation and max detections.
6. **Solution:** Tune class-aware policy and overlap/score thresholds on validation; measure recall-latency impact.
7. **Solution:** Split by source sequence/camera/subject before frame extraction.
8. **Solution:** Report size-stratified recall/AP and inspect resize/feature resolution.
9. **Solution:** Invert scale and padding transform then clip to original image dimensions.
10. **Solution:** Benchmark identical device, input, batch, precision, preprocessing and warmup.
11. **Solution:** Audit class-specific recall by scene/site and define escalation thresholds.
12. **Solution:** Synthetic geometry tests validate math, not a trained detector or benchmark score.

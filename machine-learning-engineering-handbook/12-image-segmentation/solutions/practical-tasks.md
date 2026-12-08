# Image Segmentation practical task solutions

1. **Solution:** Semantic for category pixels, instance for object identities, panoptic for both stuff and instances.
2. **Solution:** Apply same geometry to image/mask and use nearest-neighbor for categorical labels.
3. **Solution:** Split source patients/scenes before tile generation.
4. **Solution:** Compare CE, Dice/focal or combination on class imbalance and boundary behavior; specify ignore mask.
5. **Solution:** State class set, absent class handling and averaging.
6. **Solution:** Use boundary metric/visual review in addition to region overlap.
7. **Solution:** Document overlap, blending, coordinate transforms and seam checks.
8. **Solution:** Report class/size-stratified recall and ensure resolution preserves pixels.
9. **Solution:** Estimate activation and tile overlap on target resolution/device and profile end-to-end.
10. **Solution:** Resolve ambiguous edges, void regions and inter-rater variation.
11. **Solution:** Select on validation by application costs and lock for test.
12. **Solution:** Synthetic pixel metric tests do not train or validate segmentation model.

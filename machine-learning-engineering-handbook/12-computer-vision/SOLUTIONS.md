# Phase 12 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

IoU `20/(30+50−20)=1/3`. Split by camera and chronological blocks according to whether deployment must transfer to new cameras or future periods on existing cameras. Keep adjacent frames together. Report performance by lighting, occlusion and scale. Compare frame-level metrics and false alerts per time window.

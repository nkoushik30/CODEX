# Phase 11 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use evaluation mode for stochastic/stateful layers and no-gradient or inference mode when appropriate. Compare dataset order and random transforms, fix seeds for exercises, pin framework/device versions, and verify inputs match. Stable outputs are not necessarily bitwise identical across device kernels. Check the actual framework's documented semantics.

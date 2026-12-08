# Attention and Transformers practical task solutions

1. **Solution:** For B,H,L,D, QKᵀ yields B,H,L,L and weights multiply V.
2. **Solution:** Divide by square root of key dimension to control variance/softmax saturation.
3. **Solution:** Block attending to future positions and test future-token perturbation does not change earlier outputs.
4. **Solution:** Exclude padded keys from attention and pad targets from loss.
5. **Solution:** Match architecture/context length and checkpoint tokenizer/config.
6. **Solution:** Account for batch, heads, sequence squared and dtype plus activations.
7. **Solution:** Reuse prior keys/values at autoregressive inference while budgeting cache memory.
8. **Solution:** Inspect optimization/stability and follow architecture implementation.
9. **Solution:** Use encoder, decoder-only or encoder-decoder based on task conditioning.
10. **Solution:** Bucket lengths/pad masks without mixing sample order.
11. **Solution:** Do not treat weights alone as faithful reasoning; validate attribution claim.
12. **Solution:** Dense attention has quadratic pair interaction and finite context.

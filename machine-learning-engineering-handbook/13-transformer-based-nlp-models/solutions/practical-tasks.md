# Transformer-Based NLP Models practical task solutions

1. **Solution:** Choose classification/tagging versus autoregressive generation/conditional mapping requirements.
2. **Solution:** Map original labels to subword pieces, special/pad tokens and ignore index consistently.
3. **Solution:** Split user/source/time groups before chunking and tokenizer/model selection.
4. **Solution:** Compare trainable memory, quality, latency and target base model/license.
5. **Solution:** Measure answer span exactness, unanswerable handling and truncation.
6. **Solution:** Record model/tokenizer, prompt length, output tokens, batch, hardware, precision and tail latency.
7. **Solution:** Set temperature/top-p/max tokens/stop based on task and measure quality/latency.
8. **Solution:** Use RAG for changing retrieved knowledge; fine-tune behavior/style/task, then evaluate grounding separately.
9. **Solution:** Use validation task metric and avoid repeated test inspection.
10. **Solution:** Treat retrieved/user text as untrusted and test instruction-boundary controls.
11. **Solution:** Verify weight, tokenizer, training-data and derivative use terms.
12. **Solution:** Safety testing is scoped evidence and cannot guarantee all outputs.

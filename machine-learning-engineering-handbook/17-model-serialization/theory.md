# Model Serialization

A deployable model artifact includes more than weights: architecture/config, tokenizer/vocabulary, preprocessing, input/output schema, custom code/runtime dependencies and provenance. Serialization and loading are part of the software supply chain. Loading some formats can execute code; never treat an arbitrary model file as inert data.

## Format and compatibility

Choose a format supported by target serving runtime and deployment constraints. Record framework version, ops/custom layers, precision/quantization, architecture and schema. Package or precisely version preprocessing so training and inference behavior matches. Test save/reload round trip on representative and boundary inputs with tolerance defined for numeric differences. Test on actual target runtime/hardware when possible.

## Integrity and provenance

Store immutable artifacts with digest, signature, builder identity, source revision, dependency lock, data/config references, evaluation results and approval. Verify authorized provenance and digest before promotion/loading; checksum alone proves only byte match. Restrict registry write/promotion and download access. Avoid unsafe executable serialization for untrusted artifacts; isolate loading with least privilege and resource bounds.

## Lifecycle

Use immutable version identifiers rather than mutable tags as audit identity. Track model schema consumers, compatibility and deprecation plan. Quantized artifacts require method/calibration metadata and task/subgroup regression tests. On compromise, quarantine by digest, inventory deployed copies, revoke signing authority if needed, restore trusted build and document response.

## References

- [ONNX](https://onnx.ai/)
- [Hugging Face Safetensors](https://huggingface.co/docs/safetensors/index)
- [MLflow Model Registry](https://mlflow.org/docs/latest/ml/model-registry/)
- [SLSA provenance](https://slsa.dev/spec/v1.0/provenance)

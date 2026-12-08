# Python collections, slicing and copying for ML data

**Prerequisite:** [types and control flow](03-types-conversions-operators-and-control-flow.md) and [functions and scope](04-functions-arguments-and-scope.md). **Outcome:** choose containers by ordering, ownership and key semantics, construct a deterministic label vocabulary, and verify that normalization does not share mutable input state. The fixture works on synthetic feature rows without third-party packages.

## Choose the container by the contract

| Container | Order and use | Ownership and failure conditions |
|---|---|---|
| `str` | Text sequence. Preserve units and encoding boundary. | Immutable. Indexing uses Python Unicode code points, not UTF-8 bytes or user-visible graphemes. |
| `list` | Ordered, mutable sequence for incremental collection and traversal. | Items may alias arbitrary objects. Slicing a list produces a new outer list of the same element references. |
| `tuple` | Ordered, immutable outer sequence, suitable for fixed feature vectors and records. | Children can be mutable. A tuple is hashable only if all elements are hashable. |
| `set` | Distinct hashable values and membership or set algebra. | Do not use iterator order as a feature vocabulary. Identity of comparable numeric keys follows equality rules. |
| `dict` | Map hashable keys to values, preserving insertion order. | Updating an existing key retains its position. Equality collisions replace or reuse the same key mapping depending on operation. |

Python list append in CPython is generally amortized constant time, but inserting near the beginning moves subsequent references and takes linear time. Lists can hold objects with different types. That is flexible for ingest but can hide ragged or invalid feature shapes. A dictionary's expected fast membership depends on stable hash/equality and has different worst-case behavior. Python's numeric comparisons consider `True` and `1` equal and their normal hashes compatible, so `{True,1}` has one element. Type-tag the key or reject unexpected bools before aggregation. A tuple that contains a list can't be a dict key because the list is unhashable. Immutable-looking notation alone does not guarantee safe state or hashability.

## Text and sequences

A string slice uses `value[start:stop:step]`; stop is exclusive, omitted bounds depend on the sign of the step, and a negative index counts relative to the end. A zero step raises `ValueError`, an out-of-range direct index raises `IndexError`, and slices generally clip rather than raise for an out-of-range integer bound. `"walk"[1:4:2]` is `"ak"`, and `"A🚀"[1]` is the rocket as one code point. String indexing and slice boundaries do not split encoded UTF-8 payload bytes, because decoded text is a different object from the bytes. A displayed glyph can still contain more than one code point. Declare an encoding when translating between `str` and bytes on I/O boundaries. For a limit in bytes, check encoded length or decoded input constraints deliberately rather than assuming `len(text)` counts bytes.

For features `(3.,0.,2.)`, `features[0::2]` yields `(3.,2.)`. Reversing a sequence with `[::-1]` is a new ordering; it cannot mutate the original. A full slice or conversion of a tuple may reuse identity when safe; do not use identity as a measure of whether the data is detached. If changing a feature schema, persist feature names and selection order alongside trained state. This fixture [rejects an empty projection](../examples/feature_collections.py) because a downstream model contract requires at least one feature. Never reverse or truncate after model training without changing the model input contract.

## Comprehensions, grouping and deterministic encoders

A list comprehension combines iteration, optional filtering and mapping. `[row.sample_id for row in rows if row.label == "walk"]` preserves the iteration order. A set comprehension such as `{row.label for row in rows}` deduplicates label values, and sorting the resulting labels gives a deterministic order independent of row arrival for these ASCII strings. A dict comprehension `{label: column for column,label in enumerate(sorted(labels))}` constructs IDs from that chosen order. Dictionary insertion order does not imply domain sorting. Build the vocabulary on the training population only and persist it for validation and serving. Sorting separately at serving can silently assign a known label a different integer. For an unseen label, choose failure, unknown code or retraining policy explicitly.

For a general dictionary comprehension with duplicate keys, the later mapping wins. That is unsafe for duplicate sample IDs when identical IDs may have conflicting feature vectors. [`deduplicate`](../examples/feature_collections.py) normalizes each row, then `.setdefault` stores the first row and returns it. If the stored normalized value differs, it raises rather than overwrite or silently drop a different sample. In this exercise numerical equality after normalization is the domain policy. Keep a distinct event version or timestamp where two records for one raw key can intentionally differ. The output tuple follows first-seen IDs, while counts and vocabulary are deliberately sorted. Counting cross-run reports should specify either ordering explicitly.

Unpacking has arity. `first, *middle, last = vector` requires at least two elements and stores middle in a new list. User-designed boundaries often know arity or shape. `zip` with default behavior stops at the shortest input. That can conceal a feature count mismatch when pairing a schema with model values. `zip(names,values,strict=True)` raises on a mismatch when iteration reaches it. The [`named_features`](../examples/feature_collections.py) builder also rejects duplicate names before returning a mapping. It assumes values have already passed numeric checks. A `zip` object is an iterator. Validate while consuming it and don't publish partial results before exhaustion if matching lengths are an invariant.

## Shallow copies, deep copies and explicit snapshots

Assignment copies a reference, not an object. A shallow copy creates a new outer collection and leaves children as references to the same objects. Shallow examples `rows[:]`, `list(rows)`, and `dict.copy()` behave at that outer boundary. If each row is another list, appending to the shallow parent's nested row can mutate the original. Deep copy recursively copies objects according to their copy semantics and tracks visited objects with a memo. The memo can preserve multiple paths to the same copied object and break recursive cycles. It does not necessarily make two fields that originally shared one mutable object independent of each other. Not every object supports meaningful deep copy, and custom hooks can define behavior. It can be costly to copy a whole training corpus when all you need is a detached model configuration.

Use explicit immutable data when the contract supports it. `freeze_row` checks an exact known set of dict fields, validates IDs and labels, bounds feature length, rejects bool and nonfinite values, and materializes a tuple of normalized floats. The frozen dataclass has only immutable scalar and tuple-of-float state in this application. `frozen=True` on its own would not protect a mutable child. `vocabulary` and `label_counts` consume validated rows. Calls using the same one-shot iterator twice require a deliberate alternate design or retained rows. The exercise keeps a tuple of unique rows, so the demonstrated counts and vocabulary use the same population. For very large corpora, serialize or partition state using a stable rule, ensure duplicates across partitions are detected or handled, and estimate space based on retained data rather than only raw iteration.

```mermaid
flowchart LR
    Raw[Mutable decoded records] --> Validate[Check fields, labels, shape and numbers]
    Validate --> Freeze[Detached immutable row]
    Freeze --> Dedupe[First-seen ID; conflict rejected]
    Dedupe --> Vocab[Sorted training labels to columns]
    Dedupe --> Projection[Slice selected row features]
```

**Beginner:** inspect `ids`, `counts` and `vocabulary` in `python -m examples.feature_collections`. With `B-1, A-1, B-1`, retained IDs are `B-1, A-1`. **Intermediate:** build a valid scratch row and alter its original feature list after freeze. Its frozen tuple must remain unchanged. Then alter the repeated sample and confirm a conflicting ID fails. **Advanced:** adapt the named-feature pairing and check mismatch before publishing. Experiment with `copy_demo`; deep copy detaches the source list but still preserves shared references between the two copied keys. Run `python -m unittest discover -s tests -v` from the topic directory. All example datasets are synthetic. The label map and feature slice checks do not train a classifier.

Processing cost is O(nf) time for n rows with up to f features under the expected hashing model, and O(uf) retained feature storage for u distinct rows. Sorted vocabulary construction costs O(k log k) for k labels plus the scan. These are algorithmic estimates, not allocator or benchmark results. When debugging, compare raw rows, validated rows, distinct IDs, label memberships and final tensor width. Report aggregate mismatches without dumping private source records. See the [practice tasks](../practical-tasks/collections-and-copying.md), [scenarios](../collection-scenarios.md) and [assessment](../collection-assessment.md).

## Sources

Verified on 2026-12-08 using versioned CPython documentation sources and local tests. [Built-in types](https://github.com/python/cpython/blob/v3.12.14/Doc/library/stdtypes.rst) · [Data structures and comprehensions](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/datastructures.rst) · [Shallow and deep copy](https://github.com/python/cpython/blob/v3.12.14/Doc/library/copy.rst) · [Built-ins including strict zip](https://github.com/python/cpython/blob/v3.12.14/Doc/library/functions.rst)

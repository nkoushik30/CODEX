# Python collections practice

Work from this module's `python-fundamentals` directory with Python 3.12. Use `python -m examples.feature_collections` and `python -m unittest discover -s tests -v`. Keep fixture data synthetic and attempt the independent problems before reading the [solutions](../solutions/collections-and-copying.md).

## String and byte boundaries

**PY-COL-01 · Guided.** Inspect lengths and slices of `"A🚀"` and `"Cafe\u0301"`. Compare `len(text)` and UTF-8 encoded bytes. Build a case-sensitive label and ensure unexpected characters fail the declared label grammar in `freeze_row`.

**PY-COL-02 · Independent.** Implement `short_id(text, limit)` accepting an exact str, nonnegative int limit and returning a prefix within both input code points and a UTF-8 byte ceiling of `limit`. Test `A🚀Z` with 4, 5 and 6 bytes, and empty with 0. Reject invalid Unicode instead of returning partial bytes.

## List, tuple and ownership

**PY-COL-03 · Guided.** Freeze a mutable `features=[1,2,3]`, update the list and inspect the immutable row. Then create a tuple with a nested list and mutate the nested list to see how tuple immutability differs from child state.

**PY-COL-04 · Independent.** Define a validation and snapshot method for grouped features `list[list[int]]`. Output a tuple of tuples of immutable numeric values, preserve empty groups by contract, and reject bool and wrong shape. Prove mutating two dimensions of the caller object does not affect result.

## Set, dict, order and identity

**PY-COL-05 · Guided.** Observe `len({1, True})` and keys in `dict.fromkeys(["z","a","z","b"])`. Use the sample deduplicator to compare run order and sorted label map order. Add a conflicting duplicate with another label.

**PY-COL-06 · Independent.** For an ordered stream of label events, record the first observed timestamp per integer ID regardless of later repeats. Separately detect an ID that occurs with two distinct labels. Choose exact int keys, stable output order and explicit conflict behavior. Test 1 versus `True` as candidate keys.

## Comprehensions and feature mapping

**PY-COL-07 · Guided.** Build `[row.sample_id for row in rows if row.label == "walk"]`, distinct labels via a set comprehension and a sorted vocabulary dict. Compare the output on two differently ordered lists with the same members. Use separate training and hold-out sets.

**PY-COL-08 · Independent.** Build an immutable training label vocabulary and a `lookup` that reserves an explicit unknown ID `-1` for unseen labels. Configure an alternate policy that rejects unknown labels. Verify stable indices across input shuffles and that inference does not alter the vocabulary.

## Slices, unpacking and paired inputs

**PY-COL-09 · Guided.** Apply `slice(None,None,-1)` and `slice(0,None,2)` to `(3.,0.,2.)`. Unpack `first,*mid,last`, then try empty input and a step of zero. Use `zip(..., strict=True)` to demonstrate exactly when a length mismatch is raised.

**PY-COL-10 · Independent.** Implement a named-schema projection of a feature tuple using explicit indices and names. Reject negative or duplicate indices and a mismatch between names and selector count, preserve requested order, and verify output without relying on default zip truncation.

## Copy graphs and pipeline proof

**PY-COL-11 · Guided.** Run `copy_demo` and diagram which references survive a shallow copy and which share a copied child under a deep copy. Observe what happens to a cyclic scratch list after `deepcopy` and avoid attempting to send the cycle to JSON.

**PY-COL-12 · Independent.** Snapshot an experiment configuration with immutable `name` and `features` plus a mutable mapping of label thresholds. Decide what to preserve if two input keys share one nested structure. Compare explicit conversion to immutable data with `deepcopy`; test mutating source after snapshot.

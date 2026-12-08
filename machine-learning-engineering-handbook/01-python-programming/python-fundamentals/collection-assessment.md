# Python collections assessment

Work independently, then use the [answer key](solutions/collection-assessment.md). Re-run a local fixture to verify one copying and one projection result.

## Concepts

1. Choose list, tuple, set and dict for different pipeline roles.
2. What does dictionary insertion order guarantee?
3. Why not use set iteration for vocabulary?
4. Explain hashable versus immutable.
5. Why can `True` collide with 1 in keys?
6. Compare ASCII ID and Unicode display labels.
7. Define stop and step in a slice.
8. Differentiate starred iterable unpacking and named mapping.
9. How do default and strict zip differ?
10. Why do duplicate keys require explicit policy?
11. Explain assignment aliasing versus shallow copy.
12. What does deepcopy memo accomplish?
13. Why is frozen dataclass not sufficient for nested mutable state?
14. Separate training vocabulary and evaluation lookup.
15. What state remains when deduplicating a stream?

## Calculation and prediction

16. Predict `"walk"[1:4:2]`.
17. Compute the number of UTF-8 bytes for `A🚀`.
18. Predict `len({True,1,False,0})`.
19. Predict `list(dict.fromkeys(["z","a","z"]))`.
20. For vector `(4,6,8)`, predict `first,*middle,last`.
21. Predict result of `[1,2][5:]` and `[1,2][5]`.
22. Predict `list(zip(["x","y"],[1]))` and strict zip behavior.
23. `nested=[[1]]; copied=nested.copy(); copied[0].append(2)`. What is `nested`?
24. Predict first-seen IDs when normalized rows with IDs `B,A,B` and equal repeats are processed.
25. With two sorts of labels `rest` and `walk`, produce mapping and state whether first arrival matters.

## Debug

26. A serving batch remaps training vocabulary unexpectedly.
27. Changing a copied nested list changed original label metadata.
28. Default `zip` made malformed data pass.
29. A tuple containing a list cannot sit in a set.
30. A dataset uses duplicate IDs and reports a lower unique count with incompatible rows silently overwritten.

## Design and practical check

31. Specify shape validation for an immutable feature row.
32. Define dedup policy when duplicates represent corrected events.
33. Choose cheap snapshot versus deep copy for a feature model manifest.
34. Explain which values wire formats and persisted map versions must record.
35. Demonstrate a tested invariant covering known labels, expected width and no publication on shape mismatch.

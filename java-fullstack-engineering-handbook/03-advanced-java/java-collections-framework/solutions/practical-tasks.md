# Worked collections practice

1. The fixture uses LinkedHashSet, whose encounter order retains A then B.
2. Map.merge increments values. HashMap gives no stable iteration-order contract, so sort or use an explicit ordered representation for reports.
3. Compare Job.priority then Job.id. The fixture produces increasing order.
4. Equal objects must have equal hash values. Test lookup with a distinct equal key.
5. Changing the key hash/equality fields can leave the entry in the old bucket and prevent ordinary lookup.
6. ArrayList indexed reads are constant-time, middle insertions shift elements. LinkedList index lookup traverses nodes.
7. Collections.unmodifiableList prevents mutation through that reference but reflects backing-list changes.
8. Remove through the active iterator where supported, rather than structurally modifying the collection from another path.
9. Use compute(key, (k, old) -> updatedValue) for an atomic per-key update.
10. Repeated remove/poll yields priority order. The queue iterator is not a sorted traversal.

def commit_offset(current, processed_offset):
    """Store next offset only after the corresponding record is processed."""
    if current < 0 or processed_offset < 0:
        raise ValueError('offsets must be nonnegative')
    return max(current, processed_offset + 1)


def partition_for(key, partition_count):
    if not isinstance(key, bytes) or not key or partition_count < 1:
        raise ValueError('nonempty byte key and positive partition count required')
    # Stable hash avoids Python's process-randomized hash(); production Kafka uses its configured partitioner.
    import hashlib
    value = int.from_bytes(hashlib.sha256(key).digest()[:8], 'big')
    return value % partition_count

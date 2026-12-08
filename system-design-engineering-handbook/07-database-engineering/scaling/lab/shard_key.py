"""Stable deterministic routing helper; not a distributed shard implementation."""
import hashlib


def shard_for(key: str, shard_count: int) -> int:
    if not isinstance(key, str) or not key or shard_count < 1:
        raise ValueError("non-empty key and positive shard count required")
    digest = hashlib.sha256(key.encode("utf-8")).digest()
    return int.from_bytes(digest[:8], "big") % shard_count

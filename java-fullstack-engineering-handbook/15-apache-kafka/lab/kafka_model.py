"""Small deterministic illustration of partition ordering and commit replay."""
from hashlib import sha256

class PartitionedLog:
    def __init__(self, partitions):
        if partitions < 1: raise ValueError("partitions must be positive")
        self.records = [[] for _ in range(partitions)]
    def partition_for(self, key):
        if not key: raise ValueError("key required")
        return int.from_bytes(sha256(key.encode()).digest()[:4], "big") % len(self.records)
    def append(self, key, value):
        p = self.partition_for(key); offset = len(self.records[p])
        self.records[p].append((key, value)); return p, offset
    def read(self, partition, offset): return self.records[partition][offset:]

class ConsumerPosition:
    def __init__(self): self.committed = {}
    def next_offset(self, partition): return self.committed.get(partition, 0)
    def commit_after_effect(self, partition, offset):
        current = self.next_offset(partition)
        if offset < current: raise ValueError("offset cannot move backward")
        self.committed[partition] = offset + 1

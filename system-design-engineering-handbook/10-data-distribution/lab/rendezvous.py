import hashlib


def owner(key, nodes):
    nodes = tuple(nodes)
    if not isinstance(key, str) or not key or not nodes or len(set(nodes)) != len(nodes):
        raise ValueError('nonempty key and unique nonempty node set required')
    if any(not isinstance(node, str) or not node for node in nodes):
        raise ValueError('node names must be nonempty strings')
    def score(node):
        digest = hashlib.blake2b(f'{key}\0{node}'.encode(), digest_size=16).digest()
        return int.from_bytes(digest, 'big')
    return max(nodes, key=score)

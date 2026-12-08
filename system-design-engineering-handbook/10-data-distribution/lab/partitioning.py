"""Small deterministic partition and placement models for the curriculum."""
from rendezvous import owner


def hash_partition(key, partition_count):
    if not isinstance(key, str) or not key:
        raise ValueError("key must be a nonempty string")
    if not isinstance(partition_count, int) or partition_count < 1:
        raise ValueError("partition_count must be positive")
    import hashlib
    digest = hashlib.blake2b(key.encode(), digest_size=8).digest()
    return int.from_bytes(digest, "big") % partition_count


def range_partition(value, upper_bounds):
    """Return the first bucket whose exclusive upper bound exceeds value."""
    if not isinstance(value, (int, float)):
        raise ValueError("value must be numeric")
    bounds = tuple(upper_bounds)
    if any(not isinstance(bound, (int, float)) for bound in bounds):
        raise ValueError("bounds must be numeric")
    if any(left >= right for left, right in zip(bounds, bounds[1:])):
        raise ValueError("bounds must be strictly increasing")
    for index, bound in enumerate(bounds):
        if value < bound:
            return index
    return len(bounds)


def movement_plan(keys, old_nodes, new_nodes):
    """Return (key, old owner, new owner) tuples requiring transfer."""
    old_nodes, new_nodes = tuple(old_nodes), tuple(new_nodes)
    if not old_nodes or not new_nodes:
        raise ValueError("old and new node sets must be nonempty")
    if len(set(old_nodes)) != len(old_nodes) or len(set(new_nodes)) != len(new_nodes):
        raise ValueError("node sets must not contain duplicates")
    moves = []
    for key in keys:
        before = owner(str(key), old_nodes)
        after = owner(str(key), new_nodes)
        if before != after:
            moves.append((key, before, after))
    return moves


def place_replicas(partition, nodes_by_domain, replica_count):
    """Choose at most one node per failure domain, rejecting insufficient domains."""
    if not isinstance(replica_count, int) or replica_count < 1:
        raise ValueError("replica_count must be positive")
    domains = tuple(sorted(nodes_by_domain))
    if len(domains) < replica_count:
        raise ValueError("not enough independent failure domains")
    selected = []
    for domain in domains:
        candidates = tuple(nodes_by_domain[domain])
        if not candidates:
            raise ValueError("each selected failure domain needs a node")
        selected.append((domain, owner(f"{partition}:{domain}", candidates)))
        if len(selected) == replica_count:
            break
    return tuple(selected)

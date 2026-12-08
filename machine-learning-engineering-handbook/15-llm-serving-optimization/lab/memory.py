def kv_cache_bytes(layers,kv_heads,head_dim,tokens,sequences,bytes_per_value):
    vals=(layers,kv_heads,head_dim,tokens,sequences,bytes_per_value)
    if any(v<=0 for v in vals): raise ValueError('all dimensions must be positive')
    return 2*layers*kv_heads*head_dim*tokens*sequences*bytes_per_value

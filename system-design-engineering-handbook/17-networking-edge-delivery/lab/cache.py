def validate_cache_policy(policy):
    if not {'origin_private','tenant_keyed','ttl_seconds','tls'}<=policy.keys(): raise ValueError('cache policy incomplete')
    if policy['ttl_seconds']<0: raise ValueError('TTL must be nonnegative')
    if policy['tenant_keyed'] is not True or policy['tls'] is not True: raise ValueError('tenant isolation and TLS required')
    if policy['origin_private'] is not True: raise ValueError('origin must not bypass edge controls')
    return True

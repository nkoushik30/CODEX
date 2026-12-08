REQUIRED={'digest','nonroot_uid','read_only_root','memory_limit','runtime_identity'}
def validate_runtime(c):
    if not REQUIRED<=c.keys(): raise ValueError('runtime field missing')
    if not str(c['digest']).startswith('sha256:') or c['nonroot_uid']<=0 or c['memory_limit']<=0: raise ValueError('invalid image/runtime bound')
    if c['read_only_root'] is not True or not c['runtime_identity']: raise ValueError('hardening/identity required')
    return True

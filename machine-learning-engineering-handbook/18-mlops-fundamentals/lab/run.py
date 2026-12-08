REQUIRED={'source','data_version','config_hash','environment','artifact_digest','evaluation'}
def validate_run(m):
    if not REQUIRED<=m.keys(): raise ValueError('run metadata incomplete')
    if any(not m[k] for k in REQUIRED): raise ValueError('run metadata cannot be blank')
    if not str(m['artifact_digest']).startswith('sha256:'): raise ValueError('artifact digest required')
    return True

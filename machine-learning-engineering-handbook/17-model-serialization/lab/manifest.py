REQUIRED={'digest','source_revision','runtime','schema_version','evaluation_id','approval'}
def validate_manifest(m):
    if not REQUIRED<=m.keys(): raise ValueError('artifact provenance fields missing')
    if any(not m[k] for k in REQUIRED): raise ValueError('provenance fields must be set')
    if not str(m['digest']).startswith('sha256:'): raise ValueError('digest algorithm must be explicit')
    return True

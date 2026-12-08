REQUIRED={'owner','runtime_identity','non_root','egress_policy','image_digest','audit_enabled'}
def validate_baseline(c):
    missing=REQUIRED-set(c)
    if missing: raise ValueError('missing controls: '+','.join(sorted(missing)))
    if not c['owner'] or not c['runtime_identity'] or not c['image_digest']: raise ValueError('identity and artifact fields must be set')
    if c['non_root'] is not True or c['audit_enabled'] is not True: raise ValueError('nonroot runtime and audit are required')
    if c['egress_policy'] not in ('deny-by-default','allowlist'): raise ValueError('egress must be constrained')
    return True

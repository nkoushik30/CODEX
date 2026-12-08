REQUIRED={'role','owner','state','failure'}
def validate_components(components):
    if not components: raise ValueError('at least one component required')
    for name,detail in components.items():
        missing=REQUIRED-set(detail)
        if not name or missing: raise ValueError(f'{name}: missing {sorted(missing)}')
    return True

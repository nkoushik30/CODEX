REQUIRED={'asset','threat','impact','control','verification','owner'}
def validate_register(rows):
    if not rows: raise ValueError('at least one threat required')
    for index,row in enumerate(rows):
        missing=REQUIRED-set(row)
        if missing: raise ValueError(f'row {index} missing {sorted(missing)}')
        if any(not str(row[key]).strip() for key in REQUIRED): raise ValueError(f'row {index} has empty values')
    return True

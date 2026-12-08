STRIDE={'spoofing','tampering','repudiation','information disclosure','denial of service','elevation of privilege'}
def validate_register(rows):
    if not rows: raise ValueError('threat register must not be empty')
    for row in rows:
        if not {'category','asset','mitigation','owner'} <= row.keys(): raise ValueError('required fields missing')
        if row['category'].lower() not in STRIDE: raise ValueError('unknown STRIDE category')
        if any(not str(row[k]).strip() for k in ('asset','mitigation','owner')): raise ValueError('fields must not be blank')
    return True

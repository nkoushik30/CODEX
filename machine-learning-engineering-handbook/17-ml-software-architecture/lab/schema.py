def validate_features(record,schema):
    if set(record)!=set(schema): raise ValueError('feature names differ from schema')
    for name,kind in schema.items():
        if not isinstance(record[name],kind): raise ValueError('feature type mismatch: '+name)
    return True

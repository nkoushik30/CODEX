REQUIRED=['compile','unit','integration','package','scan','publish','deploy']
def validate_pipeline(stages,artifact_ids):
    if stages!=REQUIRED: raise ValueError('pipeline stages must follow required order')
    if not artifact_ids or len(set(artifact_ids))!=1: raise ValueError('promote same immutable artifact')
    return True

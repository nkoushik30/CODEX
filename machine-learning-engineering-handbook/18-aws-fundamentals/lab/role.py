def validate_role(policy):
    if not {'actions','resources','short_lived'}<=policy.keys(): raise ValueError('role policy incomplete')
    if not policy['actions'] or not policy['resources']: raise ValueError('scope must be explicit')
    if '*' in policy['actions'] or '*' in policy['resources']: raise ValueError('wildcards rejected by fixture')
    if policy['short_lived'] is not True: raise ValueError('temporary identity required')
    return True

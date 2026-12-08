def issues(policy):
    out=[]
    for statement in policy.get('Statement',[]):
        actions=statement.get('Action',[]); actions=[actions] if isinstance(actions,str) else actions
        if '*' in actions: out.append('wildcard action')
        if statement.get('Effect')=='Allow' and statement.get('Principal')=='*': out.append('public principal')
    return out

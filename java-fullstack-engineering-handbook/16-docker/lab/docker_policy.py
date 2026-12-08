def policy_issues(text):
    lines=[x.strip() for x in text.splitlines() if x.strip() and not x.lstrip().startswith('#')]
    issues=[]
    if any(x.upper()=='USER ROOT' for x in lines): issues.append('runs as root')
    if any(x.upper()=='FROM LATEST' or x.upper().endswith(':LATEST') for x in lines if x.upper().startswith('FROM ')): issues.append('mutable latest base')
    if any(x.upper().startswith(('ARG PASSWORD','ARG TOKEN','ENV PASSWORD','ENV TOKEN')) for x in lines): issues.append('credential-like build setting')
    if not any(x.upper().startswith('USER ') for x in lines): issues.append('no explicit runtime user')
    return issues

def validate_claims(claims,issuer,audience,now,required_scopes=()):
    if claims.get('iss')!=issuer: raise ValueError('issuer mismatch')
    aud=claims.get('aud'); aud=[aud] if isinstance(aud,str) else aud
    if not isinstance(aud,list) or audience not in aud: raise ValueError('audience mismatch')
    if not isinstance(claims.get('exp'),(int,float)) or claims['exp']<=now: raise ValueError('expired or missing expiry')
    scopes=set(claims.get('scope','').split())
    if not set(required_scopes)<=scopes: raise ValueError('scope missing')
    return True

from urllib.parse import parse_qsl, urlencode, urlsplit


def cache_key(url, included_query=()):
    parts=urlsplit(url)
    if parts.scheme not in {"http","https"} or not parts.hostname or parts.username or parts.password: raise ValueError("absolute HTTP URL without userinfo required")
    include=set(included_query)
    query=sorted((k,v) for k,v in parse_qsl(parts.query,keep_blank_values=True) if k in include)
    return f"{parts.scheme.lower()}://{parts.netloc.lower()}{parts.path or '/'}"+("?"+urlencode(query) if query else "")

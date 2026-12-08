"""Pure policy helpers; no sockets, HTTP client, or TLS are implemented."""

SAFE_METHODS = frozenset({"GET", "HEAD", "OPTIONS", "TRACE"})
IDEMPOTENT_METHODS = SAFE_METHODS | {"PUT", "DELETE"}
TRANSIENT_STATUSES = frozenset({408, 425, 429, 500, 502, 503, 504})


def is_retryable(method: str, status: int, *, idempotency_key_contract: bool = False) -> bool:
    normalized = method.upper()
    if status not in TRANSIENT_STATUSES:
        return False
    if normalized in IDEMPOTENT_METHODS:
        return True
    return normalized == "POST" and idempotency_key_contract


def status_family(status: int) -> int:
    if not 100 <= status <= 599:
        raise ValueError("status must be in the range 100..599")
    return status // 100


def may_store_shared_cache(*, cache_control: str, has_authorization: bool) -> bool:
    directives = {part.strip().lower() for part in cache_control.split(",")}
    if "no-store" in directives or "private" in directives:
        return False
    if has_authorization and "public" not in directives and "s-maxage" not in directives:
        return False
    return True

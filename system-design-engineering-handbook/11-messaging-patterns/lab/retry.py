def retry_delay(attempt, *, base_seconds=1.0, cap_seconds=60.0, jitter_fraction=0.2, random_value=0.5):
    if attempt < 1 or base_seconds <= 0 or cap_seconds <= 0 or not 0 <= jitter_fraction <= 1 or not 0 <= random_value <= 1:
        raise ValueError('invalid retry configuration')
    raw = min(cap_seconds, base_seconds * (2 ** min(attempt - 1, 60)))
    return min(cap_seconds, raw * (1 - jitter_fraction + 2 * jitter_fraction * random_value))

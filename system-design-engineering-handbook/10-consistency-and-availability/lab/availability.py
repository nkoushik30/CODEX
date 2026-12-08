def monthly_error_budget_minutes(slo, *, days=30):
    if not 0 < slo <= 1 or days <= 0:
        raise ValueError("slo must be in (0, 1] and days positive")
    return (1 - slo) * days * 24 * 60


def series_availability(components):
    values = list(components)
    if not values or any(not 0 <= x <= 1 for x in values):
        raise ValueError("provide component availabilities in [0, 1]")
    result = 1.0
    for value in values:
        result *= value
    return result


def quorum_intersects(replicas, read_quorum, write_quorum):
    if replicas < 1 or not 1 <= read_quorum <= replicas or not 1 <= write_quorum <= replicas:
        raise ValueError("invalid replica/quorum count")
    return read_quorum + write_quorum > replicas

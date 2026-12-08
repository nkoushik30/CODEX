def run_saga(steps):
    """Each step is (forward, compensate); returns result and compensation failures."""
    completed = []
    try:
        for forward, compensate in steps:
            result = forward()
            completed.append((compensate, result))
        return {'status': 'completed', 'compensation_errors': []}
    except Exception as error:
        failures = []
        for compensate, result in reversed(completed):
            try: compensate(result)
            except Exception as compensation_error: failures.append(str(compensation_error))
        return {'status': 'failed', 'error': str(error), 'compensation_errors': failures}

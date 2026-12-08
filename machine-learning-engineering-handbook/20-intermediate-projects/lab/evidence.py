REQUIRED={'data','code','model','features','prompt_or_index','evaluation','monitoring','rollback','owner'}
def ready(e):
    return REQUIRED<=e.keys() and all(e[k] for k in REQUIRED)

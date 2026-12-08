REQUIRED={'intended_use','affected_groups','harm','privacy','human_oversight','appeal','owner','monitoring'}
def validate_review(r):
    if not REQUIRED<=r.keys(): raise ValueError('responsible AI review incomplete')
    if any(not r[k] for k in REQUIRED): raise ValueError('review sections must be set')
    return True

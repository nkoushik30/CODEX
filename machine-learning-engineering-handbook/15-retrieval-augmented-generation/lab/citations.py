def validate_citations(answer_claims,source_ids):
    if any(not isinstance(c,str) or not c.strip() for c in answer_claims): raise ValueError('claims must be nonblank strings')
    known=set(source_ids)
    return [claim for claim in answer_claims if claim not in known]

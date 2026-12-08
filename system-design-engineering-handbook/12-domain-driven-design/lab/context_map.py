def validate_owners(contexts):
    if not contexts: raise ValueError('at least one context required')
    owners={}
    for context,terms in contexts.items():
        if not context or not terms: raise ValueError('context and terms required')
        for term in terms:
            if term in owners and owners[term]!=context:
                raise ValueError(f'ambiguous owner for {term}: {owners[term]}, {context}')
            owners[term]=context
    return owners

def translate(source_context, target_context, value, mapping):
    if source_context==target_context: raise ValueError('translation boundary not needed')
    if value not in mapping: raise KeyError(value)
    return mapping[value]

def recall_at_k(retrieved,relevant,k):
    if k<=0: raise ValueError('k must be positive')
    if not relevant: raise ValueError('relevant set must not be empty')
    return len(set(retrieved[:k]) & set(relevant))/len(set(relevant))
def cosine(a,b):
    if not a or len(a)!=len(b): raise ValueError('vectors must have same nonzero dimension')
    dot=sum(x*y for x,y in zip(a,b)); na=sum(x*x for x in a)**.5; nb=sum(y*y for y in b)**.5
    if na==0 or nb==0: raise ValueError('vectors must be nonzero')
    return dot/(na*nb)

from math import sqrt,exp
def attention(q,keys,values,mask=None):
    if not q or not keys or len(keys)!=len(values) or not values[0] or any(len(x)!=len(q) for x in keys) or any(len(x)!=len(values[0]) for x in values): raise ValueError('incompatible vectors')
    if mask is None: mask=[True]*len(keys)
    if len(mask)!=len(keys) or not any(mask): raise ValueError('invalid mask')
    scores=[sum(a*b for a,b in zip(q,k))/sqrt(len(q)) if keep else float('-inf') for k,keep in zip(keys,mask)]
    mx=max(scores); weights=[0 if s==float('-inf') else exp(s-mx) for s in scores]; z=sum(weights); weights=[w/z for w in weights]
    return weights,[sum(w*v[d] for w,v in zip(weights,values)) for d in range(len(values[0]))]

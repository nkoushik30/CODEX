from math import sqrt
def cosine(a,b):
    if len(a)!=len(b) or not a: raise ValueError('equal nonempty vectors required')
    na=sqrt(sum(x*x for x in a)); nb=sqrt(sum(x*x for x in b))
    return 0.0 if not na or not nb else sum(x*y for x,y in zip(a,b))/(na*nb)
def unseen(scores,seen): return sorted(((item,score) for item,score in scores.items() if item not in seen),key=lambda x:(-x[1],x[0]))

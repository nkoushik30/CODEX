from fnmatch import fnmatchcase

def topic_matches(pattern, key):
    p=pattern.split('.'); k=key.split('.')
    def match(i,j):
        if i==len(p): return j==len(k)
        if p[i]=='#': return match(i+1,j) or (j<len(k) and match(i,j+1))
        return j<len(k) and (p[i]=='*' or p[i]==k[j]) and match(i+1,j+1)
    return match(0,0)

class Delivery:
    def __init__(self): self.acked=False; self.attempts=0
    def deliver(self): self.attempts+=1; return self.attempts
    def ack(self): self.acked=True
    def redeliver(self): return not self.acked

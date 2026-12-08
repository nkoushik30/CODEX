import re, math
TOKEN=re.compile(r'\w+',re.UNICODE)
def tokens(text): return TOKEN.findall(text.lower())
class MultinomialNB:
    def fit(self,documents,labels):
        if len(documents)!=len(labels) or not documents: raise ValueError('nonempty paired examples required')
        self.classes=sorted(set(labels)); self.vocab=set(); self.counts={c:{} for c in self.classes}; self.total={c:0 for c in self.classes}; self.prior={c:labels.count(c)/len(labels) for c in self.classes}
        for doc,y in zip(documents,labels):
            for t in tokens(doc): self.vocab.add(t); self.counts[y][t]=self.counts[y].get(t,0)+1; self.total[y]+=1
        return self
    def predict(self,document):
        if not self.vocab: raise ValueError('fit first')
        words=tokens(document); scored=[]
        for c in self.classes:
            score=math.log(self.prior[c])
            for t in words: score+=math.log((self.counts[c].get(t,0)+1)/(self.total[c]+len(self.vocab)))
            scored.append((score,c))
        return max(scored)[1]

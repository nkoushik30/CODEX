import re, unicodedata
def normalize(text): return re.sub(r'\s+',' ',unicodedata.normalize('NFC',text)).strip()
def simple_tokens(text): return re.findall(r'\w+',normalize(text),flags=re.UNICODE)
def count_features(documents):
    counts={}
    for doc in documents:
        for token in (x.lower() for x in simple_tokens(doc)): counts[token]=counts.get(token,0)+1
    return counts

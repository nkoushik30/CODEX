import base64,json,hashlib
class IdempotencyStore:
    def __init__(self): self.values={}
    def execute(self,key,payload,result):
        digest=hashlib.sha256(json.dumps(payload,sort_keys=True).encode()).hexdigest()
        if key in self.values:
            old_hash,old_result=self.values[key]
            if old_hash!=digest: raise ValueError('key reused with different payload')
            return old_result,False
        self.values[key]=(digest,result); return result,True
def encode_cursor(sort_value,identifier): return base64.urlsafe_b64encode(json.dumps([sort_value,identifier]).encode()).decode()
def decode_cursor(cursor):
    try: value=json.loads(base64.urlsafe_b64decode(cursor).decode())
    except Exception as exc: raise ValueError('invalid cursor') from exc
    if not isinstance(value,list) or len(value)!=2: raise ValueError('invalid cursor')
    return tuple(value)

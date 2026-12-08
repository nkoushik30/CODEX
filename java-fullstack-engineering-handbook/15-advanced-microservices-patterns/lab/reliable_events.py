class LocalStore:
    def __init__(self): self.business={}; self.outbox=[]; self.inbox=set(); self.effects=[]
    def create(self, key, value, event_id):
        if key in self.business: return False
        self.business[key]=value; self.outbox.append({'id':event_id,'value':value,'sent':False}); return True
    def relay(self,event_id):
        row=next(x for x in self.outbox if x['id']==event_id)
        return dict(row)
    def mark_sent(self,event_id):
        next(x for x in self.outbox if x['id']==event_id)['sent']=True
    def consume(self,event):
        if event['id'] in self.inbox: return False
        self.effects.append(event['value']); self.inbox.add(event['id']); return True

def rotation_plan(records,new_key_id):
    if not new_key_id or not records: raise ValueError('key ID and records required')
    ids=[r.get('record_id') for r in records]
    if any(not x for x in ids) or len(ids)!=len(set(ids)): raise ValueError('record IDs must be present and unique')
    if any(not r.get('key_id') for r in records): raise ValueError('every record needs current key ID')
    return [{'record_id':r['record_id'],'from':r['key_id'],'to':new_key_id} for r in records if r['key_id']!=new_key_id]

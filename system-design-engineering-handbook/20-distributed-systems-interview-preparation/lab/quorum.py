def quorum_intersects(replicas,read_quorum,write_quorum):
    if replicas<=0 or not 1<=read_quorum<=replicas or not 1<=write_quorum<=replicas: raise ValueError('invalid quorum sizes')
    return read_quorum+write_quorum>replicas

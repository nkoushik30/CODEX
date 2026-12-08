REQUIRED={'role_arn','image_digest','input_version','output_uri','region'}
def validate_job(job):
    if not REQUIRED<=job.keys(): raise ValueError('job configuration incomplete')
    if any(not job[k] for k in REQUIRED): raise ValueError('job fields must be set')
    if not job['image_digest'].startswith('sha256:'): raise ValueError('pin image digest')
    return True

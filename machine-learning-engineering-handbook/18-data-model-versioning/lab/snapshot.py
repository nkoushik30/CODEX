def validate_snapshot(manifest):
    required={'dataset_id','schema_version','source_revision','transform_revision','content_digest','split_manifest'}
    if not required<=manifest.keys(): raise ValueError('snapshot provenance incomplete')
    if any(not manifest[k] for k in required): raise ValueError('snapshot fields must be set')
    return True

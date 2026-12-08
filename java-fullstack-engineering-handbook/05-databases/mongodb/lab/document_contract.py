"""Application-side checks for a bounded synthetic product document."""


def validate_product(document: dict) -> dict:
    required = {"product_id", "tenant_id", "price_cents", "tags"}
    if not required <= set(document):
        raise ValueError("required product fields are missing")
    if not isinstance(document["product_id"], str) or not document["product_id"]:
        raise ValueError("product_id must be a non-empty string")
    if not isinstance(document["tenant_id"], str) or not document["tenant_id"]:
        raise ValueError("tenant_id must be a non-empty string")
    if type(document["price_cents"]) is not int or document["price_cents"] < 0:
        raise ValueError("price_cents must be a non-negative integer")
    tags = document["tags"]
    if not isinstance(tags, list) or len(tags) > 32 or any(not isinstance(tag, str) for tag in tags):
        raise ValueError("tags must be a list of at most 32 strings")
    return dict(document)

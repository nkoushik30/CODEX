def rule_metrics(transactions, antecedent, consequent):
    rows=[set(row) for row in transactions]
    if not rows or not antecedent or not consequent or antecedent & consequent: raise ValueError("non-empty transactions and disjoint itemsets required")
    support_a=sum(antecedent<=row for row in rows)/len(rows)
    support_c=sum(consequent<=row for row in rows)/len(rows)
    support_both=sum((antecedent|consequent)<=row for row in rows)/len(rows)
    if support_a==0 or support_c==0: return {"support":support_both,"confidence":0.0,"lift":0.0}
    confidence=support_both/support_a
    return {"support":support_both,"confidence":confidence,"lift":confidence/support_c}

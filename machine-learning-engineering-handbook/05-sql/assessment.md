# SQL for Machine Learning Data Work assessment

Answer briefly and state relevant assumptions. The separate [answer key](solutions/assessment.md) gives expected reasoning.

1. What is row grain?
2. How does one-to-many joining change sample weighting?
3. Why does NULL = NULL not evaluate to true in SQL?
4. What turns a left join into effective inner filtering?
5. What is point-in-time correctness?
6. Why is current dimension state unsafe for historical training?
7. What does a window frame control?
8. How can ties make rankings unstable?
9. Why bind query parameters?
10. Why is `SELECT *` risky in feature pipelines?
11. What is data leakage?
12. How can row-count checks expose a bad join?
13. What is the difference between event time and processing time?
14. How should a training split be respected in SQL extracts?
15. How do you make random sampling reproducible?
16. What metadata makes a dataset rebuildable?
17. Why can aggregates leak labels?
18. How can missingness itself be informative?
19. What should be measured for warehouse cost?
20. Why can SQLite plans not predict warehouse performance?
21. How would you test a temporal boundary?
22. What does a uniqueness assertion protect?
23. When is a LEFT JOIN appropriate?
24. How should cohort counts be reported?
25. What evidence supports a claim that a feature is leakage-free?
26. Describe a sound solution for: Write down row grain and candidate primary key for every source and intermediate table.
27. Describe a sound solution for: Measure join cardinality before and after each join in a feature query.
28. Describe a sound solution for: Rewrite a `LEFT JOIN` whose right-side filter currently drops unmatched rows.
29. Describe a sound solution for: Define a point-in-time feature join with validity intervals.
30. Describe a sound solution for: Test SQL NULL semantics for every label and feature filter.

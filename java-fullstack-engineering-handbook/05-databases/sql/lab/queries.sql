SELECT c.customer_id, c.email, COUNT(o.order_id) AS order_count,
       COALESCE(SUM(o.total_cents), 0) AS total_cents
FROM customer c LEFT JOIN purchase_order o ON o.customer_id = c.customer_id
WHERE c.customer_id = ?
GROUP BY c.customer_id, c.email;

WITH ranked AS (
    SELECT order_id, customer_id, total_cents,
           ROW_NUMBER() OVER (PARTITION BY customer_id ORDER BY total_cents DESC, order_id) AS position
    FROM purchase_order
)
SELECT order_id, customer_id, total_cents FROM ranked WHERE position = 1;

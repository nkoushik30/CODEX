"""Small deterministic SQL feature example; SQLite only."""
import sqlite3


def build_daily_features(connection: sqlite3.Connection, start_day: str, end_day: str):
    return connection.execute(
        """SELECT e.user_id, e.day, COUNT(*) AS event_count,
                  SUM(e.amount) AS amount_sum, l.label
           FROM events AS e JOIN labels AS l ON l.user_id = e.user_id
           WHERE e.day >= ? AND e.day < ?
           GROUP BY e.user_id, e.day, l.label
           ORDER BY e.user_id, e.day""",
        (start_day, end_day),
    ).fetchall()

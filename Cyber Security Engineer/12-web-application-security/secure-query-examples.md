# Secure query construction workbook

A database query crosses a trust boundary. If a program concatenates untrusted input into query syntax, the database may interpret input as instructions. Parameter binding keeps the statement structure separate from values. Input validation is still useful for business rules but is not a replacement for parameterization; a WAF is an additional layer, not the code fix.

```mermaid
flowchart LR
  U[User input] --> V[Application validation]
  V --> Q[Fixed query + bound values]
  Q --> D[(Least-privilege database role)]
  D --> L[Audited access]
```

## Java JDBC

```java
String sql = "SELECT id, email FROM users WHERE email = ?";
try (PreparedStatement statement = connection.prepareStatement(sql)) {
    statement.setString(1, email);
    try (ResultSet result = statement.executeQuery()) {
        // Map only fields the caller is authorized to receive.
    }
}
```

The `?` is a value placeholder. The driver sends the value separately, so it cannot redefine the query’s SQL structure. Access control must still ensure the requested record belongs to the caller.

## Python DB-API

```python
cursor.execute(
    "SELECT id, email FROM users WHERE email = %s",
    (email,),
)
```

Placeholder syntax depends on the database driver. Use its documented parameter-binding interface and never interpolate the value into SQL text.

## JavaScript with a parameterized query API

```javascript
const result = await db.query(
  "SELECT id, email FROM users WHERE email = $1",
  [email]
);
```

The placeholder convention is library-specific; consult the selected driver's documentation. Do not assume that every query builder or ORM call is safe in every mode.

## Design review

- Use a database identity with only required operations and row/table scope.
- Apply server-side authorization independently of query parameterization.
- Avoid returning unnecessary personal data.
- Log security-relevant access without logging credentials or sensitive query values.
- Preserve database and application logs if compromise is suspected.

## Workbook tasks

1. Inspect a fictional query-construction example and identify where data and syntax become mixed.
2. Rewrite it with the correct driver parameter syntax and least-privilege data access; explain what the change fixes and what it does not.
3. Read [OWASP SQL Injection Prevention](https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html) and an authorized [PortSwigger SQL injection lab](https://portswigger.net/web-security/sql-injection) before any hands-on training.

package lab;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.DataSource;

public final class AccountRepository {
    private static final String FIND_BALANCE = "SELECT balance FROM account WHERE account_id = ?";
    private final DataSource dataSource;

    public AccountRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public BigDecimal findBalance(long accountId) throws SQLException {
        if (accountId <= 0) throw new IllegalArgumentException("accountId must be positive");
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(FIND_BALANCE)) {
            statement.setLong(1, accountId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next() ? result.getBigDecimal("balance") : null;
            }
        }
    }
}

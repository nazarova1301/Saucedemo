package pages;

import io.qameta.allure.Step;
import utils.SqlQueries;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBPage {
    private final Connection connection;

    public DBPage(Connection connection) {
        this.connection = connection;
    }

    @Step("Возврат значения из первой колонки первой строки таблицы в ответе на SQL-запрос")
    public String getFirstValueName() throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(SqlQueries.SELECT_SQL_FEATURES)) {

            if (rs.next()) {
                return rs.getString(1);
            }
            return null;
        }
    }
}

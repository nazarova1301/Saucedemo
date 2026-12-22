package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import pages.DBPage;
import utils.DataBaseConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class BaseDBTest {
    Connection connection;
    DBPage dbPage;

    @BeforeEach
    public void setUpDB() throws SQLException {
        connection = DataBaseConnection.getConnection();
        dbPage = new DBPage(connection);
    }

    @AfterEach
    public void tearDownDB() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}

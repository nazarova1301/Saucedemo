package tests;

import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DBTest extends BaseDBTest {

    @Test
    public void checkFirstValueName() throws SQLException {
        String firstValueName = dbPage.getFirstValueName();

        assertNotNull(firstValueName, "Первое значение не должно быть null");
        assertFalse(firstValueName.isEmpty(), "Первое значение не должно быть пустым");
    }
}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class AvoidSettingConstantPreparedStatementParametersMultipleTimesTest {
    public static void main(String[] args) throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:h2:mem:test");
        PreparedStatement ps = connection.prepareStatement("SELECT id FROM users WHERE id = ?");
        ps.setInt(1, 42);
        ps.setInt(1, 42); // Noncompliant: setting the same constant parameter more than once
        ps.executeQuery();
        ps.close();
        connection.close();
    }
}

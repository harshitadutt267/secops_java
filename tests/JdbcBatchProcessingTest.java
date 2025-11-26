import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

class User {
    private String name;
    public User(String name) { this.name = name; }
    public String getName() { return name; }
}

public class JdbcBatchProcessingTest {
    public void insertUsersIndividually(Connection connection, List<User> users) throws Exception {
        // BAD: Executes statements one by one in a loop (should trigger the rule)
        for (User user : users) {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO users (name) VALUES (?)");
            ps.setString(1, user.getName());
            ps.executeUpdate();
        }
    }

    public static void main(String[] args) {
        System.out.println("JDBC batch processing test class for vulnerability detection");
    }
}

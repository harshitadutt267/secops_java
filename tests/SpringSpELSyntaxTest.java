import org.springframework.beans.factory.annotation.Value;

public class SpringSpELSyntaxTest {
    // BAD: Invalid SpEL syntax (should trigger the rule)
    @Value("#{user.name}")
    private String userName;

    public static void main(String[] args) {
        System.out.println("Spring SpEL syntax test class for vulnerability detection");
    }
}

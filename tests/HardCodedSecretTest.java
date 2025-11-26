public class HardCodedSecretTest {
    public void badSecret() {
        // Noncompliant: hard-coded secret
        String password = "SuperSecret123";
        String API_KEY = "sk_test_ABC123456789";
        String secret = "mysecretvalue";
        String token = "Bearer sometokenvalue";
    }
    public void goodSecret() {
        // Compliant: secret loaded from environment variable
        String password = System.getenv("DB_PASSWORD");
    }
}

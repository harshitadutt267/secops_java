public class LongTermAccessKeyTest {
    public void badAccessKey() {
        // Noncompliant: hard-coded long-term AWS access keys
        String ACCESS_KEY = "AKIAIOSFODNN7EXAMPLE";
        String SECRET_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";
        String longTermKey = "permanent-key-value";
        String accessKey123 = "accesskey123";
    }
    public void goodAccessKey() {
        // Compliant: use IAM roles or temporary credentials (not checked by this rule)
        // String ACCESS_KEY = System.getenv("AWS_ACCESS_KEY_ID");
    }
}

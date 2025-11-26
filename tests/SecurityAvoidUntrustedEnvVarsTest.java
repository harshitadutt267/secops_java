public class SecurityAvoidUntrustedEnvVarsTest {
    public static void main(String[] args) {
        // Simulate untrusted input
        String userInput = "malicious_value";
        // Noncompliant: setting environment variable from untrusted input
        System.setProperty("ENV_VAR", userInput);
    }
}

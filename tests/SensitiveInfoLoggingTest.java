public class SensitiveInfoLoggingTest {
    public void logSensitiveInfo(String password, String creditCardNumber) {
        // Noncompliant: logging sensitive information
        System.out.println("User password: " + password);
        System.out.println("Credit card number: " + creditCardNumber);
    }
    public void logSafeInfo() {
        // Compliant: no sensitive information
        System.out.println("User logged in");
    }
}

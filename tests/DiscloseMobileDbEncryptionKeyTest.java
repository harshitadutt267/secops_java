public class DiscloseMobileDbEncryptionKeyTest {
    public void badDbKey() {
        // Noncompliant: hard-coded encryption key
        String dbKey = "mySuperSecretKey";
        openDatabase(dbKey);
    }
    public void goodDbKey() {
        // Compliant: key from secure storage (not checked by this rule)
        // String dbKey = getKeyFromSecureStorage();
        // openDatabase(dbKey);
    }
    private void openDatabase(String key) {
        // Dummy method for demonstration
    }
}

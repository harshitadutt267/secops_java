import java.security.KeyStore;

public class NonAuthenticatedKeystoreAccessTest {
    public void loadKeystoreWithoutAuth() throws Exception {
        // Noncompliant: loading keystore with null (no authentication)
        KeyStore keystore = KeyStore.getInstance("AndroidKeyStore");
        keystore.load(null);
    }
    public void loadKeystoreWithAuth(char[] password) throws Exception {
        // Compliant: loading keystore with authentication (not checked by this rule)
        KeyStore keystore = KeyStore.getInstance("AndroidKeyStore");
        keystore.load(new java.io.ByteArrayInputStream(new byte[0]), password);
    }
}

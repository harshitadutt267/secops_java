import androidx.biometric.BiometricPrompt;
import android.content.Context;

public class BiometricWithoutCryptoTest {
    public void badBiometricUsage(Context context) {
        // Noncompliant: Biometric authentication without cryptography
        BiometricPrompt biometricPrompt = new BiometricPrompt(/* ... */);
        biometricPrompt.authenticate();
    }
    public void goodBiometricUsage(Context context) {
        // Compliant: Biometric authentication with cryptography (not checked by this rule)
        // Use BiometricPrompt with Android Keystore for key access
    }
}

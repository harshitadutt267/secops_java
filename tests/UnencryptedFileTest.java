import android.content.Context;
import java.io.FileOutputStream;

public class UnencryptedFileTest {
    public void writeUnencryptedFile(Context context, String secret) throws Exception {
        // Noncompliant: writing sensitive data to unencrypted file
        FileOutputStream fos = context.openFileOutput("data.txt", Context.MODE_PRIVATE);
        fos.write(secret.getBytes());
        fos.close();
    }
    public void writeEncryptedFile(Context context, String secret) throws Exception {
        // Compliant: using encrypted file (not checked by this rule)
        // EncryptedFile encryptedFile = ...;
        // OutputStream os = encryptedFile.openFileOutput();
        // os.write(secret.getBytes());
        // os.close();
    }
}

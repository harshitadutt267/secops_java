import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class UnencryptedMobileDatabaseTest {
    public void openUnencryptedDb(Context context) {
        // Noncompliant: No encryption used
        SQLiteDatabase db = context.openOrCreateDatabase("user.db", Context.MODE_PRIVATE, null);
    }
    public void openEncryptedDb(Context context) {
        // Compliant: Using SQLCipher (not checked by this rule)
        // SQLiteDatabase db = SQLiteDatabase.openOrCreateDatabase("user.db", "strong_password", null);
    }
}

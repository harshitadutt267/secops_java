import java.io.File;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ExtractingArchivesShouldNotLeadToZipSlipVulnerabilitiesTest {
    public static void main(String[] args) throws Exception {
        ZipInputStream zip = null; // Simulated for test
        ZipEntry entry = zip.getNextEntry();
        File targetDir = new File("/tmp/extract");
        // BAD: Vulnerable extraction
        File file = new File(targetDir, entry.getName());
        // ... extraction logic ...
    }
}
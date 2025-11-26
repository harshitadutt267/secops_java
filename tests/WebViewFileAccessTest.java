import android.webkit.WebView;
import android.content.Context;

/**
 * Test class to trigger the security_file_access_webview rule
 * This class contains a WebView configuration that enables file access and should be detected by the scanner
 */
public class WebViewFileAccessTest {
    public void enableFileAccess(Context context) {
        WebView webView = new WebView(context);
        // BAD: Enables file access (should trigger the rule)
        webView.getSettings().setAllowFileAccess(true);
    }

    public static void main(String[] args) {
        System.out.println("WebView file access test class for vulnerability detection");
    }
}

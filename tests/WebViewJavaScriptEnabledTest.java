import android.webkit.WebView;
import android.content.Context;

/**
 * Test class to trigger the security_sensitive_webview_javascript_enabled rule
 * This class contains a WebView configuration that enables JavaScript and should be detected by the scanner
 */
public class WebViewJavaScriptEnabledTest {
    public void enableJavaScript(Context context) {
        WebView webView = new WebView(context);
        // BAD: Enables JavaScript (should trigger the rule)
        webView.getSettings().setJavaScriptEnabled(true);
    }

    public static void main(String[] args) {
        System.out.println("WebView JavaScript enabled test class for vulnerability detection");
    }
}

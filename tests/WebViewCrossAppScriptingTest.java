import android.webkit.WebView;
import android.content.Context;

/**
 * Test class to trigger the security_prevent_cross_app_scripting_webviews rule
 * This class contains insecure WebView configurations that should be detected by the scanner
 */
public class WebViewCrossAppScriptingTest {
    public void insecureWebView(Context context) {
        WebView webView = new WebView(context);
        // BAD: Enables JavaScript
        webView.getSettings().setJavaScriptEnabled(true);
        // BAD: Loads untrusted URL
        webView.loadUrl("http://untrusted.example.com");
        // BAD: Loads arbitrary data
        webView.loadData("<html><body>Test</body></html>", "text/html", "UTF-8");
        // BAD: Adds JavaScript interface
        webView.addJavascriptInterface(new Object(), "insecureInterface");
        // BAD: Allows file access
        webView.getSettings().setAllowFileAccess(true);
        // BAD: Allows content access
        webView.getSettings().setAllowContentAccess(true);
    }

    public static void main(String[] args) {
        System.out.println("WebView cross-app scripting test class for vulnerability detection");
    }
}

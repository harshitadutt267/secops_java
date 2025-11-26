public class ExposingNativeCodeThroughJavascriptInterfacesIsSecuritySensitiveTest {
    public static void main(String[] args) {
        WebView webView = new WebView();
        // BAD: Exposing native code to JavaScript
        webView.addJavascriptInterface(new MyJavaScriptInterface(), "Android");
    }
    // Simulated WebView and interface for test
    static class WebView {
        void addJavascriptInterface(Object obj, String name) {}
    }
    static class MyJavaScriptInterface {}
}
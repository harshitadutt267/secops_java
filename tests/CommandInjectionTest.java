import javax.servlet.http.HttpServletRequest;

public class CommandInjectionTest {
    public void badCommand(HttpServletRequest request) throws Exception {
        // Noncompliant: user input used directly in system command
        String userInput = request.getParameter("cmd");
        Runtime.getRuntime().exec("sh -c " + userInput);
    }
    public void goodCommand(HttpServletRequest request) throws Exception {
        // Compliant: input is sanitized (not checked by this rule)
        // String safeInput = sanitize(request.getParameter("cmd"));
        // Runtime.getRuntime().exec(new String[]{"sh", "-c", safeInput});
    }
}

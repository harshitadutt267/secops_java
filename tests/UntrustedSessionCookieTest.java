import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UntrustedSessionCookieTest {
    public void setSessionCookie(HttpServletRequest request, HttpServletResponse response) {
        // Noncompliant: session cookie from untrusted input
        String sessionId = request.getParameter("sessionId");
        Cookie cookie = new Cookie("JSESSIONID", sessionId);
        response.addCookie(cookie);
    }
    public void setSecureSessionCookie(HttpServletRequest request, HttpServletResponse response) {
        // Compliant: session cookie from server-side session
        String sessionId = request.getSession(true).getId();
        Cookie cookie = new Cookie("JSESSIONID", sessionId);
        response.addCookie(cookie);
    }
}

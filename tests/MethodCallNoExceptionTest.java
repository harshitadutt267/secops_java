public class MethodCallNoExceptionTest {
    public static void main(String[] args) {
        int len = ((String) null).length(); // NullPointerException
    }
}

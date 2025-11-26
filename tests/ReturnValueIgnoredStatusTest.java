public class ReturnValueIgnoredStatusTest {
    public static int doOperation() {
        // Simulate an operation that returns a status code
        return -1; // error
    }

    public static void main(String[] args) {
        // Noncompliant: return value is ignored
        doOperation();
    }
}

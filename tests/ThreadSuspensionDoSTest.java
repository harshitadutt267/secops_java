public class ThreadSuspensionDoSTest {
    public void suspendThreadExample(Thread t, String userInput) {
        // BAD: Suspending a thread based on untrusted input (should trigger the rule)
        if ("suspend".equals(userInput)) {
            t.suspend(); // Deprecated and dangerous
        }
    }
    public static void main(String[] args) {
        Thread t = new Thread(() -> System.out.println("Running thread"));
        new ThreadSuspensionDoSTest().suspendThreadExample(t, "suspend");
    }
}

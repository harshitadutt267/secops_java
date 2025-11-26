public class BugAvoidSetDaemonSetPriorityGetThreadGroupOnVirtualThreadsTest {
    public static void main(String[] args) {
        Thread vThread = Thread.ofVirtual().start(() -> {});
        vThread.setDaemon(true); // Noncompliant
        vThread.setPriority(5); // Noncompliant
        vThread.getThreadGroup(); // Noncompliant
    }
}

public class AvoidSynchronizedCodeVirtualThreadsTest {
    public static void main(String[] args) {
        VirtualThreadExecutor virtualThreadExecutor = new VirtualThreadExecutor();
        virtualThreadExecutor.submit(() -> {
            synchronized (AvoidSynchronizedCodeVirtualThreadsTest.class) {
                // BAD: Synchronized code in virtual thread
            }
        });
    }
    // Simulated executor for test
    static class VirtualThreadExecutor {
        void submit(Runnable r) { r.run(); }
    }
}
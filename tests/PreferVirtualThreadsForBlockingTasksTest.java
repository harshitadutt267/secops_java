public class PreferVirtualThreadsForBlockingTasksTest {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            blockingOperation();
        });
        thread.start();
    }
    static void blockingOperation() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

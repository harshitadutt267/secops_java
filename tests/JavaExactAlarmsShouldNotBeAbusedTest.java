public class JavaExactAlarmsShouldNotBeAbusedTest {
    public static void main(String[] args) {
        AlarmManager alarmManager = new AlarmManager();
        long triggerAtMillis = 1000L;
        PendingIntent pendingIntent = new PendingIntent();
        // BAD: Using setExact (should be avoided unless necessary)
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent);
    }
    // Simulated classes for test
    static class AlarmManager {
        static final int RTC_WAKEUP = 0;
        void setExact(int type, long triggerAtMillis, PendingIntent intent) {}
    }
    static class PendingIntent {}
}
import org.springframework.scheduling.annotation.Scheduled;

public class ScheduledAnnotationNoArgMethodsTest {
    // Noncompliant: @Scheduled on method with argument
    @Scheduled(fixedRate = 1000)
    public void updateStatus(String status) {
        // ...
    }
    // Compliant: @Scheduled on no-arg method (not checked by this rule)
    // @Scheduled(fixedRate = 1000)
    // public void updateStatus() {
    //     // ...
    // }
}

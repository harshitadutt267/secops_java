import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;

// Noncompliant: @Async used in @Configuration class
@Configuration
class AsyncConfig {
    @Async
    public void asyncMethod() {}
}

// Compliant: @Async used in @Component class (should not trigger)
//@Component
//class AsyncComponent {
//    @Async
//    public void asyncMethod() {}
//}

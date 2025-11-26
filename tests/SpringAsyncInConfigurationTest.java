import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;

@Configuration
public class SpringAsyncInConfigurationTest {
    // Noncompliant: @Async used in @Configuration class
    @Async
    public void asyncMethod() {
        // ...
    }

    // Compliant example (not checked by this test):
    // @Component
    // public class AsyncComponent {
    //     @Async
    //     public void asyncMethod() {}
    // }
}

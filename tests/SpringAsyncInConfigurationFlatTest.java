import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;

// Noncompliant: @Async used in @Configuration class
@Configuration
public class AsyncConfig {
    @Async
    public void asyncMethod() {}
}

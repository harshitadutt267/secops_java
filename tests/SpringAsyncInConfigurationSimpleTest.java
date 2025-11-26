import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Async;

@Configuration
public class AsyncConfig {
    
    @Async
    public void doAsyncWork() {
        // This should trigger the rule
    }
}
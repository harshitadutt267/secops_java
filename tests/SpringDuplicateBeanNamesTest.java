import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringDuplicateBeanNamesTest {
    @Bean
    public Object service1() {
        return new Object();
    }
    @Bean
    public Object service2() {
        return new Object();
    }
}

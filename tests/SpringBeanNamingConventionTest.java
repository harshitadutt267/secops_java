import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringBeanNamingConventionTest {
    // Noncompliant: BADNAME violates camelCase convention
    @Bean
    public String BADNAME() {
        return "example";
    }

    // Compliant: goodName follows camelCase convention
    @Bean
    public String goodName() {
        return "example";
    }
}

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class SpringBeanSingletonInvocationTest {
    @Bean
    public Object beanA() {
        return new Object();
    }
    @Bean
    public Object beanB() {
        // BAD: Direct call to beanA() (should trigger the rule)
        return new Object[] { beanA() };
    }
}

import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Qualifier;

public class SpringQualifierOnBeanTest {
    @Bean
    @Qualifier("myBean") // BAD: Should not be used on @Bean methods (should trigger the rule)
    public Object myBean() {
        return new Object();
    }
}

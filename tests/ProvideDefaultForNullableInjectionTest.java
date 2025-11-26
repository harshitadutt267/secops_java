import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProvideDefaultForNullableInjectionTest {
    @Autowired(required = false)
    private SomeService someService; // no default value
}

class SomeService {}

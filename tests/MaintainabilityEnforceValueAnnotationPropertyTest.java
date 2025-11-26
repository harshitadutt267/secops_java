import org.springframework.beans.factory.annotation.Value;

public class MaintainabilityEnforceValueAnnotationPropertyTest {
    @Value("hardcodedValue") // BAD: Not a property or SpEL
    private String value;
}
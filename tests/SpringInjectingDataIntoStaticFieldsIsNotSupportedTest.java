import org.springframework.beans.factory.annotation.Autowired;

public class SpringInjectingDataIntoStaticFieldsIsNotSupportedTest {
    @Autowired
    private static MyService myService; // Noncompliant: static field injection
    static class MyService {}
}
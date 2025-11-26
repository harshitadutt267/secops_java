import org.springframework.test.annotation.DirtiesContext;

@DirtiesContext
public class DirtiesContextModeTest {
    public void testSomething() {
        System.out.println("Test with @DirtiesContext but no mode specified");
    }
    public static void main(String[] args) {
        new DirtiesContextModeTest().testSomething();
    }
}

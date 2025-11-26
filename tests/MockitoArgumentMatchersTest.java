import static org.mockito.Mockito.*;

public class MockitoArgumentMatchersTest {
    public void test() {
        MyClass mock = mock(MyClass.class);
        when(mock.method(1, "foo")).thenReturn("bar"); // Noncompliant: should use argument matchers for all parameters
    }
    interface MyClass {
        String method(int a, String b);
    }
}

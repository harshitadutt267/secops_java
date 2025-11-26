import static org.mockito.Mockito.*;

public class SimplifyMockitoMethodCallsTest {
    public void testVerifyTimesOne() {
        MyClass mock = mock(MyClass.class);
        mock.someMethod();
        // Noncompliant: verify with times(1)
        verify(mock, times(1)).someMethod();
    }
    public void testWhenThenReturn() {
        MyClass mock = mock(MyClass.class);
        // Noncompliant: unnecessary stubbing
        when(mock.someMethod()).thenReturn("value");
    }
    static class MyClass {
        String someMethod() { return ""; }
    }
}

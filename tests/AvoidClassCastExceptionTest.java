public class AvoidClassCastExceptionTest {
    public static void main(String[] args) {
        Object obj = "string";
        Integer i = (Integer) obj; // This will throw ClassCastException at runtime
    }
}

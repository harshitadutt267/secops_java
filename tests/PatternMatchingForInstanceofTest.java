public class PatternMatchingForInstanceofTest {
    public static void main(String[] args) {
        Object obj = "hello";
        if (obj instanceof String) {
            String s = (String) obj; // Noncompliant: should use pattern matching
            System.out.println(s);
        }
    }
}

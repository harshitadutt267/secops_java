public class SecurityPreventJsonInjectionTest {
    public static void main(String[] args) {
        String userInput = "attacker\"} {\"admin\":true";
        // BAD: Unsafe concatenation in JSON
        String json = "{\"user\": " + userInput + "}";
        System.out.println(json);
    }
}
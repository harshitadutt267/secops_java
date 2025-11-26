public class PatternMatchIfInsteadOfWhenTest {
    public void testPatternMatch(Object obj) {
        switch (obj) {
            case String s: {
                // BAD: single if in pattern match body (should trigger the rule)
                if (s.isEmpty()) {
                    System.out.println("Empty string");
                }
                break;
            }
            default:
                System.out.println("Other");
        }
    }

    public static void main(String[] args) {
        new PatternMatchIfInsteadOfWhenTest().testPatternMatch("");
    }
}

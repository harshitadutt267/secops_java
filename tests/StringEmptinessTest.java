public class StringEmptinessTest {
    public void testManualEmptinessChecks(String str) {
        // BAD: Manual checks for string emptiness (should trigger the rule)
        if (str.length() == 0) {
            System.out.println("String is empty (length)");
        }
        if (str.equals("")) {
            System.out.println("String is empty (equals)");
        }
    }
    public static void main(String[] args) {
        new StringEmptinessTest().testManualEmptinessChecks("");
    }
}

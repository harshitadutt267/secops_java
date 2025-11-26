public class UnusedExceptionParameterTest {
    public void testUnusedException() {
        try {
            int x = 1 / 0;
        } catch (Exception e) { // BAD: 'e' is not used, should trigger the rule
            System.out.println("Exception occurred");
        }
    }
    public static void main(String[] args) {
        new UnusedExceptionParameterTest().testUnusedException();
    }
}

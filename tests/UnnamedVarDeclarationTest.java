public class UnnamedVarDeclarationTest {
    public void testUnnamedVar() {
        // BAD: Uses explicit type for unnamed variable (should trigger the rule)
        int _ = someMethod();
        String _ = "value";
    }
    private int someMethod() { return 42; }
    public static void main(String[] args) {
        new UnnamedVarDeclarationTest().testUnnamedVar();
    }
}

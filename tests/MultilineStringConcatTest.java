public class MultilineStringConcatTest {
    public void testMultilineConcat() {
        // BAD: Multiline string concatenation (should trigger the rule)
        String s = "line1\n" + "line2\n" + "line3";
        System.out.println(s);
    }
    public static void main(String[] args) {
        new MultilineStringConcatTest().testMultilineConcat();
    }
}

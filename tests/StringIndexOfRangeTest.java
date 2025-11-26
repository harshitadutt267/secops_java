public class StringIndexOfRangeTest {
    public void testIndexOfOutOfBounds() {
        String s = "example";
        // BAD: Start index is out of bounds (should trigger the rule)
        int idx1 = s.indexOf("a", 10); // 10 is out of bounds
        int idx2 = s.indexOf("a", -1); // -1 is invalid
    }
    public static void main(String[] args) {
        new StringIndexOfRangeTest().testIndexOfOutOfBounds();
    }
}

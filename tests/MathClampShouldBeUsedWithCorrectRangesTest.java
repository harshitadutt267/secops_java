public class MathClampShouldBeUsedWithCorrectRangesTest {
    public static void main(String[] args) {
        int value = 7;
        int clamped = Math.clamp(value, 10, 5); // Incorrect: min > max
    }
}

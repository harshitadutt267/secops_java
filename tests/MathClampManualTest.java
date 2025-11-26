public class MathClampManualTest {
    public int clampValue(int value, int min, int max) {
        // BAD: Manual clamping logic (should trigger the rule)
        return Math.max(min, Math.min(max, value));
    }

    public static void main(String[] args) {
        MathClampManualTest test = new MathClampManualTest();
        int result = test.clampValue(15, 0, 10);
        System.out.println("Clamped value: " + result);
    }
}

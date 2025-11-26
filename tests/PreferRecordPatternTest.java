public class PreferRecordPatternTest {
    record Point(int x, int y) {}
    public static void main(String[] args) {
        Point point = new Point(1, 2);
        int x = point.x(); // Noncompliant: explicit field access
        int y = point.y(); // Noncompliant: explicit field access
    }
}

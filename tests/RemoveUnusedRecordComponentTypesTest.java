public class RemoveUnusedRecordComponentTypesTest {
    record Point(int x, int y) {}

    public static void main(String[] args) {
        Object obj = new Point(1, 2);
        if (obj instanceof Point(int x, int y)) {
            System.out.println(x); // 'y' is not used
        }
    }
}

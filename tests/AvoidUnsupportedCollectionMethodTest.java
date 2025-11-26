import java.util.Arrays;
import java.util.List;

public class AvoidUnsupportedCollectionMethodTest {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "b");
        list.add("c"); // This will throw UnsupportedOperationException at runtime
    }
}

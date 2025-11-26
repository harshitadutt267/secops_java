import java.util.Map;
import java.util.TreeMap;

public class MapKeyComparableTest {
    public static void main(String[] args) {
        Map<Object, String> map = new TreeMap<>(); // Object does not implement Comparable
    }
}

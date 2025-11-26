import java.util.HashMap;
import java.util.Map;

public class MapComputeIfAbsentAndComputeIfPresentShouldNotAddNullValuesTest {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.computeIfAbsent("key", k -> null); // returns null, which is not allowed
        map.computeIfPresent("key", (k, v) -> null); // returns null, which is not allowed
    }
}

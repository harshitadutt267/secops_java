import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamReuseTest {
    public void testStreamReuse() {
        List<String> list = Arrays.asList("a", "bb", "ccc");
        Stream<String> stream = list.stream();
        // BAD: Consuming the same stream twice (should trigger the rule)
        stream.forEach(System.out::println);
        stream.filter(s -> s.length() > 1).count(); // IllegalStateException
    }
    public static void main(String[] args) {
        new StreamReuseTest().testStreamReuse();
    }
}

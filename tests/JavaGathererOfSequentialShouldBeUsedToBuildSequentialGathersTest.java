import java.util.List;

public class JavaGathererOfSequentialShouldBeUsedToBuildSequentialGathersTest {
    public static void main(String[] args) {
        // BAD: Non-sequential gatherer used
        Gatherer<String, ?, List<String>> gatherer = Gatherer.of("a", "b");
    }
    // Simulated Gatherer class for test
    static class Gatherer<T, U, V> {
        static <T, U, V> Gatherer<T, U, V> of(T t, T t2) { return new Gatherer<>(); }
        static <T, U, V> Gatherer<T, U, V> ofSequential(T t, T t2) { return new Gatherer<>(); }
    }
}
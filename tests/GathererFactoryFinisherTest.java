public class GathererFactoryFinisherTest {
    public void testGathererWithFinisher() {
        Object supplier = null;
        Object accumulator = null;
        Object combiner = null;
        Object finisher = null;
        Object defaultFinisher = null;
        // BAD: Using Gatherer.ofSequential with both finisher and defaultFinisher (should trigger the rule)
        Gatherer.ofSequential(supplier, accumulator, combiner, finisher, defaultFinisher);
    }

    public static void main(String[] args) {
        new GathererFactoryFinisherTest().testGathererWithFinisher();
    }
}

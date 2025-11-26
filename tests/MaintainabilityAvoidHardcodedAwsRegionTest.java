public class MaintainabilityAvoidHardcodedAwsRegionTest {
    public static void main(String[] args) {
        // BAD: Hardcoded AWS region string
        AmazonS3ClientBuilder.standard().withRegion("us-west-2").build();
    }
    // Simulated AmazonS3ClientBuilder for test
    static class AmazonS3ClientBuilder {
        static AmazonS3ClientBuilder standard() { return new AmazonS3ClientBuilder(); }
        AmazonS3ClientBuilder withRegion(String region) { return this; }
        void build() {}
    }
}
public class MaintainabilitySetRegionExplicitlyWhenCreatingAwsClientTest {
    static class AwsClient {
        static Builder builder() { return new Builder(); }
        static class Builder {
            AwsClient build() { return new AwsClient(); }
        }
    }
    public static void main(String[] args) {
        AwsClient client = AwsClient.builder().build(); // No region specified
    }
}

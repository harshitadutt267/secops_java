public class MaintainabilitySetCredentialsProviderExplicitlyWhenCreatingAwsClientTest {
    // Simulated AwsClient and credentials provider for test purposes
    static class AwsClient {
        static Builder builder() { return new Builder(); }
        static class Builder {
            Builder credentialsProvider(Object provider) { return this; }
            AwsClient build() { return new AwsClient(); }
        }
    }
    public static void main(String[] args) {
        // BAD: No credentials provider specified
        AwsClient client = AwsClient.builder().build();
    }
}
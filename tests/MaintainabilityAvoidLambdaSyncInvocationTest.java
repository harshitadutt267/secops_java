public class MaintainabilityAvoidLambdaSyncInvocationTest {
    public static void main(String[] args) {
        // BAD: Synchronous invocation with RequestResponse
        LambdaClient lambdaA = new LambdaClient();
        lambdaA.invoke("RequestResponse");
    }
    // Simulated classes for test
    static class LambdaClient {
        void invoke(String invocationType) {}
    }
}
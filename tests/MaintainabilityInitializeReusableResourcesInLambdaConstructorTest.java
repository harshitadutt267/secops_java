public class MaintainabilityInitializeReusableResourcesInLambdaConstructorTest implements RequestHandler<Object, Object> {
    @Override
    public Object handleRequest(Object input, Object context) {
        // BAD: DatabaseClient created on every invocation
        DatabaseClient client = new DatabaseClient();
        return client.query(input);
    }
    // Simulated DatabaseClient for test
    static class DatabaseClient {
        Object query(Object input) { return null; }
    }
    // Simulated RequestHandler interface for test
    interface RequestHandler<I, O> {
        O handleRequest(I input, Object context);
    }
}
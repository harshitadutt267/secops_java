public class PreferWithMethodBodyOverWithMethodTest {
    public void buildClass() {
        // Noncompliant: should use withMethodBody instead of withMethod
        ClassBuilder.withMethod("myMethod", String.class);
    }
}

class ClassBuilder {
    public static void withMethod(String name, Class<?> returnType) {}
    public static void withMethodBody(String name, Class<?> returnType, String body) {}
}

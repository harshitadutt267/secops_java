class ClassTransformer {
    public void build() {
        System.out.println("Building class transformation");
    }
    public void transformClass() {
        System.out.println("Transforming class");
    }
}

public class TransformClassBuildTest {
    public void testBuildInsteadOfTransform() {
        ClassTransformer transformer = new ClassTransformer();
        // BAD: Uses build() instead of transformClass() (should trigger the rule)
        transformer.build();
    }
    public static void main(String[] args) {
        new TransformClassBuildTest().testBuildInsteadOfTransform();
    }
}

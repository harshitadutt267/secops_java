public class OmitClassNameWhenUnchangedTest {
    public void transform() {
        transformClass(MyClass.class, "someTransform"); // MyClass is unchanged but still specified
    }
    void transformClass(Class<?> clazz, String transform) {}
}
class MyClass {}

public class MaintainabilityExplainDeprecatedAnnotationsTest {
    @Deprecated
    public void oldMethod() { // Noncompliant: no explanation for deprecation
    }
    public static void main(String[] args) {
        new MaintainabilityExplainDeprecatedAnnotationsTest().oldMethod();
    }
}

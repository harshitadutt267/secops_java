public class DesignAvoidSingletonPatternTest {
    private static DesignAvoidSingletonPatternTest instance;
    private DesignAvoidSingletonPatternTest() {}
    public static DesignAvoidSingletonPatternTest getInstance() {
        if (instance == null) {
            instance = new DesignAvoidSingletonPatternTest();
        }
        return instance;
    }

    public static void main(String[] args) {
        DesignAvoidSingletonPatternTest singleton = DesignAvoidSingletonPatternTest.getInstance();
    }
}

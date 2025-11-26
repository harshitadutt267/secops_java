public class PreferSwitchOverIfElseChainTest {
    public void test(int x) {
        if (x == 1) {
            doA();
        } else if (x == 2) {
            doB();
        } else if (x == 3) {
            doC();
        } else {
            doDefault();
        }
    }
    void doA() {}
    void doB() {}
    void doC() {}
    void doDefault() {}
}

public class MaintainabilityAvoidVarargsTest {
    // BAD: Function with varargs
    void log(String... messages) {
        for (String msg : messages) {
            System.out.println(msg);
        }
    }
}
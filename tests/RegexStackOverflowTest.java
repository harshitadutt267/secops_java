import java.util.regex.Pattern;

public class RegexStackOverflowTest {
    public static void main(String[] args) {
        Pattern.compile("(a+)+").matcher("aaaaaaaaaaaaaaaaaaaa!").find(); // may cause stack overflow
    }
}

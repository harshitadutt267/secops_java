import java.util.regex.Pattern;

public class RegexBoundariesNeverMatchedTest {
    public static void main(String[] args) {
        Pattern.compile("^a$").matcher("b").find(); // will never match
    }
}

import java.util.regex.Pattern;

public class MaintainabilityAvoidMultipleSpacesInRegexTest {
    public static void main(String[] args) {
        // BAD: Two spaces in regex
        Pattern pattern = Pattern.compile("foo  bar");
    }
}
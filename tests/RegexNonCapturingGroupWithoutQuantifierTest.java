import java.util.regex.Pattern;

public class RegexNonCapturingGroupWithoutQuantifierTest {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("(?:abc)def"); // Non-capturing group without quantifier
    }
}

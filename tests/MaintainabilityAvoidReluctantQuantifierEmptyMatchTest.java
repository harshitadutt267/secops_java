import java.util.regex.Pattern;

public class MaintainabilityAvoidReluctantQuantifierEmptyMatchTest {
    public static void main(String[] args) {
        // BAD: Reluctant quantifier followed by empty match
        Pattern pattern1 = Pattern.compile("a*?");
        Pattern pattern2 = Pattern.compile("(foo)*?bar");
    }
}
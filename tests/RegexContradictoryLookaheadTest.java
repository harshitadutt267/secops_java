import java.util.regex.Pattern;

public class RegexContradictoryLookaheadTest {
    public static void main(String[] args) {
        Pattern.compile("(?=a)(?!a)"); // Contradictory lookahead assertions
    }
}

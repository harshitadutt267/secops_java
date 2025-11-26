import java.util.regex.Pattern;

public class ReliabilityAvoidPossessiveQuantifierRegexFailuresTest {
    public static void main(String[] args) {
        // BAD: Possessive quantifier pattern that always fails
        Pattern pattern = Pattern.compile("a*+a");
    }
}
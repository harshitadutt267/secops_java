import java.util.regex.Pattern;

public class RegexConciseQuantifiersCharacterClassesTest {
    public static void main(String[] args) {
        Pattern.compile("a{1,1}"); // Redundant quantifier
        Pattern.compile("[a]");    // Redundant character class
    }
}

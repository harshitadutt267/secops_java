import java.util.regex.Pattern;

public class RegexSingleCharacterAlternationTest {
    public void testBadRegex() {
        // Noncompliant: single-character alternation
        Pattern p = Pattern.compile("(a|b|c)");
    }
    public void testGoodRegex() {
        // Compliant: character class
        Pattern p = Pattern.compile("[abc]");
    }
}

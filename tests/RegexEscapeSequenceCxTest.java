import java.util.regex.Pattern;

public class RegexEscapeSequenceCxTest {
    public static void main(String[] args) {
        Pattern.compile("\\c!"); // Noncompliant, ! is not in @-_ range
        Pattern.compile("\\c9"); // Noncompliant, 9 is not in @-_ range
    }
}

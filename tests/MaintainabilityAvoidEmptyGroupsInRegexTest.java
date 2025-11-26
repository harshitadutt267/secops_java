import java.util.regex.Pattern;

public class MaintainabilityAvoidEmptyGroupsInRegexTest {
    public static void main(String[] args) {
        // BAD: Contains an empty group
        Pattern pattern = Pattern.compile("a()b");
    }
}
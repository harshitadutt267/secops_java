public class PrivilegedPromptInjectionTest {
    public void runPrivilegedCommand(String userInput) throws Exception {
        // Noncompliant: user input is concatenated into a privileged command
        Runtime.getRuntime().exec("cmd /c " + userInput);
    }
}

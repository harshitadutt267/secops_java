public class MaintainabilityEnforceUppercaseLiteralSuffixesTest {
    public static void main(String[] args) {
        // BAD: Lowercase literal suffixes
        long l = 1234l; // Noncompliant: lower case 'l'
        float f = 1.0f; // Noncompliant: lower case 'f'
        double d = 1.0d; // Noncompliant: lower case 'd'
    }
}
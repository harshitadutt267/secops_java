// Negative test: should NOT trigger XML signature rule
public class XmlSignatureNegativeTest {
    public void unrelatedMethod() {
        System.out.println("This method does not use XMLSignature or related classes.");
    }
}

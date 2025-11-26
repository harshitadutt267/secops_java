// Test file to trigger XML signature validation rule
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.apache.xml.security.signature.XMLSignature;

public class XmlSignatureInsecureValidationTest {
    public void insecureValidate() throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        Document doc = dbf.newDocumentBuilder().parse("input.xml");
        // Insecure: No validation of XML signature
        XMLSignature signature = new XMLSignature(doc.getDocumentElement(), "");
        // Signature validation code missing or incomplete
        boolean isValid = signature.checkSignatureValue(null); // null key, insecure
        if (isValid) {
            System.out.println("Signature valid");
        }
    }
}

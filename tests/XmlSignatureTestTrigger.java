import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import org.w3c.dom.Document;

/**
 * Test class to trigger the security_validate_xml_signature rule
 * This class contains XMLSignature usage that should be detected by the scanner
 */
public class XmlSignatureTestTrigger {
    
    // This method contains XMLSignature usage that should trigger the security rule
    public void validateXmlSignature(Document document) throws Exception {
        // XMLSignature usage - should trigger security_validate_xml_signature rule
        XMLSignatureFactory factory = XMLSignatureFactory.getInstance("DOM");
        
        // Insecure validation pattern
        DOMValidateContext validateContext = new DOMValidateContext(null, document);
        XMLSignature signature = factory.unmarshalXMLSignature(null);
        
        // Missing proper security validation
        boolean isValid = signature.validate(validateContext);
        
        if (isValid) {
            System.out.println("Signature is valid");
        }
    }
    
    // Another method with XMLSignature to ensure detection
    public XMLSignature createSignature() {
        XMLSignatureFactory xmlSigFactory = XMLSignatureFactory.getInstance();
        return xmlSigFactory.newXMLSignature(null, null);
    }
    
    public static void main(String[] args) {
        System.out.println("XMLSignature test class for vulnerability detection");
    }
}
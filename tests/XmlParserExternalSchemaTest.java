import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import java.io.InputStream;

/**
 * Test class to trigger the security_disallow_external_schema_xml rule
 * This class contains insecure XML parser configuration that should be detected by the scanner
 */
public class XmlParserExternalSchemaTest {
    public void insecureExternalSchema(InputStream input) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        // BAD: loads external schema (should trigger the rule)
        dbf.setAttribute("http://java.sun.com/xml/jaxp/properties/schemaSource", "http://malicious.com/schema.xsd");
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(input);
    }

    public static void main(String[] args) {
        System.out.println("XML parser external schema test class for vulnerability detection");
    }
}

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import java.io.InputStream;

/**
 * Test class to trigger the xml_parser_dos rule
 * This class contains vulnerable XML parser configuration that should be detected by the scanner
 */
public class XmlParserDosTest {
    
    public void vulnerableParser(InputStream input) throws Exception {
        // BAD: Default configuration vulnerable to DoS attacks
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(input);
    }
    
    public void anotherVulnerableParser(InputStream xmlInput) throws Exception {
        // BAD: Another vulnerable configuration
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(xmlInput);
    }
    
    public void chainedVulnerableParser(InputStream stream) throws Exception {
        // BAD: Chained vulnerable operations
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        Document result = dbFactory.newDocumentBuilder().parse(stream);
    }

    public static void main(String[] args) {
        System.out.println("XML parser DoS test class for vulnerability detection");
    }
}
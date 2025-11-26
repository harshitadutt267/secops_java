import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import java.io.InputStream;

/**
 * Test class to trigger the xml_parser_inclusion_arbitrary_files rule
 * This class contains insecure XML parser configuration that should be detected by the scanner
 */
public class XmlParserInclusionArbitraryFilesTest {
    public void insecureParser(InputStream input) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        // BAD: allows external DTDs (should trigger the rule)
        dbf.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(input);
    }

    public void insecureGeneralEntities(InputStream input) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        // BAD: allows external general entities (should trigger the rule)
        dbf.setFeature("http://xml.org/sax/features/external-general-entities", true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(input);
    }

    public void insecureParameterEntities(InputStream input) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        // BAD: allows external parameter entities (should trigger the rule)
        dbf.setFeature("http://xml.org/sax/features/external-parameter-entities", true);
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(input);
    }

    public static void main(String[] args) {
        System.out.println("XML parser arbitrary file inclusion test class for vulnerability detection");
    }
}

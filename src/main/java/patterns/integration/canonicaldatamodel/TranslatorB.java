package patterns.integration.canonicaldatamodel;

import org.w3c.dom.*;
import javax.xml.parsers.*;

public class TranslatorB {
    public CanonicalCustomer toCanonical(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new java.io.ByteArrayInputStream(xml.getBytes()));
            String id = doc.getElementsByTagName("id").item(0).getTextContent();
            String fullName = doc.getElementsByTagName("fullName").item(0).getTextContent();
            String email = doc.getElementsByTagName("contact").item(0).getTextContent();
            return new CanonicalCustomer(id, fullName, email);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import java.util.HashSet;
import java.util.Set;

class SAXall extends DefaultHandler {
    private Set<String> tags = new HashSet<>();
    private StringBuilder content = new StringBuilder();

    public Set<String> getTags() {
        return tags;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes)
            throws SAXException {

        tags.add(qName);
        System.out.println("<" + qName + ">");
    }

    @Override
    public void characters(char[] ch, int start, int length)
            throws SAXException {

        content.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName)
            throws SAXException {

        String value = content.toString().trim();

        if (!value.isEmpty()) {
            System.out.println("  " + value);
        }

        System.out.println("</" + qName + ">");
        content.setLength(0);
    }
}
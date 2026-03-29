import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import java.util.HashSet;
import java.util.Set;

class SAXethnicity extends DefaultHandler {
    private boolean isEthnicity = false;
    private Set<String> ethnicities = new HashSet<>();
    private StringBuilder content = new StringBuilder();

    public Set<String> getEthnicities() {
        return ethnicities;
    }

    @Override
    public void startElement(String uri, String localname, String qname, Attributes attributes)
            throws SAXException {

        if (qname.equalsIgnoreCase("ethcty")) {
            isEthnicity = true;
            content.setLength(0);
        }
    }

    @Override
    public void characters(char[] ch, int start, int length)
            throws SAXException {

        if (isEthnicity) {
            content.append(ch, start, length);
        }
    }

    @Override
    public void endElement(String uri, String localname, String qname)
            throws SAXException {
        if (qname.equalsIgnoreCase("ethcty")) {
            String value = content.toString().trim();

            if (!value.isEmpty()) {
                ethnicities.add(value);
            }

            isEthnicity = false;
        }
    }
}
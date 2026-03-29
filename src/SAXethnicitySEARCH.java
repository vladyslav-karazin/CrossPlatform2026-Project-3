import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import java.util.ArrayList;
import java.util.List;

public class SAXethnicitySEARCH extends DefaultHandler{

    private String target;
    private List<Person> names = new ArrayList<>();
    private String currentElement = "";
    private StringBuilder content = new StringBuilder();

    private String name, gender, ethnicity;
    private int count, rank;

    public SAXethnicitySEARCH(String target){
        this.target = target;
    }

    public List<Person> getNames(){
        return names;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes)
            throws SAXException{

        currentElement = qName;
        content.setLength(0);
    }

    @Override
    public void characters(char[] ch, int start, int length)
            throws SAXException{

        content.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName)
            throws SAXException{

        String value = content.toString().trim();

        switch (qName.toLowerCase()){

            case "nm":
                name = value;
                break;

            case "gndr":
                gender = value;
                break;

            case "ethcty":
                ethnicity = value;
                break;

            case "cnt":
                if (!value.isEmpty()) count = Integer.parseInt(value);
                break;

            case "rnk":
                if (!value.isEmpty()) rank = Integer.parseInt(value);
                break;
        }

        if (qName.equalsIgnoreCase("row")){
            if (ethnicity != null && ethnicity.equalsIgnoreCase(target)){
                names.add(new Person(name, gender, count, rank));
            }
        }
    }
}
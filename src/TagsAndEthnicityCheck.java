import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;

public class TagsAndEthnicityCheck {

    public static void main(String[] args) {
        try {
            File inputFile = new File("Popular_Baby_Names_NY.xml");

            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setValidating(false);
            SAXParser saxParser = factory.newSAXParser();

            SAXall all = new SAXall();
            SAXethnicity ethnicity = new SAXethnicity();

            System.out.println("Увесь документ:");
            saxParser.parse(inputFile, all);
            saxParser.parse(inputFile, ethnicity);

            System.out.println("\nУсі теги в документі:");
            for (String tag : all.getTags()) {
                System.out.println(tag);
            }

            System.out.println("\nНаціональні групи у документі:");
            for (String eth : ethnicity.getEthnicities()){
                System.out.println(eth);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
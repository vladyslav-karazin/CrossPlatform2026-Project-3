import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class EthnicitySearch {

    public static void main(String[] args) {
        try{
            String xmlFile = "Popular_Baby_Names_NY.xml";
            Scanner scanner = new Scanner(System.in);

            System.out.print("Введіть національну групу для пошуку:\n");
            String target = scanner.nextLine();
            System.out.print("Введіть кількість імен для пошуку:\n");
            int topN = scanner.nextInt();

            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setValidating(false);

            SAXParser parser = factory.newSAXParser();
            SAXethnicitySEARCH search = new SAXethnicitySEARCH(target);
            parser.parse(new File(xmlFile), search);

            List<Person> result = search.getNames()
                    .stream()
                    .sorted(Comparator.comparingInt(Person::getRank))
                    .limit(topN)
                    .collect(Collectors.toList());

            DOM.savetoXML(result, target + "_top" + topN + " names.xml");
            System.out.println("Дані записані до " + target + "_top" + topN + " names.xml");
            DOM.readfromXML(target + "_top" + topN + " names.xml");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
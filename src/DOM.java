import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.List;

public class DOM {

    public static void savetoXML(List<Person> list, String filename){
        try{
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.newDocument();

            Element root = document.createElement("TopNames");
            document.appendChild(root);

            for (Person person : list){
                Element nameElement = document.createElement("name");

                Element n = document.createElement("nm");
                n.appendChild(document.createTextNode(person.name));

                Element g = document.createElement("gndr");
                g.appendChild(document.createTextNode(person.gender));

                Element c = document.createElement("cnt");
                c.appendChild(document.createTextNode(String.valueOf(person.count)));

                Element r = document.createElement("rnk");
                r.appendChild(document.createTextNode(String.valueOf(person.rank)));

                nameElement.appendChild(n);
                nameElement.appendChild(g);
                nameElement.appendChild(c);
                nameElement.appendChild(r);

                root.appendChild(nameElement);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(new File(filename));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void readfromXML(String filename){
        try{
            File xmlFile = new File(filename);

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);
            document.getDocumentElement().normalize();

            System.out.println("Кореневий елемент: " + document.getDocumentElement().getNodeName());

            NodeList nodeList = document.getElementsByTagName("name");

            for (int i = 0; i < nodeList.getLength(); i++){
                Node node = nodeList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE){

                    Element element = (Element) node;
                    String name = element.getElementsByTagName("nm").item(0).getTextContent();
                    String gender = element.getElementsByTagName("gndr").item(0).getTextContent();
                    String count = element.getElementsByTagName("cnt").item(0).getTextContent();
                    String rank = element.getElementsByTagName("rnk").item(0).getTextContent();

                    System.out.println("Ім'я: " + name);
                    System.out.println("Гендер: " + gender);
                    System.out.println("Кількість: " + count);
                    System.out.println("Рейтинг: " + rank + "\n");
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
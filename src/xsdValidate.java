import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.File;

public class xsdValidate {

    public static void main(String[] args) {
        String xmlFile = "Popular_Baby_Names_NY.xml";
        String xsdSchema = "xsdSchema.xsd";

        boolean isValid = xsdValidate(xmlFile, xsdSchema);

        if(isValid){
            System.out.println("XML документ " + xmlFile + " валідний.");
        } else {
            System.out.println("XML документ " + xmlFile + " не валідний.");
        }
    }

    public static boolean xsdValidate(String xmlPath, String xsdPath){
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdPath));
            Validator validator = schema.newValidator();

            validator.validate(new StreamSource(new File(xmlPath)));

            return true;

        } catch (Exception e) {
            System.out.println("Помилка валідації");
            System.out.println(e.getMessage());
            return false;
        }
    }
}
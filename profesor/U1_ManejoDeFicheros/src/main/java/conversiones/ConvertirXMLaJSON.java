package conversiones;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class ConvertirXMLaJSON {

    public static void main(String[] args) {

        File xmlFile = new File("datos/xml/libros.xml");
        File jsonFile = new File("datos/json/libros.json");

        try
        {
            // Leer el fichero XML
            XmlMapper xmlMapper = new XmlMapper();

            // Convertir XML a Map
            Map<String, Object> map = xmlMapper.readValue(xmlFile, Map.class);


            ObjectMapper objectMapper = new ObjectMapper();

            // Escribir datos en un fichero JSON
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, map);
        }
        catch (StreamReadException e)
        {
            System.out.println(" ERROR: El fichero json " + jsonFile.getName() + " presenta errores de sintaxis");
            System.out.println(e.getMessage());
        }
        catch ( StreamWriteException e)
        {
            System.out.println(" ERROR: El fichero json " + jsonFile.getName() + " presenta errores de sintaxis");
            System.out.println(e.getMessage());
        }
        catch(DatabindException e)
        {
            System.out.println("ERROR: El fichero json " + jsonFile.getName() + " presenta errores relacionados con el mapeo.");
            System.out.println(e.getMessage());
        }
        catch (IOException e)
        {
            System.out.println(" ERROR de entrada/salida en el fichero " + jsonFile.getName() );
            System.out.println(e.getMessage());
        }

    }
}

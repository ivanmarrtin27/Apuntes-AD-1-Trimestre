package ficherosjson;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class EscribirUnJSON {

    public static void main(String[] args) {
        // Instanciar ObjectMapper
        ObjectMapper mapper = new ObjectMapper();
        File jsonFile = new File("datos/json/salidaDesdeMap.json");

        try
        {
            // Crear un mapa con datos
            Map<String, Object> mapaEmpleado = new HashMap<>();
            mapaEmpleado.put("id", 33);
            mapaEmpleado.put("apellido", "FRAILE");
            mapaEmpleado.put("dep", 30);
            mapaEmpleado.put("salario", 3000.34);

            // Escribir datos en un fichero JSON
            mapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, mapaEmpleado);

            System.out.println("Fichero creado.");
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

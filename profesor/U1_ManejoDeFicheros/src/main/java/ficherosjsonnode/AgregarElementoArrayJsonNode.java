package ficherosjsonnode;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;

public class AgregarElementoArrayJsonNode {

    public static void main(String[] args) {
        // Crear ObjectMapper
        ObjectMapper mapper = new ObjectMapper();
        File jsonFile = new File("datos/json/empleados.json");

        try
        {


            // Crear un nuevo objeto JSON para añadir al array
            ObjectNode nuevoEmpleado = mapper.createObjectNode();
            nuevoEmpleado.put("id", 84);
            nuevoEmpleado.put("apellido", "RAMOS");
            nuevoEmpleado.put("dep", 30);
            nuevoEmpleado.put("salario", 3100.0);

            // Leer el archivo JSON como JsonNode
            JsonNode rootNode = mapper.readTree(jsonFile);

            //FALTA VERIFICAR QUE EL ID DEL NODO A AÑADIR NO ESTÁ EN EL ÁRBOL
            //hAY QUE IMPLEMENTAR UN MÉTODO QUE RECORRA EL ÁRBOL Y NOS DIGA
            //SI ESTÁ O NO. SI NO ESTÁ, LO AÑADO Y SI ESTÁ, ERROR.
            // Verificar si es un ArrayNode (para añadir elementos al array)
            if (rootNode.isArray()) {
                ArrayNode arrayNode = (ArrayNode) rootNode;
                arrayNode.add(nuevoEmpleado);

                // Guardar el árbol modificado
                mapper.writerWithDefaultPrettyPrinter().writeValue(jsonFile, rootNode);
                System.out.println("Empleado añadido.");

                System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(arrayNode));
            }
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

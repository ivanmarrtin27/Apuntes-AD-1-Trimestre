package ficherosxmljdom2;

import org.jdom2.*;
import org.jdom2.input.SAXBuilder;

import java.io.File;
import java.io.IOException;

public class LeerXMLPersonas {

    public static void main(String[] args)  {

        try
        {
            // Cargar el fichero XML
            File file = new File("datos/xml/personas.xml");
            SAXBuilder saxBuilder = new SAXBuilder();
            Document document = saxBuilder.build(file);

            // Obtener el elemento raíz
            Element raiz = document.getRootElement();
            System.out.println("Elemento raíz: " + raiz.getName());

            // Recorrer los elementos hijos
            for (Element persona : raiz.getChildren("persona")) {
                String id = persona.getAttributeValue("id");
                String nombre = persona.getChildText("nombre");
                String edad = persona.getChildText("edad");

                System.out.printf("Id: %s, Nombre: %s, Edad: %s %n", id, nombre, edad);
            }
        }
        catch (IOException e)
        {
            System.out.println("Error de E/S en el acceso al fichero xml" );
        }
        catch(IllegalNameException e)
        {
            System.out.println("El nombre de un elemento o de un atributo del fichero XML no cumple las normas establecidas.");
        }
        catch(IllegalDataException e)
        {
            System.out.println("Se está tratando de asiganar un valor de texto, comentario o de atributo que contiene caracteres ilegales según la especificación W3C XML.");
        }
        catch(IllegalAddException e)
        {
            System.out.println("Se está tratando de añadir un elemento, atributo o nodo a una estructura XML que rompe las reglas del árbol XML");
        }
        catch(NullPointerException e)
        {
            System.out.println("Se está tratando de añadir un valor Nulo al XML");
        }
        catch (JDOMException e)
        {
            System.out.println("Error en la operación de lectura llevada a cabon en el fichero XML");
        }
        catch (IllegalStateException e)
        {
            System.out.println("Error en la lectura del fichero XML. Algún elemento está incompleto.");
        }

    }
}

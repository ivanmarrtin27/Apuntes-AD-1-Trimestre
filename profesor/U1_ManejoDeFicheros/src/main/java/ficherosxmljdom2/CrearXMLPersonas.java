package ficherosxmljdom2;

import org.jdom2.*;
import org.jdom2.output.Format;
import org.jdom2.output.XMLOutputter;

import java.io.FileWriter;
import java.io.IOException;

public class CrearXMLPersonas {
    public static void main(String[] args)  {
        try
        {
            // Crear el elemento raíz
            Element root = new Element("personas");

            // Añadir elementos hijos
            Element p1 = new Element("persona");
            p1.setAttribute("id", "1");
            Element pNombre = new Element("nombre");
            pNombre.setText("Juan");
            p1.addContent(pNombre);
            Element pEdad = new Element("edad");
            pEdad.setText("30");
            p1.addContent(pEdad);
            root.addContent(p1);


            //p1.addContent(new Element("nombre").setText("Juan"));
            //p1.addContent(new Element("edad").setText("30"));


            Element p2 = new Element("persona");
            p2.setAttribute("id", "2");
            p2.addContent(new Element("nombre").setText("Ana"));
            p2.addContent(new Element("edad").setText("25"));
            root.addContent(p2);

            // Crear el documento
            Document document = new Document(root);

            // Guardar en un archivo
            XMLOutputter xmlOutputter = new XMLOutputter(Format.getPrettyFormat());
            xmlOutputter.output(document, new FileWriter("datos/xml/personas.xml"));

            System.out.println("Fichero XML creado.");

            String salida = xmlOutputter.outputString(document);
            System.out.println(salida);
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

    }
}

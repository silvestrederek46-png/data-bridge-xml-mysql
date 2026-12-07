package org.example;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ParserXML {
    public List<Envio> extraerEnvios(File ficheroXML) throws Exception {
        List<Envio> lista = new ArrayList<>();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document documento = builder.parse(ficheroXML);
        documento.getDocumentElement().normalize();

        NodeList nodos = documento.getElementsByTagName("envio");

        for (int i = 0; i < nodos.getLength(); i++) {
            Node nodo = nodos.item(i);
            if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                Element elemento = (Element) nodo;
                String codigo = elemento.getElementsByTagName("codigo").item(0).getTextContent();
                String origen = elemento.getElementsByTagName("origen").item(0).getTextContent();
                String destino = elemento.getElementsByTagName("destino").item(0).getTextContent();

                lista.add(new Envio(codigo, origen, destino));
            }
        }
        return lista;
    }
}

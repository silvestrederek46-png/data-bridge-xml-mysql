package org.example;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        File carpetaEntrada = new File("entrada");
        File carpetaHistorico = new File("historico");

        // Crear carpetas si no existen
        if (!carpetaHistorico.exists()) carpetaHistorico.mkdir();

        File[] archivosXML = carpetaEntrada.listFiles((dir, name) -> name.endsWith(".xml"));

        if (archivosXML != null) {
            ParserXML parser = new ParserXML();
            EnvioDAO dao = new EnvioDAO();

            for (File archivo : archivosXML) {
                boolean exitoProcesamiento = false;

                try {
                    // Parsear el XML
                    List<Envio> envios = parser.extraerEnvios(archivo);

                    // Insertar en base de datos
                    exitoProcesamiento = dao.insertarEnvios(envios);

                } catch (Exception e) {
                    System.out.println("Error parseando o insertando " + archivo.getName() + " - " + e.getMessage());
                }

                // Gestión de ficheros
                try {
                    if (exitoProcesamiento) {
                        File destino = new File(carpetaHistorico, archivo.getName());
                        Files.move(archivo.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        System.out.println("Fichero procesado y movido a Histórico: " + archivo.getName());
                    } else {
                        archivo.delete();
                        System.out.println("Error en transacción. Fichero borrado: " + archivo.getName());
                    }
                } catch (Exception e) {
                    System.out.println("Error moviendo/borrando el archivo " + archivo.getName() + " - " + e.getMessage());
                }
            }
        }
    }
}

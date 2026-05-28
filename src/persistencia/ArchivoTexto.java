package persistencia;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Clase ArchivoTexto
 * Maneja el guardado de ventas en archivo .txt
 */
public class ArchivoTexto {

    private static final String ARCHIVO = "ventas.txt";

    /**
     * Guarda una venta en el archivo de texto
     * @param contenido Texto del ticket
     */
    public static void guardarVenta(String contenido) {
        try (FileWriter writer = new FileWriter(ARCHIVO, true)) {
            writer.write(contenido);
            writer.write("\n\n");
        } catch (IOException e) {
            System.out.println("Error al guardar la venta en archivo de texto");
        }
    }
}

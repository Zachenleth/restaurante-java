package persistencia;

import modelo.Venta;
import java.io.*;
import java.util.ArrayList;

/**
 * Clase ArchivoBinario
 * Maneja el guardado y lectura de ventas en archivo binario
 */
public class ArchivoBinario {

    private static final String ARCHIVO = "ventas.bin";

    /**
     * Guarda una venta en archivo binario
     * @param venta Venta a guardar
     */
    public static void guardarVenta(Venta venta) {
        ArrayList<Venta> ventas = leerVentas();
        ventas.add(venta);

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(ventas);
        } catch (IOException e) {
            System.out.println("Error al guardar venta en archivo binario");
        }
    }

    /**
     * Lee las ventas del archivo binario
     * @return lista de ventas
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Venta> leerVentas() {
        ArrayList<Venta> ventas = new ArrayList<>();

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            ventas = (ArrayList<Venta>) ois.readObject();
        } catch (FileNotFoundException e) {
            // Archivo aún no existe, no es error
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer archivo binario");
        }

        return ventas;
    }
}

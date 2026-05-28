package modelo;

import java.util.ArrayList;
import java.io.Serializable;

/**
 * Clase Pedido Representa un pedido realizado en el restaurante.
 */
public class Pedido implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Producto> productos;

    public Pedido() {
        productos = new ArrayList<>();
    }

    // resto del código igual...

    /**
     * Agrega un producto al pedido
     * 
     * @param producto Producto a agregar
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    /**
     * Calcula el total del pedido
     * 
     * @return total a pagar
     */
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    /**
     * Devuelve la lista de productos
     * 
     * @return ArrayList de productos
     */
    public ArrayList<Producto> getProductos() {
        return productos;
    }

    /**
     * Genera un resumen del pedido
     * 
     * @return texto con los productos y total
     */
    public String generarResumen() {
        StringBuilder resumen = new StringBuilder();
        for (Producto p : productos) {
            resumen.append(p.getDescripcion()).append("\n");
        }
        resumen.append("Total: $").append(calcularTotal());
        return resumen.toString();
    }
}
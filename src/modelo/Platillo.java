package modelo;

/**
 * Clase Platillo
 * Representa un platillo del restaurante.
 */
public class Platillo extends Producto {

    private String tipo;

    public Platillo(String nombre, double precio, String tipo) {
        super(nombre, precio);
        this.tipo = tipo;
    }

    @Override
    public String getDescripcion() {
        return "Platillo: " + nombre + " | Tipo: " + tipo + " | Precio: $" + precio;
    }
}
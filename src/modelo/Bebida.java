package modelo;

/**
 * Clase Bebida
 * Representa una bebida del restaurante.
 */
public class Bebida extends Producto {

    private boolean alcoholica;

    public Bebida(String nombre, double precio, boolean alcoholica) {
        super(nombre, precio);
        this.alcoholica = alcoholica;
    }

    @Override
    public String getDescripcion() {
        return "Bebida: " + nombre +
               (alcoholica ? " (Con alcohol)" : " (Sin alcohol)") +
               " | Precio: $" + precio;
    }
}

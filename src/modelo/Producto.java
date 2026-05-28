package modelo;

import java.io.Serializable;

/**
 * Clase abstracta Producto
 * Representa un producto genérico del restaurante.
 */
public abstract class Producto implements Serializable {

    // Atributos protegidos para herencia
    protected String nombre;
    protected double precio;

    // Constructor
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getter
    public double getPrecio() {
        return precio;
    }

    // Método abstracto (polimorfismo)
    public abstract String getDescripcion();
}
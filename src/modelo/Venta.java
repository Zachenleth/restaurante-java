package modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase Venta
 * Representa una venta realizada en el restaurante.
 */
public class Venta implements Serializable {

    private Pedido pedido;
    private LocalDateTime fecha;

    // Constructor
    public Venta(Pedido pedido) {
        this.pedido = pedido;
        this.fecha = LocalDateTime.now();
    }

    public Pedido getPedido() {
        return pedido;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    /**
     * Genera un ticket de la venta
     * @return ticket en formato texto
     */
    public String generarTicket() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        StringBuilder ticket = new StringBuilder();
        ticket.append("===== TICKET DE VENTA =====\n");
        ticket.append("Fecha: ").append(fecha.format(formato)).append("\n\n");

        ticket.append(pedido.generarResumen()).append("\n");

        ticket.append("===========================\n");

        return ticket.toString();
    }
}

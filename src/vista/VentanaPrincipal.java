package vista;

import modelo.*;
import persistencia.*;
import hilos.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * VentanaPrincipal Interfaz gráfica del sistema de restaurante
 */
public class VentanaPrincipal extends JFrame {

    private Pedido pedidoActual;
    private JTextArea areaPedido;
    private JLabel lblTotal;

    public VentanaPrincipal() {

        pedidoActual = new Pedido();

        setTitle("Sistema de Gestión de Restaurante");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- ÁREA CENTRAL ----------
        areaPedido = new JTextArea();
        areaPedido.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaPedido);
        add(scroll, BorderLayout.CENTER);

        // ---------- PANEL SUPERIOR ----------
        JPanel panelBotones = new JPanel();

        JButton btnPlatillo = new JButton("Agregar Platillo");
        JButton btnBebida = new JButton("Agregar Bebida");
        JButton btnFinalizar = new JButton("Finalizar Venta");

        panelBotones.add(btnPlatillo);
        panelBotones.add(btnBebida);
        panelBotones.add(btnFinalizar);

        add(panelBotones, BorderLayout.NORTH);

        // ---------- PANEL INFERIOR ----------
        JPanel panelInferior = new JPanel();
        lblTotal = new JLabel("Total: $0.00");
        panelInferior.add(lblTotal);
        add(panelInferior, BorderLayout.SOUTH);

        // ---------- ACCIONES ----------

        // Botón Platillo
        btnPlatillo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Platillo p = new Platillo("Platillo del día", 80, "Comida");
                pedidoActual.agregarProducto(p);
                actualizarPantalla();
            }
        });

        // Botón Bebida
        btnBebida.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Bebida b = new Bebida("Bebida", 25, false);
                pedidoActual.agregarProducto(b);
                actualizarPantalla();
            }
        });

        // Botón Finalizar
        btnFinalizar.addActionListener(e -> {

            if (pedidoActual.getProductos().isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay productos en el pedido", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Venta venta = new Venta(pedidoActual);

            // Guardar archivos
            ArchivoTexto.guardarVenta(venta.generarTicket());
            ArchivoBinario.guardarVenta(venta);

            // Hilo de cocina
            HiloCocina cocina = new HiloCocina("Pedido con total $" + pedidoActual.calcularTotal());
            cocina.start();

            JOptionPane.showMessageDialog(null, "Venta guardada y enviada a cocina", "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            pedidoActual = new Pedido();
            actualizarPantalla();
        });

        setVisible(true);
    }

    /**
     * Actualiza el área de texto y el total
     */
    private void actualizarPantalla() {
        areaPedido.setText(pedidoActual.generarResumen());
        lblTotal.setText("Total: $" + pedidoActual.calcularTotal());
    }
}
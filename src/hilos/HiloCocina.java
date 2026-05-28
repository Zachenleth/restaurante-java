package hilos;

/**
 * HiloCocina
 * Simula la preparación de un pedido en la cocina
 */
public class HiloCocina extends Thread {

    private String descripcionPedido;

    public HiloCocina(String descripcionPedido) {
        this.descripcionPedido = descripcionPedido;
    }

    @Override
    public void run() {
        try {
            System.out.println("Cocina: preparando pedido...");
            Thread.sleep(3000); // Simula tiempo de preparación
            System.out.println("Cocina: pedido listo -> " + descripcionPedido);
        } catch (InterruptedException e) {
            System.out.println("Error en el hilo de cocina");
        }
    }
}

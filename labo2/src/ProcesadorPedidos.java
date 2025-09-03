import java.util.List;
import java.util.ArrayList;

public class ProcesadorPedidos {

    public void procesarPedido(Pedido pedido, String metodoPago) {
        double total = calcularTotal(pedido);
        procesarPago(metodoPago, total);
        enviarConfirmacion(pedido.getCliente(), total);
        actualizarInventario(pedido.getIdsProductos(), pedido.getCantidades());
    }

    private double calcularTotal(Pedido pedido) {
        double total = 0;
        for (int i = 0; i < pedido.getIdsProductos().size(); i++) {
            double precio = obtenerPrecioProducto(pedido.getIdsProductos().get(i));
            total += precio * pedido.getCantidades().get(i);
        }

        if (pedido.tieneDescuento()) {
            total -= total * pedido.getPorcentajeDescuento();
        }

        if (pedido.esEnvioExpress()) {
            total += 10.0;
        }

        return total;
    }

    private void procesarPago(String metodoPago, double total) {
        switch (metodoPago.toLowerCase()) {
            case "tarjeta" -> System.out.println("Procesando pago con tarjeta: $" + total);
            case "paypal" -> System.out.println("Procesando pago con PayPal: $" + total);
            default -> System.out.println("Método de pago no reconocido.");
        }
    }

    private void enviarConfirmacion(Cliente cliente, double total) {
        System.out.println("Enviando email a: " + cliente.getNombre());
        System.out.println("Dirección de envío: " + cliente.getDireccion());
        System.out.println("Total: $" + total);
    }

    private void actualizarInventario(List<Integer> idsProductos, List<Integer> cantidades) {
        for (int i = 0; i < idsProductos.size(); i++) {
            System.out.println("Actualizando inventario: Producto " +
                    idsProductos.get(i) + ", reducido en " + cantidades.get(i) + " unidades");
        }
    }

    private double obtenerPrecioProducto(int idProducto) {
        return idProducto * 10.0; // Simulación BD
    }

    // Método main de prueba
    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Juan Pérez", "Av. Siempre Viva 123");

        List<Integer> productos = new ArrayList<>();
        productos.add(1);
        productos.add(2);

        List<Integer> cantidades = new ArrayList<>();
        cantidades.add(3);
        cantidades.add(1);

        Pedido pedido = new Pedido(cliente, productos, cantidades, true, 0.1, true);

        ProcesadorPedidos procesador = new ProcesadorPedidos();
        procesador.procesarPedido(pedido, "tarjeta");
    }
}

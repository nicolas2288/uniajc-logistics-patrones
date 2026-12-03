package comando;
import modelo.Pedido;

public class ComandoAplicarDescuento implements ComandoPedido {
    private Pedido pedido;
    private double nuevoDescuento;
    private double descuentoAnterior;

    public ComandoAplicarDescuento(Pedido pedido, double nuevoDescuento) {
        this.pedido = pedido;
        this.nuevoDescuento = nuevoDescuento;
    }

    public void ejecutar() {
        String estado = pedido.getEstadoActual().getNombreEstado();
        if (estado.equals("Enviado") || estado.equals("Entregado") || estado.equals("Cancelado")) return;
        this.descuentoAnterior = pedido.getDescuento();
        pedido.setDescuento(nuevoDescuento);
        System.out.println("[Command] Descuento aplicado: $" + nuevoDescuento + " | Total: $" + pedido.calcularTotal());
    }

    public void deshacer() {
        String estado = pedido.getEstadoActual().getNombreEstado();
        if (estado.equals("Enviado") || estado.equals("Entregado") || estado.equals("Cancelado")) return;
        pedido.setDescuento(descuentoAnterior);
        System.out.println("[Undo] Descuento revertido | Total: $" + pedido.calcularTotal());
    }
}

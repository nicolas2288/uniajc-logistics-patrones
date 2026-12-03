package comando;
import modelo.Pedido;

public class ComandoCambiarDireccion implements ComandoPedido {
    private Pedido pedido;
    private String nuevaDireccion;
    private String direccionAnterior;

    public ComandoCambiarDireccion(Pedido pedido, String nuevaDireccion) {
        this.pedido = pedido;
        this.nuevaDireccion = nuevaDireccion;
    }

    public void ejecutar() {
        String estado = pedido.getEstadoActual().getNombreEstado();
        if (estado.equals("Enviado") || estado.equals("Entregado") || estado.equals("Cancelado")) return;
        this.direccionAnterior = pedido.getDireccion();
        pedido.setDireccion(nuevaDireccion);
        System.out.println("[Command] Direccion cambiada a: " + nuevaDireccion);
    }

    public void deshacer() {
        String estado = pedido.getEstadoActual().getNombreEstado();
        if (estado.equals("Enviado") || estado.equals("Entregado") || estado.equals("Cancelado")) return;
        pedido.setDireccion(direccionAnterior);
        System.out.println("[Undo] Direccion restaurada a: " + direccionAnterior);
    }
}

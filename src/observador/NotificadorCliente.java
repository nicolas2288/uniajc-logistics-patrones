package observador;
import modelo.Pedido;

public class NotificadorCliente implements ObservadorPedido {
    public void actualizar(Pedido pedido, String evento) {
        System.out.println("[Cliente] Pedido " + pedido.getId() + ": " + evento);
    }
}

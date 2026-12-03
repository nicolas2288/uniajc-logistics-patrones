package observador;
import modelo.Pedido;

public class ModuloBodega implements ObservadorPedido {
    public void actualizar(Pedido pedido, String evento) {
        if (evento.contains("Pagado")) {
            System.out.println("[Bodega] Alistando pedido " + pedido.getId());
        }
    }
}

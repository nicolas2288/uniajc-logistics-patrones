package observador;
import modelo.Pedido;

public interface ObservadorPedido {
    void actualizar(Pedido pedido, String evento);
}

package estado;
import modelo.Pedido;

public class EstadoEntregado implements EstadoPedido {
    public String getNombreEstado() { return "Entregado"; }
    public void pagar(Pedido pedido) { System.out.println("[Fin] Ya entregado."); }
    public void preparar(Pedido pedido) { System.out.println("[Fin] Ya entregado."); }
    public void enviar(Pedido pedido) { System.out.println("[Fin] Ya entregado."); }
    public void entregar(Pedido pedido) { System.out.println("[Fin] Ya entregado."); }
    public void cancelar(Pedido pedido) { System.out.println("[Bloqueado] Ya entregado."); }
}

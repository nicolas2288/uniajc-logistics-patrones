package estado;
import modelo.Pedido;

public class EstadoCancelado implements EstadoPedido {
    public String getNombreEstado() { return "Cancelado"; }
    public void pagar(Pedido pedido) { System.out.println("[Bloqueado] Cancelado."); }
    public void preparar(Pedido pedido) { System.out.println("[Bloqueado] Cancelado."); }
    public void enviar(Pedido pedido) { System.out.println("[Bloqueado] Cancelado."); }
    public void entregar(Pedido pedido) { System.out.println("[Bloqueado] Cancelado."); }
    public void cancelar(Pedido pedido) { System.out.println("[Aviso] Ya cancelado."); }
}

package estado;
import modelo.Pedido;

public class EstadoPendiente implements EstadoPedido {
    public String getNombreEstado() { return "Pendiente"; }
    public void pagar(Pedido pedido) {
        if (!pedido.isValidado()) { System.out.println("[Bloqueado] Sin validar."); return; }
        pedido.setEstado(new EstadoPagado());
    }
    public void preparar(Pedido pedido) { System.out.println("[Error] No pagado."); }
    public void enviar(Pedido pedido) { System.out.println("[Error] No pagado."); }
    public void entregar(Pedido pedido) { System.out.println("[Error] No pagado."); }
    public void cancelar(Pedido pedido) { pedido.setEstado(new EstadoCancelado()); }
}

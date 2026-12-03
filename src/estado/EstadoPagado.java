package estado;
import modelo.Pedido;

public class EstadoPagado implements EstadoPedido {
    public String getNombreEstado() { return "Pagado"; }
    public void pagar(Pedido pedido) { System.out.println("[Aviso] Ya pagado."); }
    public void preparar(Pedido pedido) { pedido.setEstado(new EstadoEnPreparacion()); }
    public void enviar(Pedido pedido) { System.out.println("[Error] Falta preparar."); }
    public void entregar(Pedido pedido) { System.out.println("[Error] Falta enviar."); }
    public void cancelar(Pedido pedido) { pedido.setEstado(new EstadoCancelado()); }
}

package estado;
import modelo.Pedido;

public class EstadoEnPreparacion implements EstadoPedido {
    public String getNombreEstado() { return "EnPreparacion"; }
    public void pagar(Pedido pedido) { System.out.println("[Aviso] Ya pagado."); }
    public void preparar(Pedido pedido) { System.out.println("[Aviso] Ya en preparacion."); }
    public void enviar(Pedido pedido) { pedido.setEstado(new EstadoEnviado()); }
    public void entregar(Pedido pedido) { System.out.println("[Error] Falta enviar."); }
    public void cancelar(Pedido pedido) { pedido.setEstado(new EstadoCancelado()); }
}

package estado;
import modelo.Pedido;

public class EstadoEnviado implements EstadoPedido {
    public String getNombreEstado() { return "Enviado"; }
    public void pagar(Pedido pedido) { System.out.println("[Aviso] Ya pagado."); }
    public void preparar(Pedido pedido) { System.out.println("[Error] Ya enviado."); }
    public void enviar(Pedido pedido) { System.out.println("[Aviso] Ya enviado."); }
    public void entregar(Pedido pedido) { pedido.setEstado(new EstadoEntregado()); }
    public void cancelar(Pedido pedido) { System.out.println("[Bloqueado] Ya fue enviado."); }
}

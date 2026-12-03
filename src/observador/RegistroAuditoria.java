package observador;
import modelo.Pedido;
import java.time.LocalDateTime;

public class RegistroAuditoria implements ObservadorPedido {
    public void actualizar(Pedido pedido, String evento) {
        System.out.println("[Auditoria " + LocalDateTime.now() + "] " + pedido.getId() + " -> " + evento);
    }
}

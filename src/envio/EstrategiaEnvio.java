package envio;
import modelo.Pedido;

public interface EstrategiaEnvio {
    double calcularCosto(Pedido pedido);
}

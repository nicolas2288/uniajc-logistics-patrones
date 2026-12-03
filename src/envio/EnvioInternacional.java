package envio;
import modelo.Pedido;

public class EnvioInternacional implements EstrategiaEnvio {
    public double calcularCosto(Pedido pedido) { return 80000.0 + (pedido.getMontoBase() * 0.10); }
}

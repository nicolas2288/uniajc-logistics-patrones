package envio;
import modelo.Pedido;

public class EnvioExpress implements EstrategiaEnvio {
    public double calcularCosto(Pedido pedido) { return 25000.0; }
}

package envio;
import modelo.Pedido;

public class EnvioEstandar implements EstrategiaEnvio {
    public double calcularCosto(Pedido pedido) { return 10000.0; }
}

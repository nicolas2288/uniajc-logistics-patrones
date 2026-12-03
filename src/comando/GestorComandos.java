package comando;
import java.util.Stack;

public class GestorComandos {
    private Stack<ComandoPedido> historial = new Stack<>();

    public void ejecutarComando(ComandoPedido comando) {
        comando.ejecutar();
        historial.push(comando);
    }

    public void deshacerUltimo() {
        if (!historial.isEmpty()) {
            historial.pop().deshacer();
        }
    }
}

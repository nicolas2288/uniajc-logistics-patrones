import modelo.Pedido;
import validacion.*;
import envio.*;
import observador.*;
import comando.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== UNIAJC LOGISTICS CORE ===");
        Pedido pedido = new Pedido("PED-001", 100000.0, "Calle 5 # 10-20, Cali", true, false, true);
        pedido.agregarObservador(new NotificadorCliente());
        pedido.agregarObservador(new ModuloBodega());
        pedido.agregarObservador(new RegistroAuditoria());

        ValidadorPedido cadena = new ValidadorStock();
        cadena.enlazarCon(new ValidadorFraude()).enlazarCon(new ValidadorCobertura());

        if (!cadena.validar(pedido)) return;

        System.out.println("Total Estandar: $" + pedido.calcularTotal());
        pedido.setEstrategiaEnvio(new EnvioExpress());
        System.out.println("Total Express: $" + pedido.calcularTotal());

        GestorComandos gestor = new GestorComandos();
        gestor.ejecutarComando(new ComandoAplicarDescuento(pedido, 15000.0));
        gestor.deshacerUltimo();

        pedido.preparar(); // Bloqueado
        pedido.pagar();    // OK -> Avisa a Bodega
        pedido.preparar(); // OK
        pedido.enviar();   // OK
        pedido.cancelar(); // Bloqueado
        pedido.entregar(); // OK
    }
}

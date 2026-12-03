import modelo.Pedido;
import validacion.*;
import envio.*;
import observador.*;
import comando.*;
import java.util.ArrayList;
import java.util.List;

public class PruebasUnitarias {
    public static void main(String[] args) {
        System.out.println("=== EJECUTANDO 8 PRUEBAS UNITARIAS ===\n");

        prueba1_BloqueaPrepararSinPagar();
        prueba2_BloqueaCancelarCuandoEnviado();
        prueba3_DetienePedidoSinStock();
        prueba4_DetienePedidoConFraude();
        prueba5_RecalculaCostoAlCambiarEstrategiaEnvio();
        prueba6_NotificaObservadoresYModuloBodega();
        prueba7_PermiteAgregarNuevaEstrategiaSinModificarCodigo();
        prueba8_DeshaceCambioAdministrativoConCommand();

        System.out.println("\n=== TODAS LAS 8 PRUEBAS PASARON EXITOSAMENTE ===");
    }

    static void prueba1_BloqueaPrepararSinPagar() {
        Pedido p = new Pedido("T-01", 50000, "Cali", true, false, true);
        p.preparar();
        assert p.getEstadoActual().getNombreEstado().equals("Pendiente") : "Debió seguir en Pendiente";
        System.out.println("[PASS] Prueba 1: Bloquea preparación si el pedido no está pagado.");
    }

    static void prueba2_BloqueaCancelarCuandoEnviado() {
        Pedido p = new Pedido("T-02", 50000, "Cali", true, false, true);
        p.setValidado(true);
        p.pagar();
        p.preparar();
        p.enviar();
        p.cancelar();
        assert p.getEstadoActual().getNombreEstado().equals("Enviado") : "No debió permitir cancelar";
        System.out.println("[PASS] Prueba 2: Bloquea cancelación cuando el pedido ya fue enviado.");
    }

    static void prueba3_DetienePedidoSinStock() {
        Pedido p = new Pedido("T-03", 50000, "Cali", false, false, true);
        ValidadorPedido cadena = new ValidadorStock();
        cadena.enlazarCon(new ValidadorFraude()).enlazarCon(new ValidadorCobertura());
        boolean resultado = cadena.validar(p);
        assert !resultado && !p.isValidado() : "Debió fallar por falta de stock";
        System.out.println("[PASS] Prueba 3: Chain of Responsibility frena pedido sin stock.");
    }

    static void prueba4_DetienePedidoConFraude() {
        Pedido p = new Pedido("T-04", 50000, "Cali", true, true, true);
        ValidadorPedido cadena = new ValidadorStock();
        cadena.enlazarCon(new ValidadorFraude()).enlazarCon(new ValidadorCobertura());
        boolean resultado = cadena.validar(p);
        assert !resultado && !p.isValidado() : "Debió fallar por fraude";
        System.out.println("[PASS] Prueba 4: Chain of Responsibility frena pedido con alerta de fraude.");
    }

    static void prueba5_RecalculaCostoAlCambiarEstrategiaEnvio() {
        Pedido p = new Pedido("T-05", 100000, "Cali", true, false, true);
        assert p.calcularTotal() == 110000.0 : "Estándar debe sumar 10.000";
        p.setEstrategiaEnvio(new EnvioExpress());
        assert p.calcularTotal() == 125000.0 : "Express debe sumar 25.000";
        p.setEstrategiaEnvio(new EnvioInternacional());
        assert p.calcularTotal() == 190000.0 : "Internacional debe sumar 80.000 + 10%";
        System.out.println("[PASS] Prueba 5: Strategy recalcula dinámicamente el total del pedido.");
    }

    static void prueba6_NotificaObservadoresYModuloBodega() {
        Pedido p = new Pedido("T-06", 50000, "Cali", true, false, true);
        p.setValidado(true);
        List<String> eventosCapturados = new ArrayList<>();
        p.agregarObservador((pedido, evento) -> eventosCapturados.add(evento));
        p.pagar();
        assert eventosCapturados.size() == 1 && eventosCapturados.get(0).contains("Pagado") : "No notificó pago";
        System.out.println("[PASS] Prueba 6: Observer notifica automáticamente los cambios de estado.");
    }

    static void prueba7_PermiteAgregarNuevaEstrategiaSinModificarCodigo() {
        Pedido p = new Pedido("T-07", 50000, "Cali", true, false, true);
        EstrategiaEnvio envioDron = pedido -> 5000.0; // Nueva estrategia sin tocar Pedido
        p.setEstrategiaEnvio(envioDron);
        assert p.calcularTotal() == 55000.0 : "Debe aceptar nueva estrategia por polimorfismo";
        System.out.println("[PASS] Prueba 7: Principio Abierto/Cerrado cumplido al agregar nueva estrategia.");
    }

    static void prueba8_DeshaceCambioAdministrativoConCommand() {
        Pedido p = new Pedido("T-08", 100000, "Cali", true, false, true);
        GestorComandos gestor = new GestorComandos();
        gestor.ejecutarComando(new ComandoAplicarDescuento(p, 20000.0));
        assert p.calcularTotal() == 90000.0 : "Descuento no aplicado";
        gestor.deshacerUltimo();
        assert p.calcularTotal() == 110000.0 : "Undo no restauró el precio";
        System.out.println("[PASS] Prueba 8: Command aplica y revierte (Undo) cambios administrativos.");
    }
}

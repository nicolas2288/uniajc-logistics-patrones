package validacion;

import modelo.Pedido;

public class ValidadorFraude extends ValidadorPedido {
    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.isEsFraude()) {
            System.out.println("[Validación Fallida] Pedido " + pedido.getId() + ": Alerta de fraude detectada.");
            return false;
        }
        System.out.println("[OK] Control antifraude superado para pedido " + pedido.getId());
        return validarSiguiente(pedido);
    }
}

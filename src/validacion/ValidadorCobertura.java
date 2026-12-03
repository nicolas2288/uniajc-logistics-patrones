package validacion;

import modelo.Pedido;

public class ValidadorCobertura extends ValidadorPedido {
    @Override
    public boolean validar(Pedido pedido) {
        if (!pedido.isTieneCobertura()) {
            System.out.println("[Validación Fallida] Pedido " + pedido.getId() + ": Dirección sin cobertura de envío.");
            return false;
        }
        System.out.println("[OK] Cobertura geográfica confirmada para pedido " + pedido.getId());
        return validarSiguiente(pedido);
    }
}

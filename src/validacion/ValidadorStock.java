package validacion;

import modelo.Pedido;

public class ValidadorStock extends ValidadorPedido {
    @Override
    public boolean validar(Pedido pedido) {
        if (!pedido.isTieneStock()) {
            System.out.println("[Validación Fallida] Pedido " + pedido.getId() + ": Sin stock disponible.");
            return false;
        }
        System.out.println("[OK] Stock verificado para pedido " + pedido.getId());
        return validarSiguiente(pedido);
    }
}
